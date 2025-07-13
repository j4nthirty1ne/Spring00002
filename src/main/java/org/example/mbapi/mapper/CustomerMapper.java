package org.example.mbapi.mapper;
import org.example.mbapi.domain.Customer;
import org.example.mbapi.dto.CreateCustomerRequest;
import org.example.mbapi.dto.CustomerResponse;
import org.example.mbapi.dto.UpdateCustomerRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface CustomerMapper {
    // DTO to Model
    // Model to DTO
    // what is source data (parameter)
    // what is target data (return type)

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(
            UpdateCustomerRequest updateCustomerRequest,
            @MappingTarget Customer customer
    );

    CustomerResponse mapCustomerToCustomerResponse(org.example.mbapi.domain.Customer customer);

    Customer fromCreateCustomerRequest(CreateCustomerRequest customerRequest);


}
