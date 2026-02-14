package com.idm.insurancepolicyservicev1.service.impl;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import com.idm.insurancepolicyservicev1.exception.InvalidPolicyDateException;
import com.idm.insurancepolicyservicev1.exception.NoCustomerPoliciesException;
import com.idm.insurancepolicyservicev1.exception.PolicyAlreadyCanceledException;
import com.idm.insurancepolicyservicev1.exception.PolicyNotFoundException;
import com.idm.insurancepolicyservicev1.mapper.PolicyMapper;
import com.idm.insurancepolicyservicev1.repository.PolicyRepository;
import com.idm.insurancepolicyservicev1.service.PolicyService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PolicyServiceImpl implements PolicyService {

    private final PolicyRepository policyRepository;
    private final PolicyMapper policyMapper;
    private static final String POLICY_NUMBER_PREFIX = "POL-";

    public PolicyServiceImpl(PolicyRepository policyRepository, PolicyMapper policyMapper) {
        this.policyRepository = policyRepository;
        this.policyMapper = policyMapper;
    }

    @Override
    public Mono<PolicyResponse> createPolicy(PolicyRequest policyRequest) {

        Predicate<PolicyRequest> dateValidator = request -> request.startDate().isBefore(request.endDate());

        Supplier<String> policyNumberGenerator = () -> POLICY_NUMBER_PREFIX + UUID.randomUUID();

        return Mono.just(policyRequest)
                .filter(dateValidator)
                .switchIfEmpty(Mono.error(new InvalidPolicyDateException()))
                .map(request -> policyMapper.toPolicyEntity(request, policyNumberGenerator.get()))
                .flatMap(policyRepository::save)
                .map(policyMapper::toPolicyResponse);
    }

    @Override
    public Mono<PolicyResponse> getPolicyByPolicyNumber(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber)
                .switchIfEmpty(Mono.error(new PolicyNotFoundException(policyNumber)))
                .map(policyMapper::toPolicyResponse);
    }

    @Override
    public Flux<PolicyResponse> getPoliciesByCustomer(String customerDocument) {
        return policyRepository.findAllByCustomerDocument(customerDocument)
                .switchIfEmpty(Flux.error(new NoCustomerPoliciesException(customerDocument)))
                .map(policyMapper::toPolicyResponse);
    }

    @Override
    public Mono<PolicyResponse> cancelPolicy(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber)
                .switchIfEmpty(Mono.error(new PolicyNotFoundException(policyNumber)))
                .flatMap(policy -> {
                    if (!policy.getActive()) {
                        return Mono.error(new PolicyAlreadyCanceledException(policyNumber));
                    }

                    policy.setActive(false);
                    return policyRepository.save(policy);
                })
                .map(policyMapper::toPolicyResponse);
    }
}
