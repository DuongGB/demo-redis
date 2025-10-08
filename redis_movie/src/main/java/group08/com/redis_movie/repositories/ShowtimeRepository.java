/*
 * @ {#} ShowtimeRepository.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.repositories;

import group08.com.redis_movie.entities.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    List<Showtime> findByMovieIdOrderByStartAtAsc(Long movieId);
}
