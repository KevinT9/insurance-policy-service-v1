CREATE TABLE policies
(
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    policy_number     VARCHAR(100),
    customer_document VARCHAR(20),
    type              VARCHAR(50),
    coverage_amount   DECIMAL(15, 2),
    premium           DECIMAL(15, 2),
    start_date        DATE,
    end_date          DATE,
    active            BOOLEAN
);

INSERT INTO policies (policy_number, customer_document, type, coverage_amount, premium, start_date, end_date, active)
VALUES
    ('POL-TEST-001', '12345678', 'AUTO', 50000.00, 500.00, '2024-01-01', '2025-01-01', true),
    ('POL-TEST-002', '87654321', 'HOME', 300000.00, 2000.00, '2024-01-15', '2025-01-15', true);