/*
 * @ {#} SeatHoldDTO.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.dtos;

import lombok.*;

import java.time.LocalDateTime;

/*
 * @description:
 * @author: Nguyen Tan Thai Duong
 * @date:   10/7/2025
 * @version:    1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatHoldDTO {
    private Long userId;
    private Long showId;
    private String seatId;
    private LocalDateTime heldAt;
    private int ttlSeconds;
}

