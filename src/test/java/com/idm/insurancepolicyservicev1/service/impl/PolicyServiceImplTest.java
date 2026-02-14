package com.idm.insurancepolicyservicev1.service.impl;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import com.idm.insurancepolicyservicev1.entity.Policy;
import com.idm.insurancepolicyservicev1.exception.InvalidPolicyDateException;
import com.idm.insurancepolicyservicev1.exception.NoCustomerPoliciesException;
import com.idm.insurancepolicyservicev1.exception.PolicyNotFoundException;
import com.idm.insurancepolicyservicev1.mapper.PolicyMapper;
import com.idm.insurancepolicyservicev1.repository.PolicyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PolicyServiceImpl Tests")
class PolicyServiceImplTest {

    @Mock
    private PolicyRepository policyRepository;

    @Mock
    private PolicyMapper policyMapper;

    @InjectMocks
    private PolicyServiceImpl policyService;

    private PolicyRequest request;
    private PolicyResponse response;
    private Policy policy;

    @BeforeEach
    void setup() {
        request = new PolicyRequest(
                "12345678",
                "AUTO",
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(100),
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 1, 1)
        );

        response = new PolicyResponse(
                1L,
                "POL-2025-001",
                "12345678",
                "AUTO",
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(100),
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 1, 1),
                true
        );

        policy = new Policy();
        policy.setId(1L);
        policy.setPolicyNumber("POL-2025-001");
        policy.setCustomerDocument("12345678");
        policy.setType("AUTO");
        policy.setCoverageAmount(BigDecimal.valueOf(10000));
        policy.setPremium(BigDecimal.valueOf(100));
        policy.setStartDate(LocalDate.of(2025, 1, 1));
        policy.setEndDate(LocalDate.of(2026, 1, 1));
        policy.setActive(true);
    }

    @Test
    @DisplayName("Should create policy with valid dates")
    void testCreatePolicySuccess() {
        when(policyMapper.toPolicyEntity(eq(request), anyString())).thenReturn(policy);
        when(policyRepository.save(policy)).thenReturn(Mono.just(policy));
        when(policyMapper.toPolicyResponse(policy)).thenReturn(response);

        StepVerifier.create(policyService.createPolicy(request))
                .expectNext(response)
                .verifyComplete();

        verify(policyRepository, times(1)).save(policy);
    }

    @Test
    @DisplayName("Should throw error when start date after end date")
    void testCreatePolicyInvalidDates() {
        PolicyRequest invalidRequest = new PolicyRequest(
                "12345678",
                "AUTO",
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(100),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2025, 1, 1)
        );

        StepVerifier.create(policyService.createPolicy(invalidRequest))
                .expectError(InvalidPolicyDateException.class)
                .verify();

        verify(policyRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should get policy by policy number")
    void testGetPolicyByNumberSuccess() {
        when(policyRepository.findByPolicyNumber("POL-2025-001")).thenReturn(Mono.just(policy));
        when(policyMapper.toPolicyResponse(policy)).thenReturn(response);

        StepVerifier.create(policyService.getPolicyByPolicyNumber("POL-2025-001"))
                .expectNext(response)
                .verifyComplete();

        verify(policyRepository, times(1)).findByPolicyNumber("POL-2025-001");
    }

    @Test
    @DisplayName("Should throw error when policy not found")
    void testGetPolicyByNumberNotFound() {
        when(policyRepository.findByPolicyNumber("INVALID")).thenReturn(Mono.empty());

        StepVerifier.create(policyService.getPolicyByPolicyNumber("INVALID"))
                .expectError(PolicyNotFoundException.class)
                .verify();
    }

    @Test
    @DisplayName("Should get all policies by customer")
    void testGetPoliciesByCustomerSuccess() {
        when(policyRepository.findAllByCustomerDocument("12345678")).thenReturn(Flux.just(policy));
        when(policyMapper.toPolicyResponse(policy)).thenReturn(response);

        StepVerifier.create(policyService.getPoliciesByCustomer("12345678"))
                .expectNext(response)
                .verifyComplete();

        verify(policyRepository, times(1)).findAllByCustomerDocument("12345678");
    }

    @Test
    @DisplayName("Should throw error when customer has no policies")
    void testGetPoliciesByCustomerNotFound() {
        when(policyRepository.findAllByCustomerDocument("99999999")).thenReturn(Flux.empty());

        StepVerifier.create(policyService.getPoliciesByCustomer("99999999"))
                .expectError(NoCustomerPoliciesException.class)
                .verify();
    }

    @Test
    @DisplayName("Should cancel active policy")
    void testCancelPolicySuccess() {
        when(policyRepository.findByPolicyNumber("POL-2025-001")).thenReturn(Mono.just(policy));
        when(policyRepository.save(any(Policy.class))).thenReturn(Mono.just(policy));
        when(policyMapper.toPolicyResponse(policy)).thenReturn(response);

        StepVerifier.create(policyService.cancelPolicy("POL-2025-001"))
                .expectNext(response)
                .verifyComplete();

        verify(policyRepository, times(1)).save(any(Policy.class));
    }
}