/*
 * @ {#} Booking.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(indexes = {
        @Index(name = "idx_booking_show_seat", columnList = "showId,seatId,status")
})
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long showId;
    private String seatId;
    private Long userId;

    // true = đã đặt chính thức
    private boolean status;

    private LocalDateTime bookedAt;
}

