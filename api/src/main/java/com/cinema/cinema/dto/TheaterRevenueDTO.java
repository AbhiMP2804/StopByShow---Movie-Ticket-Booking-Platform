package com.cinema.cinema.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Data
@Getter
@Setter
public class TheaterRevenueDTO {
    private Long theaterId;
    private String theaterName;
    private BigDecimal totalRevenue;

    public TheaterRevenueDTO(Long theaterId, String theaterName, BigDecimal totalRevenue) {
        this.theaterId = theaterId;
        this.theaterName = theaterName;
        this.totalRevenue = totalRevenue;
    }
}
