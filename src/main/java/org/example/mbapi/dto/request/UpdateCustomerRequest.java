package org.example.mbapi.dto.request;

public record UpdateCustomerRequest(
        String fullName,
        String gender,
        String remark
) {
}
