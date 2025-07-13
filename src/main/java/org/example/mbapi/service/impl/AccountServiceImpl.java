package org.example.mbapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.domain.Account;
import org.example.mbapi.dto.*;
import org.example.mbapi.mapper.AccountMapper;
import org.example.mbapi.repository.AccountRepository;
import org.example.mbapi.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {
        if (accountRepository.existsByActNo(request.actNo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Account number already exists");
        }
        Account account = accountMapper.toAccount(request);
        account.setIsDeleted(false);
        accountRepository.save(account);
        return accountMapper.toAccountResponse(account);
    }

    @Override
    public List<AccountResponse> findAllAccounts() {
        return accountRepository.findAll().stream()
                .map(accountMapper::toAccountResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponse findByActNo(String actNo) {
        Account account = accountRepository.findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        return accountMapper.toAccountResponse(account);
    }

    @Override
    public List<AccountResponse> findByCustomer(Long customerId) {
        return accountRepository.findByCustomerId(customerId).stream()
                .map(accountMapper::toAccountResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteByActNo(String actNo) {
        if (!accountRepository.existsByActNo(actNo)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found");
        }
        accountRepository.deleteByActNo(actNo);
    }

    @Override
    public AccountResponse updateByActNo(String actNo, UpdateAccountRequest request) {
        Account account = accountRepository.findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        accountMapper.updateAccountFromDto(request, account);
        accountRepository.save(account);
        return accountMapper.toAccountResponse(account);
    }

    @Override
    public AccountResponse disableByActNo(String actNo) {
        Account account = accountRepository.findByActNo(actNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        account.setIsDeleted(true);
        accountRepository.save(account);
        return accountMapper.toAccountResponse(account);
    }
}