/*
 * @ {#} Showtime.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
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
@Table(name = "showtimes")
public class Showtime implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long movieId;
    private String movieTitle;
    private LocalDateTime startAt;
    private String room;
}

