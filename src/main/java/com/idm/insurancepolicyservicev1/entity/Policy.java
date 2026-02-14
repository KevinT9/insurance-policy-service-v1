package com.idm.insurancepolicyservicev1.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name = "policies")
@Data
public class Policy {

    @Id
    private Long id;
    private String policyNumber;
    private String customerDocument;
    private String type;
    private BigDecimal coverageAmount;
    private BigDecimal premium;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean active;
}
