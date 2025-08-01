package org.example.mbapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.dto.*;
import org.example.mbapi.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public AccountResponse createNew(CreateAccountRequest createAccountRequest) {
        return accountService.createNew(createAccountRequest);
    }
}