package org.example.mbapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.domain.AccountType;
import org.example.mbapi.dto.request.CreateAccountTypeRequest;
import org.example.mbapi.dto.response.AccountTypeResponse;
import org.example.mbapi.mapper.AccountMapper;
import org.example.mbapi.repository.AccountTypeRepository;
import org.example.mbapi.service.AccountTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AccountTypeServiceImpl implements AccountTypeService {
    private final AccountTypeRepository accountTypeRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountTypeResponse createAccountType(CreateAccountTypeRequest request) {
        String normalizedName = request.typeName().toUpperCase(Locale.ROOT);

//        if(accountTypeRepository.existsAccountTypeByTypeName(normalizedName)) {
//            throw new ResponseStatusException(HttpStatus.CONFLICT, "Account type already exists");
//        }

        AccountType accountType = new AccountType();
        accountType.setType(normalizedName);

        return accountMapper.toAccountTypeResponse(accountTypeRepository.save(accountType));
    }
}