package com.rental.service;

import com.rental.dto.VehicleRequest;
import com.rental.entity.Vehicle;
import com.rental.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle addVehicle(
            VehicleRequest request){

        Vehicle vehicle =
                Vehicle.builder()
                        .brand(request.getBrand())
                        .model(request.getModel())
                        .vehicleNumber(request.getVehicleNumber())
                        .vehicleType(request.getVehicleType())
                        .pricePerDay(request.getPricePerDay())
                        .available(true)
                        .build();

        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getVehicles(){

        return vehicleRepository.findAll();
    }

    public List<Vehicle> getAvailableVehicles(){

        return vehicleRepository.findByAvailableTrue();
    }
}