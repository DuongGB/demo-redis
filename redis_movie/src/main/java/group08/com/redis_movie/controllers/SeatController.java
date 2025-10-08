/*
 * @ {#} SeatController.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.controllers;

import group08.com.redis_movie.services.MovieService;
import group08.com.redis_movie.services.SeatHoldService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SeatController {
    SeatHoldService seatHoldService;
    MovieService movieService;

    // Kiểm tra trạng thái của ghế
    @GetMapping("/{showId}/{seatId}/available")
    public Map<String, Object> available(@PathVariable Long showId, @PathVariable String seatId) {
        boolean available = seatHoldService.isSeatAvailable(showId, seatId);
        return Map.of(
                "showId", showId,
                "seatId", seatId,
                "available", available
        );
    }

    // Hold ghế cho user trong ttlSeconds
    @PostMapping("/{showId}/{seatId}/hold")
    public Map<String, Object> hold(@PathVariable Long showId,
                                    @PathVariable String seatId,
                                    @RequestParam Long userId,
                                    @RequestParam(defaultValue = "120") int ttlSeconds) {
        boolean ok = seatHoldService.holdSeat(showId, seatId, userId, ttlSeconds);
        if (ok) {
            // Refresh cache khi hold thành công
            movieService.refreshSeatMap(showId);
        }
        return Map.of("ok", ok, "message", ok ? "Held" : "Seat busy");
    }

    // Confirm booking ghế đã hold
    @PostMapping("/{showId}/{seatId}/confirm")
    public Map<String, Object> confirm(@PathVariable Long showId,
                                       @PathVariable String seatId,
                                       @RequestParam Long userId) {
        // Sử dụng method có auto refresh cache
        boolean success = movieService.confirmBookingAndRefresh(showId, seatId, userId);
        return Map.of(
                "success", success,
                "message", success ? "Booking confirmed successfully" : "Cannot confirm - seat not held by user or already booked"
        );
    }

    // Release ghế đã hold (trả ghế về trạng thái free)
    @PostMapping("/{showId}/{seatId}/release")
    public Map<String, Object> release(@PathVariable Long showId,
                                       @PathVariable String seatId,
                                       @RequestParam Long userId) {
        seatHoldService.releaseHold(showId, seatId, userId);
        // Refresh cache sau khi release
        movieService.refreshSeatMap(showId);
        return Map.of("message", "Hold released successfully");
    }

    // Lấy trạng thái ghế hiện tại (true = busy, false = free)
    @PostMapping("/{showId}/{seatId}/status")
    public Map<String, Object> status(@PathVariable Long showId, @PathVariable String seatId) {
        boolean status = seatHoldService.seatStatus(showId, seatId);
        return Map.of("showId", showId, "seatId", seatId, "status", status);
    }


}

