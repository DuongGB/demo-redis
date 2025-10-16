/*
 * @ {#} MovieService.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.services;

import group08.com.redis_movie.entities.Showtime;
import group08.com.redis_movie.model.SeatMap;
import group08.com.redis_movie.repositories.BookingRepository;
import group08.com.redis_movie.repositories.ShowtimeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MovieService {
    ShowtimeRepository showtimeRepository;
    BookingRepository bookingRepository;
    SeatHoldService seatHoldService;

    @Cacheable(cacheNames = "showtimeCache", key = "#movieId")
    public List<Showtime> getShowtimesByMovie(Long movieId) {
        // Giả lập độ trễ để thấy được hiệu quả của caching
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ignored) {
        }
        return showtimeRepository.findByMovieIdOrderByStartAtAsc(movieId);
    }

    @CacheEvict(cacheNames = "showtimeCache", key = "#showtime.movieId")
    public Showtime upsertShowtime(Showtime showtime) {
        return showtimeRepository.save(showtime);
    }

    // Tạo seat map 10x10 (A1..J10) và mark status từ Redis hold + DB booking
    @Cacheable(cacheNames = "seatMapCache", key = "#showId")
    public SeatMap getSeatMap(Long showId) {
        if (!showtimeRepository.existsById(showId)) {
            throw new RuntimeException("Showtime not found: " + showId);
        }
        Map<String, Boolean> map = new LinkedHashMap<>();
        char row = 'A';
        for (int r = 0; r < 10; r++) {
            for (int c = 1; c <= 10; c++) {
                String seatId = (char) (row + r) + String.valueOf(c);
                boolean status = seatHoldService.seatStatus(showId, seatId);
                map.put(seatId, status);
            }
        }
        return SeatMap.builder().showId(showId).seats(map).build();
    }

    @CacheEvict(cacheNames = "seatMapCache", key = "#showId")
    public void refreshSeatMap(Long showId) {
        // gọi khi có thay đổi để evict cache
    }

    // Thêm method confirm booking với auto refresh cache
    @CacheEvict(cacheNames = "seatMapCache", key = "#showId")
    public boolean confirmBookingAndRefresh(Long showId, String seatId, Long userId) {
        boolean success = seatHoldService.confirmSeat(showId, seatId, userId);
        // Cache sẽ tự động được xóa nhờ @CacheEvict
        return success;
    }
}


