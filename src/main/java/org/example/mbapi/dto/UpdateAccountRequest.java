package org.example.mbapi.dto;

import java.math.BigDecimal;

public record UpdateAccountRequest(

        String actName,
        BigDecimal overLimit
) {
}
