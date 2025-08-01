package org.example.mbapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.mbapi.dto.request.CreateAccountTypeRequest;
import org.example.mbapi.dto.response.AccountTypeResponse;
import org.example.mbapi.service.AccountTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account-types")
@RequiredArgsConstructor
public class AccountTypeController {

    private final AccountTypeService accountTypeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountTypeResponse createAccountType(@Valid @RequestBody CreateAccountTypeRequest createAccountTypeRequest) {

        return accountTypeService.createAccountType(createAccountTypeRequest);
    }
}
