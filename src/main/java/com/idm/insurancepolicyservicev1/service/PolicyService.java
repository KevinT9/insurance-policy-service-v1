package com.idm.insurancepolicyservicev1.service;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PolicyService {
    Mono<PolicyResponse> createPolicy(PolicyRequest policyRequest);
    Mono<PolicyResponse> getPolicyByPolicyNumber(String policyNumber);
    Flux<PolicyResponse> getPoliciesByCustomer(String document);
    Mono<PolicyResponse> cancelPolicy(String policyNumber);

}
