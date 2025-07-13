// src/main/java/org/example/mbapi/dto/AccountResponse.java
package org.example.mbapi.dto;

public record AccountResponse(
        String actNo,
        String accountType,
        Double balance,
        Boolean isDeleted
) {}