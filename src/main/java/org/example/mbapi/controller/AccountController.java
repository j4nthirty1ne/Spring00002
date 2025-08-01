package org.example.mbapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.mbapi.dto.request.CreateAccountRequest;
import org.example.mbapi.dto.request.CustomerPhoneNumberRequest;
import org.example.mbapi.dto.request.UpdateAccountRequest;
import org.example.mbapi.dto.response.AccountResponse;
import org.example.mbapi.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest) {
        return accountService.createAccount(createAccountRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AccountResponse> findAllAccounts() {
        return accountService.findAll();
    }

    @GetMapping("/{actNo}")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse findAccountByActNo(@PathVariable String actNo) {
        return accountService.findAccountByActNo(actNo);
    }

    @GetMapping("/by-customer-name")
    @ResponseStatus(HttpStatus.OK)
    public List<AccountResponse> findAccountByCustomer(@Valid @RequestBody CustomerPhoneNumberRequest customerPhoneNumberRequest) {
        return accountService.findAccountByCustomerPhone(customerPhoneNumberRequest);
    }

    @PatchMapping("/{actNo}")
    public AccountResponse updateAccount(@PathVariable String actNo, @RequestBody UpdateAccountRequest updateAccountRequest) {
        return accountService.updateAccount(actNo, updateAccountRequest);
    }

    @PutMapping("/disable/{actNo}")
    public ResponseEntity<?> disableAccountByActNo(@PathVariable String actNo) {
        accountService.disableAccountByActNo(actNo);
        return ResponseEntity.status(HttpStatus.OK).body("Your account is successfully disabled");
    }

    @DeleteMapping("/{actNo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccountByActNo(@PathVariable String actNo) {
        accountService.deleteAccountByActNo(actNo);
    }

}