package org.example.mbapi.mapper;

import org.example.mbapi.domain.Account;
import org.example.mbapi.domain.AccountType;
import org.example.mbapi.dto.request.CreateAccountRequest;
import org.example.mbapi.dto.request.UpdateAccountRequest;
import org.example.mbapi.dto.response.AccountResponse;
import org.example.mbapi.dto.response.AccountTypeResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "actNo", expression = "java(java.util.UUID.randomUUID().toString())")
    @Mapping(target = "accountType", ignore = true)
    Account customerRequestToAccount(CreateAccountRequest createAccountRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);

    @Mapping(target = "accountType", source = "accountType.type")
    AccountResponse accountToAccountResponse(Account account);

    AccountTypeResponse toAccountTypeResponse(AccountType accountType);

}