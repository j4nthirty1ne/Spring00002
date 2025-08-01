package org.example.mbapi.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.mbapi.domain.KYC;
import org.example.mbapi.repository.KYCRepository;
import org.example.mbapi.service.KYCService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class KYCServiceImpl implements KYCService {
    private final KYCRepository kycRepository;


    @Override
    public void verifyCustomerByNationalCardId(String nationalCardId) {
        KYC kyc = kycRepository
                .findByNationalCardId(nationalCardId)
                .orElseThrow(()->new EntityNotFoundException("NationalCardId not found"));

        kyc.setIsVerified(true);
        kycRepository.save(kyc);
    }
}
