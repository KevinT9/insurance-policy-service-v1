
package com.idm.insurancepolicyservicev1.controller;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import com.idm.insurancepolicyservicev1.service.PolicyService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/policies")
@Slf4j
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping
    public Mono<ResponseEntity<PolicyResponse>> createPolicy(@Valid @RequestBody PolicyRequest policyRequest) {
        log.info("Creating policy for customer: {}", policyRequest.customerDocument());
        return policyService.createPolicy(policyRequest)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response))
                .doOnError(error -> log.error("Error creating policy: {}", error.getMessage()));
    }

    @GetMapping(value = "/{policyNumber}")
    public Mono<ResponseEntity<PolicyResponse>> getPolicies(@PathVariable String policyNumber) {
        log.info("Getting policy by policy number: {}", policyNumber);
        return policyService.getPolicyByPolicyNumber(policyNumber)
                .map(ResponseEntity::ok)
                .doOnError(error -> log.error("Error getting policy: {}", error.getMessage()));
    }

    @GetMapping(value = "/customer/{document}")
    public Flux<PolicyResponse> getPoliciesByDocument(@PathVariable String document) {
        log.info("Getting policies by customer document: {}", document);
        return policyService.getPoliciesByCustomer(document)
                .doOnError(error -> log.error("Error getting policies: {}", error.getMessage()));
    }

    @PutMapping(value = "/{policyNumber}/cancel")
    public Mono<ResponseEntity<Void>> cancelPolicy(@PathVariable String policyNumber) {
        log.info("Canceling policy: {}", policyNumber);
        return policyService.cancelPolicy(policyNumber)
                .map(response -> ResponseEntity.ok().<Void>build())
                .doOnError(error -> log.error("Error canceling policy: {}", error.getMessage()));
    }
}