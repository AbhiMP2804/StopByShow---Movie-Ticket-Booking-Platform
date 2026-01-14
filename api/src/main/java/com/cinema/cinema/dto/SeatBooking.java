package com.cinema.cinema.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class SeatBooking {
    private Long seatId;
    private Long priceTypeId;
    private String row;
    private String seatNumber;
    private boolean occupied;
}
