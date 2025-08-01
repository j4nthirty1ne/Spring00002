package org.example.mbapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record CreateAccountTypeRequest(
        @NotBlank(message = "Account type is required")
        String typeName
) {
}

