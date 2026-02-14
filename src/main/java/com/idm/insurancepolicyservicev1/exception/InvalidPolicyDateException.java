package com.idm.insurancepolicyservicev1.exception;

public class InvalidPolicyDateException extends RuntimeException {
    public InvalidPolicyDateException() {
        super("Start date must be before end date");
    }
}