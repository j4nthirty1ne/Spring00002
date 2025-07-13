package org.example.mbapi.service;

import org.example.mbapi.dto.CreateCustomerRequest;
import org.example.mbapi.dto.CustomerResponse;
import org.example.mbapi.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {
    CustomerResponse createNew(CreateCustomerRequest createCustomerRequest);

    CustomerResponse findByPhoneNumber(String phoneNumber);
    CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);

    List<CustomerResponse> findAll();
}
