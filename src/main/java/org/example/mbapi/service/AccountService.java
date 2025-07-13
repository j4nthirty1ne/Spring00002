package org.example.mbapi.service;

import org.example.mbapi.dto.*;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(CreateAccountRequest request);
    List<AccountResponse> findAllAccounts();
    AccountResponse findByActNo(String actNo);
    List<AccountResponse> findByCustomer(Long customerId);
    void deleteByActNo(String actNo);
    AccountResponse updateByActNo(String actNo, UpdateAccountRequest request);
    AccountResponse disableByActNo(String actNo);
}