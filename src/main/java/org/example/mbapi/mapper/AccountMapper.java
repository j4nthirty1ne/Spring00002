package org.example.mbapi.mapper;

import org.example.mbapi.domain.Account;
import org.example.mbapi.dto.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    AccountResponse toAccountResponse(Account account);
    Account toAccount(CreateAccountRequest request);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAccountFromDto(UpdateAccountRequest request, @MappingTarget Account account);
}