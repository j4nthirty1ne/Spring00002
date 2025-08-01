// src/main/java/org/example/mbapi/dto/AccountResponse.java
package org.example.mbapi.dto;

import java.math.BigDecimal;

public record AccountResponse(
        String actNo,
        String actName,
        String actCurrency,
        BigDecimal balance,
        Boolean isHide,
        String accountType
) { }
