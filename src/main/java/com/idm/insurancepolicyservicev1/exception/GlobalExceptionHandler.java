package com.idm.insurancepolicyservicev1.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(PolicyNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePolicyNotFoundException(PolicyNotFoundException ex, ServerWebExchange request) {
        log.warn(ex.getMessage());
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(InvalidPolicyDateException.class)
    public ResponseEntity<ErrorResponse> handleInvalidPolicyDateException(InvalidPolicyDateException ex, ServerWebExchange request) {
        log.warn(ex.getMessage());
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
    }

    @ExceptionHandler(PolicyAlreadyCanceledException.class)
    public ResponseEntity<ErrorResponse> handlePolicyAlreadyCanceledException(PolicyAlreadyCanceledException ex, ServerWebExchange request) {
        log.warn(ex.getMessage());
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(), request);
    }

    @ExceptionHandler(NoCustomerPoliciesException.class)
    public ResponseEntity<ErrorResponse> handleNoCustomerPoliciesException(NoCustomerPoliciesException ex, ServerWebExchange request) {
        log.warn(ex.getMessage());
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(ServerWebExchange request) {
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred", request);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String message, ServerWebExchange request) {
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequest().getURI().toString()
        );
        return new ResponseEntity<>(response, status);
    }

}
