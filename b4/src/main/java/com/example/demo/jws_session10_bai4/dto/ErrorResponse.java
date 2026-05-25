package com.example.demo.jws_session10_bai4.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        int status,
        String errorCode,
        String message
) {

    public static ErrorResponse badRequest(String errorCode, String message) {
        return new ErrorResponse(400, errorCode, message);
    }

    public static ErrorResponse internalServerError(String message) {
        return new ErrorResponse(500, null, message);
    }
}
