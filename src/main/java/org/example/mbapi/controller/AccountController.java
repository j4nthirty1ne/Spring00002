package org.example.mbapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.dto.*;
import org.example.mbapi.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Validated
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@RequestBody @Validated CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @GetMapping
    public List<AccountResponse> findAllAccounts() {
        return accountService.findAllAccounts();
    }

    @GetMapping("/{actNo}")
    public AccountResponse findByActNo(@PathVariable String actNo) {
        return accountService.findByActNo(actNo);
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountResponse> findByCustomer(@PathVariable Long customerId) {
        return accountService.findByCustomer(customerId);
    }

    @DeleteMapping("/{actNo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByActNo(@PathVariable String actNo) {
        accountService.deleteByActNo(actNo);
    }

    @PutMapping("/{actNo}")
    public AccountResponse updateByActNo(@PathVariable String actNo,
                                         @RequestBody @Validated UpdateAccountRequest request) {
        return accountService.updateByActNo(actNo, request);
    }

    @PatchMapping("/{actNo}/disable")
    public AccountResponse disableByActNo(@PathVariable String actNo) {
        return accountService.disableByActNo(actNo);
    }
}