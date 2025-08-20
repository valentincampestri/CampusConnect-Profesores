package com.campusconnect.teachersportal.common.errors;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
    String code,
    String message,
    Object details
) {
    public ErrorResponse(String code, String message) {
        this(code, message, null);
    }
}
