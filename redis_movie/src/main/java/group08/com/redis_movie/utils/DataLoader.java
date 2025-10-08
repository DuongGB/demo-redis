/*
 * @ {#} DataLoader.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.utils;

import group08.com.redis_movie.entities.Showtime;
import group08.com.redis_movie.repositories.ShowtimeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
//@Component
//@RequiredArgsConstructor
//@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
//public class DataLoader implements CommandLineRunner {
//    ShowtimeRepository showtimeRepository;

//    @Override
//    public void run(String... args) throws Exception {
//        if (showtimeRepository.count() == 0) {
//            showtimeRepository.save(Showtime.builder()
//                    .movieId(1L).movieTitle("Interstellar")
//                    .room("R1")
//                    .startAt(LocalDateTime.now().plusHours(1))
//                    .build());
//
//            showtimeRepository.save(Showtime.builder()
//                    .movieId(1L).movieTitle("Interstellar")
//                    .room("R1")
//                    .startAt(LocalDateTime.now().plusHours(3))
//                    .build());
//
//            showtimeRepository.save(Showtime.builder()
//                    .movieId(2L).movieTitle("Inception")
//                    .room("R2")
//                    .startAt(LocalDateTime.now().plusHours(2))
//                    .build());
//        }
//    }
//}

