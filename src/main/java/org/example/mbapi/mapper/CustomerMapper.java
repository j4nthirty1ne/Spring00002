package org.example.mbapi.mapper;

import org.example.mbapi.domain.Customer;
import org.example.mbapi.dto.request.CreateCustomerRequest;
import org.example.mbapi.dto.request.UpdateCustomerRequest;
import org.example.mbapi.dto.response.CustomerResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueMappingStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(UpdateCustomerRequest updateCustomerRequest,
                             @MappingTarget Customer customer);

    CustomerResponse toCustomerResponse(Customer customer);

    Customer fromCreateCustomerRequest(CreateCustomerRequest createCustomerRequest);

}
