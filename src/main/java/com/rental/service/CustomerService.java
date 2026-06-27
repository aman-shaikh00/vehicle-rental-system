package com.rental.service;

import com.rental.dto.CustomerRequest;
import com.rental.entity.Customer;
import com.rental.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Customer createCustomer(
            CustomerRequest request){

        Customer customer =
                Customer.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .phone(request.getPhone())
                        .build();

        return customerRepository.save(customer);
    }

    public List<Customer> getCustomers(){

        return customerRepository.findAll();
    }
}