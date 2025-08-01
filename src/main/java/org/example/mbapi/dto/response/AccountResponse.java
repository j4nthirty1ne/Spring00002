// src/main/java/org/example/mbapi/dto/AccountResponse.java
package org.example.mbapi.dto.response;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        String actName,
        String actNo,
        BigDecimal balance,
        BigDecimal overLimit,
        String accountType
) {
}
