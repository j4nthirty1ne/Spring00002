package org.example.mbapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.mbapi.repository.KYCRepository;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequiredArgsConstructor
public class KYCController {

    private final KYCRepository kycRepository;

}