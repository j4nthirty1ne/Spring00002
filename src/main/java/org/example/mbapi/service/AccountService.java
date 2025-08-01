package org.example.mbapi.service;

import org.example.mbapi.dto.request.CreateAccountRequest;
import org.example.mbapi.dto.request.CustomerPhoneNumberRequest;
import org.example.mbapi.dto.request.UpdateAccountRequest;
import org.example.mbapi.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest createAccountRequest);

    List<AccountResponse> findAll();

    AccountResponse findAccountByActNo(String actNo);

    void disableAccountByActNo(String actNo);

    void deleteAccountByActNo(String actNo);

    AccountResponse updateAccount(String actNo, UpdateAccountRequest request);

    List<AccountResponse> findAccountByCustomerPhone(CustomerPhoneNumberRequest customerPhoneNumberRequest);

}
