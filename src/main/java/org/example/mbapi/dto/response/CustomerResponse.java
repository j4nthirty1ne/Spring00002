package org.example.mbapi.dto.response;

public record CustomerResponse(
        String fullName,
        String email,
        String phoneNumber,
        String gender
) {
}
