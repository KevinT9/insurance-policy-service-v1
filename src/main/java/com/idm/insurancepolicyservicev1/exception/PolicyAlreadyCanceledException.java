package com.idm.insurancepolicyservicev1.exception;

public class PolicyAlreadyCanceledException extends RuntimeException {
    public PolicyAlreadyCanceledException(String policyNumber) {
        super("Policy is already cancelled: " + policyNumber);
    }
}
