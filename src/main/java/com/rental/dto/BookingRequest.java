package com.rental.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingRequest {

    private Long customerId;
    private Long vehicleId;

    private LocalDate startDate;
    private LocalDate expectedReturnDate;
}