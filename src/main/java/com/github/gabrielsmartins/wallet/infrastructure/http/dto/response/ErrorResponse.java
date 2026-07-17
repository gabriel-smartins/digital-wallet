package com.github.gabrielsmartins.wallet.infrastructure.http.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        LocalDateTime timestamp,
        Integer status,
        String error,
        String message,
        List<FieldErrorDetail> details
) {
    public record FieldErrorDetail(String field, String message) {
    }
}
