package org.example.mbapi.service;

import jakarta.validation.Valid;
import org.example.mbapi.dto.request.CreateAccountTypeRequest;
import org.example.mbapi.dto.response.AccountTypeResponse;

public interface AccountTypeService {

    AccountTypeResponse createAccountType(@Valid CreateAccountTypeRequest createAccountTypeRequest);

}
