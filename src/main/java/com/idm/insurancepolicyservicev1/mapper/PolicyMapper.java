
package com.idm.insurancepolicyservicev1.mapper;

import com.idm.insurancepolicyservicev1.dto.PolicyRequest;
import com.idm.insurancepolicyservicev1.dto.PolicyResponse;
import com.idm.insurancepolicyservicev1.entity.Policy;
import org.springframework.stereotype.Component;

@Component
public class PolicyMapper {

    /**
     * Convierte un objeto PolicyRequest a Policy
     */
    public Policy toPolicyEntity(PolicyRequest policyRequest, String policyNumber) {
        Policy policy = new Policy();
        policy.setPolicyNumber(policyNumber);
        policy.setCustomerDocument(policyRequest.customerDocument());
        policy.setType(policyRequest.type());
        policy.setCoverageAmount(policyRequest.coverageAmount());
        policy.setPremium(policyRequest.premium());
        policy.setStartDate(policyRequest.startDate());
        policy.setEndDate(policyRequest.endDate());
        policy.setActive(true);
        return policy;
    }

    /**
     * Convierte una entidad Policy a PolicyResponse
     */
    public PolicyResponse toPolicyResponse(Policy policy) {
        return new PolicyResponse(
                policy.getId(),
                policy.getPolicyNumber(),
                policy.getCustomerDocument(),
                policy.getType(),
                policy.getCoverageAmount(),
                policy.getPremium(),
                policy.getStartDate(),
                policy.getEndDate(),
                policy.getActive()
        );
    }
}