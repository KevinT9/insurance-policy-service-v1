package com.idm.insurancepolicyservicev1.exception;

public class PolicyNotFoundException extends RuntimeException {
    public PolicyNotFoundException(String policyNumber) {
        super("Policy not found with number: " + policyNumber);
    }
}