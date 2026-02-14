package com.idm.insurancepolicyservicev1.repository;

import com.idm.insurancepolicyservicev1.entity.Policy;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PolicyRepository extends ReactiveCrudRepository<Policy, Long> {
    Mono<Policy> findByPolicyNumber(String policyNumber);
    Flux<Policy> findAllByCustomerDocument(String customerDocument);
}
