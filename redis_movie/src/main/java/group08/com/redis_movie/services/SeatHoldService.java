/*
 * @ {#} SeatHoldService.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.services;

import group08.com.redis_movie.dtos.SeatHoldDTO;
import group08.com.redis_movie.entities.Booking;
import group08.com.redis_movie.repositories.BookingRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SeatHoldService {
    RedisTemplate<String, Object> redisTemplate;
    BookingRepository bookingRepository;


    private String holdKey(Long showId, String seatId) {
        return "hold:seat:%d:%s".formatted(showId, seatId);
    }

    public boolean isSeatAvailable(Long showId, String seatId) {
        Boolean hasKey = redisTemplate.hasKey(holdKey(showId, seatId));
        if (Boolean.TRUE.equals(hasKey)) {
            return false;
        }
        return !bookingRepository.existsByShowIdAndSeatIdAndStatusTrue(showId, seatId);
    }

    public boolean holdSeat(Long showId, String seatId, Long userId, int ttlSeconds) {
        if (!isSeatAvailable(showId, seatId)) {
            return false;
        }
        String key = holdKey(showId, seatId);
        SeatHoldDTO value = SeatHoldDTO.builder()
                .userId(userId)
                .showId(showId)
                .seatId(seatId)
                .heldAt(LocalDateTime.now())
                .ttlSeconds(ttlSeconds)
                .build();
        Boolean ok = redisTemplate.opsForValue().setIfAbsent(key, value);
        if (Boolean.TRUE.equals(ok)) {
            redisTemplate.expire(key, Duration.ofSeconds(ttlSeconds));
            return true;
        }
        return false;
    }

    @Transactional
    public boolean confirmSeat(Long showId, String seatId, Long userId) {
        String key = holdKey(showId, seatId);
        Object val = redisTemplate.opsForValue().get(key);
        if (val == null) return false;

        SeatHoldDTO hold = (SeatHoldDTO) val;
        if (!Objects.equals(hold.getUserId(), userId)) return false;

        boolean exists = bookingRepository.existsByShowIdAndSeatIdAndStatusTrue(showId, seatId);
        if (exists) return false;

        Booking booking = Booking.builder()
                .showId(showId)
                .seatId(seatId)
                .userId(userId)
                .status(true)
                .bookedAt(LocalDateTime.now())
                .build();
        bookingRepository.save(booking);
        redisTemplate.delete(key);
        return true;
    }

    public void releaseHold(Long showId, String seatId, Long userId) {
        String key = holdKey(showId, seatId);
        Object val = redisTemplate.opsForValue().get(key);
        if (val instanceof SeatHoldDTO hold && Objects.equals(hold.getUserId(), userId)) {
            redisTemplate.delete(key);
        }
    }

    /**
     * status=true nếu ghế đang bị giữ (Redis) hoặc đã đặt (DB)
     */
    public boolean seatStatus(Long showId, String seatId) {
        boolean held = Boolean.TRUE.equals(redisTemplate.hasKey(holdKey(showId, seatId)));
        boolean booked = bookingRepository.existsByShowIdAndSeatIdAndStatusTrue(showId, seatId);
        return held || booked;
    }
}

