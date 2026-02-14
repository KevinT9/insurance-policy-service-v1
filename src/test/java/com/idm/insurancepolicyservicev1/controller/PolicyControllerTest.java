package com.idm.insurancepolicyservicev1.controller;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import com.idm.insurancepolicyservicev1.service.PolicyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PolicyController Tests")
class PolicyControllerTest {

    @Mock
    private PolicyService policyService;

    @InjectMocks
    private PolicyController policyController;

    private WebTestClient webTestClient;

    private PolicyRequest request;
    private PolicyResponse expectedResponse;

    @BeforeEach
    void setup() {
        webTestClient = WebTestClient.bindToController(policyController).build();
        request = new PolicyRequest(
                "12345678",
                "AUTO",
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(100),
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 1, 1)
        );
        expectedResponse = new PolicyResponse(
                1L,
                "POL-2025-001",
                "123456789",
                "AUTO",
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(100),
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2026, 1, 1),
                true
        );
    }

    @Test
    @DisplayName("Should create policy and return 201 CREATED")
    void testCreatePolicySuccess() {
        when(policyService.createPolicy(request))
                .thenReturn(Mono.just(expectedResponse));

        webTestClient.post()
                .uri("/api/v1/policies")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(PolicyResponse.class)
                .isEqualTo(expectedResponse);

        verify(policyService, times(1)).createPolicy(request);
    }

    @Test
    @DisplayName("Should return 500 when create policy fails")
    void testCreatePolicyError() {
        when(policyService.createPolicy(request))
                .thenReturn(Mono.error(new RuntimeException("Service error")));

        webTestClient.post()
                .uri("/api/v1/policies")
                .bodyValue(request)
                .exchange()
                .expectStatus().is5xxServerError();

        verify(policyService, times(1)).createPolicy(request);
    }

    @Test
    @DisplayName("Should get policy by number and return 200 OK")
    void testGetPolicyByNumberSuccess() {
        String policyNumber = "POL-2025-001";

        when(policyService.getPolicyByPolicyNumber(policyNumber))
                .thenReturn(Mono.just(expectedResponse));

        webTestClient.get()
                .uri("/api/v1/policies/{policyNumber}", policyNumber)
                .exchange()
                .expectStatus().isOk()
                .expectBody(PolicyResponse.class)
                .isEqualTo(expectedResponse);

        verify(policyService, times(1)).getPolicyByPolicyNumber(policyNumber);
    }

    @Test
    @DisplayName("Should cancel policy and return 200 OK")
    void testCancelPolicySuccess() {
        String policyNumber = "POL-2025-001";

        when(policyService.cancelPolicy(policyNumber))
                .thenReturn(Mono.empty());

        webTestClient.put()
                .uri("/api/v1/policies/{policyNumber}/cancel", policyNumber)
                .exchange()
                .expectStatus().isOk();

        verify(policyService, times(1)).cancelPolicy(policyNumber);
    }

}