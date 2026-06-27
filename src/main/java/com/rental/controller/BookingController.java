package com.rental.controller;

import com.rental.dto.BookingRequest;
import com.rental.entity.Booking;
import com.rental.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public Booking bookVehicle(
            @RequestBody BookingRequest request){

        return bookingService.createBooking(request);
    }

    @PutMapping("/{id}/return")
    public Booking returnVehicle(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false")
            Boolean damage){

        return bookingService.returnVehicle(
                id,
                damage
        );
    }

    @GetMapping
    public List<Booking> getBookings(){

        return bookingService.getBookings();
    }
}