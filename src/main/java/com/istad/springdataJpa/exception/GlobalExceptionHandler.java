package com.istad.springdataJpa.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<RestErrorResponse> handleService(MethodArgumentNotValidException ex) {
        RestErrorResponse restErrorResponse  = RestErrorResponse.builder()
                .message("Business Logic error")
                .code(ex.getStatusCode().value())
                .status(ex.getStatusCode().toString())
                .timestamp(Instant.now())
                .detailError(ex.getFieldErrors())
                .build();

        return ResponseEntity.badRequest().body(restErrorResponse);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        List<FieldResponse> errors = new ArrayList<>();
        ex.getFieldErrors()
                .forEach(fieldError -> {
                    String field = fieldError.getField();
                    String message = fieldError.getDefaultMessage();
                    errors.add(new FieldResponse(field, message));
                });

      return RestErrorResponse.builder()
              .message("Request validation error")
              .code(HttpStatus.BAD_REQUEST.value())
              .status(HttpStatus.BAD_REQUEST.getReasonPhrase())
              .timestamp(Instant.now())
              .detailError(errors)
              .build();

    }
}
