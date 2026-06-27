package com.rental.controller;

import com.rental.dto.CustomerRequest;
import com.rental.entity.Customer;
import com.rental.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public Customer createCustomer(
            @RequestBody CustomerRequest request){

        return customerService.createCustomer(request);
    }

    @GetMapping
    public List<Customer> getCustomers(){

        return customerService.getCustomers();
    }
}