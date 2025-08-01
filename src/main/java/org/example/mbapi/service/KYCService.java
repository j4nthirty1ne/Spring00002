package org.example.mbapi.service;

import org.springframework.stereotype.Service;

@Service
public interface KYCService {

    void verifyCustomerByNationalCardId(String nationalCardId);

}

