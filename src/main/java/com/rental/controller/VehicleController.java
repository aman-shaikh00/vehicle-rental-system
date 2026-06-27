package com.rental.controller;

import com.rental.dto.VehicleRequest;
import com.rental.entity.Vehicle;
import com.rental.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public Vehicle addVehicle(
            @RequestBody VehicleRequest request){

        return vehicleService.addVehicle(request);
    }

    @GetMapping
    public List<Vehicle> getVehicles(){

        return vehicleService.getVehicles();
    }

    @GetMapping("/available")
    public List<Vehicle> getAvailableVehicles(){

        return vehicleService.getAvailableVehicles();
    }
}