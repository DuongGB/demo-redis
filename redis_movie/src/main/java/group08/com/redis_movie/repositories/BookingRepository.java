/*
 * @ {#} BookingRepository.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.repositories;

import group08.com.redis_movie.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByShowIdAndSeatIdAndStatusTrue(Long showId, String seatId);
}

