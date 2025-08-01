package org.example.mbapi.service;

import org.example.mbapi.dto.CreateCustomerRequest;
import org.example.mbapi.dto.CustomerResponse;
import org.example.mbapi.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {

    void disableByPhoneNumber(String phoneNumber);

    CustomerResponse updateByPhoneNumber(String phoneNumber,
                                         UpdateCustomerRequest updateCustomerRequest);

    CustomerResponse findByPhoneNumber(String phoneNumber);

    List<CustomerResponse> findAll();

    CustomerResponse createNew(CreateCustomerRequest createCustomerRequest);

}

