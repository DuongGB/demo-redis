/*
 * @ {#} MovieController.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.controllers;

import group08.com.redis_movie.entities.Showtime;
import group08.com.redis_movie.services.MovieService;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MovieController {
    MovieService movieService;

    @GetMapping("/{movieId}/showtimes")
    public List<Showtime> getShowtimesByMovieId(@PathVariable Long movieId) {
        return movieService.getShowtimesByMovie(movieId);
    }

    @PostMapping("/showtimes")
    public Showtime upsert(@RequestBody @NotNull Showtime s) {
        return movieService.upsertShowtime(s);
    }

    @GetMapping("/show/{showId}/seatmap")
    public Object getSeatMap(@PathVariable Long showId) {
        return movieService.getSeatMap(showId);
    }

    @PostMapping("/show/{showId}/seatmap/refresh")
    public void refresh(@PathVariable Long showId) {
        movieService.refreshSeatMap(showId);
    }
}

