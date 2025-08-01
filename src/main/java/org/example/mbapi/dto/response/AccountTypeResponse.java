package org.example.mbapi.dto.response;

import lombok.Builder;

@Builder
public record AccountTypeResponse(
        String typeName
) {
}