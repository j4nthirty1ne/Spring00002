
package org.example.mbapi.dto;

import java.math.BigDecimal;

public record CreateAccountRequest(
        String actNo,
        String accountType,
        BigDecimal balance,
        BigDecimal overLimit,
        boolean isDeleted
) {
}