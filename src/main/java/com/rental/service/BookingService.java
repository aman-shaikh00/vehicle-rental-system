package com.rental.service;

import com.rental.dto.BookingRequest;
import com.rental.entity.*;
import com.rental.repository.BookingRepository;
import com.rental.repository.CustomerRepository;
import com.rental.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public Booking createBooking(
            BookingRequest request){

        Customer customer =
                customerRepository.findById(
                                request.getCustomerId())
                        .orElseThrow();

        Vehicle vehicle =
                vehicleRepository.findById(
                                request.getVehicleId())
                        .orElseThrow();

        if(!vehicle.getAvailable()){

            throw new RuntimeException(
                    "Vehicle is already booked");
        }

        vehicle.setAvailable(false);

        vehicleRepository.save(vehicle);

        Booking booking =
                Booking.builder()
                        .customer(customer)
                        .vehicle(vehicle)
                        .startDate(request.getStartDate())
                        .expectedReturnDate(
                                request.getExpectedReturnDate())
                        .status(BookingStatus.BOOKED)
                        .damageReported(false)
                        .lateCharge(BigDecimal.ZERO)
                        .build();

        return bookingRepository.save(booking);
    }

    public Booking returnVehicle(
            Long bookingId,
            Boolean damage){

        Booking booking =
                bookingRepository.findById(
                                bookingId)
                        .orElseThrow();

        booking.setActualReturnDate(
                LocalDate.now());

        booking.setStatus(
                BookingStatus.RETURNED);

        booking.setDamageReported(
                damage);

        Vehicle vehicle =
                booking.getVehicle();

        vehicle.setAvailable(true);

        vehicleRepository.save(vehicle);

        long lateDays =
                ChronoUnit.DAYS.between(
                        booking.getExpectedReturnDate(),
                        booking.getActualReturnDate());

        if(lateDays > 0){

            booking.setLateCharge(

                    vehicle.getPricePerDay()
                            .multiply(
                                    BigDecimal.valueOf(
                                            lateDays))
            );
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookings(){

        return bookingRepository.findAll();
    }
}