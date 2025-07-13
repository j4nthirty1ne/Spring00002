package org.example.mbapi.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mbapi.domain.Customer;
import org.example.mbapi.dto.CreateCustomerRequest;
import org.example.mbapi.dto.CustomerResponse;
import org.example.mbapi.dto.UpdateCustomerRequest;
import org.example.mbapi.mapper.CustomerMapper;
import org.example.mbapi.repository.CustomerRepository;
import org.example.mbapi.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public List<CustomerResponse> findAll() {
        List<Customer> customers = customerRepository.findAll();
        return customerRepository
                .findAll()
                .stream()
                .map(customerMapper::mapCustomerToCustomerResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse createNew(CreateCustomerRequest createCustomerRequest) {

        if(customerRepository.existsByEmail(createCustomerRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        if (customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        Customer customer = new Customer();
        customer.setFullName(createCustomerRequest.fullName());
        customer.setGender(createCustomerRequest.gender());
        customer.setEmail(createCustomerRequest.email());
        customer.setPhoneNumber(createCustomerRequest.phoneNumber());
        customer.setRemarks(createCustomerRequest.remarks());

        log.info("Creating new customer: {}", customer.getId());
        customerRepository.save(customer);
        log.info("Customer created successfully: {}", customer.getId());
        return customerMapper.mapCustomerToCustomerResponse(customer);
    }

    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {
        return customerRepository.findByPhoneNumber(phoneNumber)
                .map(customer -> CustomerResponse.builder()
                        .fullName(customer.getFullName())
                        .gender(customer.getGender())
                        .email(customer.getEmail())
                        .build())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("No customer found with phone number %s", phoneNumber)));
    }

    @Override
    public CustomerResponse updateByPhoneNumber(String phoneNumber,
                                                UpdateCustomerRequest updateCustomerRequest) {
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Customer not found"));
        customerMapper.toCustomerPartially(updateCustomerRequest, customer);
        customerRepository.save(customer);
        return customerMapper.mapCustomerToCustomerResponse(customer);
    }
}