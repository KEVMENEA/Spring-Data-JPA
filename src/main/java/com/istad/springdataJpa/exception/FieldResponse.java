package com.istad.springdataJpa.exception;

public record FieldResponse(
        String field,
        String message
) {
}
