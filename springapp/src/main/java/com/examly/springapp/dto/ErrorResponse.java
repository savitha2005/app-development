package com.examly.springapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Error response returned when a request fails")
public class ErrorResponse {

    @Schema(description = "Error message describing the reason", example = "Ticket not found")
    private String message;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
