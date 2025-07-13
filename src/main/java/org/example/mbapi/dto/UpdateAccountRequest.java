package org.example.mbapi.dto;

public record UpdateAccountRequest(
        String accountType,
        Double balance
) {}