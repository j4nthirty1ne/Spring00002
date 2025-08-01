package org.example.mbapi.dto.request;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record UpdateAccountRequest(
        String actName,
        BigDecimal balance
) { }
