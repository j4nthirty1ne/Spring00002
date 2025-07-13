package org.example.mbapi.dto;

public record UpdateCustomerRequest(
        String fullName,
        String gender,
        String remarks
) {
}
