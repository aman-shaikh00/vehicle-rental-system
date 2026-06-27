package com.rental.dto;

import com.rental.entity.VehicleType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class VehicleRequest {

    private String brand;
    private String model;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private BigDecimal pricePerDay;
}