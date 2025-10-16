/*
 * @ {#} SeatMap.java   1.0     10/7/2025
 *
 * Copyright (c) 2025 IUH. All rights reserved.
 */

package group08.com.redis_movie.model;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;

import java.io.Serializable;
import java.util.Map;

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
public class SeatMap implements Serializable {
    private Long showId;
    // key = seatId (vd: "A1"), value = status (true = đã giữ hoặc đã đặt)
    private Map<String, Boolean> seats;
}

