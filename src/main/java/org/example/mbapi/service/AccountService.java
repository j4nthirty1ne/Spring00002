package org.example.mbapi.service;

import org.example.mbapi.dto.*;

import java.util.List;


/**
 * Service interface for managing account operations.
 *
 * @since 1.0
 * @author Antony
 */
public interface AccountService {

    /**
     * Creates a new account based on the provided request data.
     *
     * @param createAccountRequest the request object containing account details
     * @return the response object containing created account information
     */
    AccountResponse createNew(CreateAccountRequest createAccountRequest);

}