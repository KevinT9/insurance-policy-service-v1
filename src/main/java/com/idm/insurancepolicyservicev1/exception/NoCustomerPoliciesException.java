package com.idm.insurancepolicyservicev1.exception;

public class NoCustomerPoliciesException extends RuntimeException {
    public NoCustomerPoliciesException(String customerDocument) {
        super("No policies found for customer: " + customerDocument);
    }
}