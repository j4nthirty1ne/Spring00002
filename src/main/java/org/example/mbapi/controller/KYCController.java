package org.example.mbapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.service.KYCService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class KYCController {

    private final KYCService kycService;

    @PutMapping("/customers/{nationalCardId}/verify")
    ResponseEntity<String> verify(@PathVariable String nationalCardId) {
        kycService.verifyCustomerByNationalCardId(nationalCardId);
        return ResponseEntity.ok().body("Customer has been verified successfully");
    }

}