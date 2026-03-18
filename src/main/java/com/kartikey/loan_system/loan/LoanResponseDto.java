package com.kartikey.loan_system.loan;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class LoanResponseDto {

    private Long loanID;
    private BigDecimal amount;
    private Integer tenureMonths;
    private Double interestRate;
    private String status;
    private Long userId;
    private BigDecimal emi;
    private LocalDateTime appliedAt;
    private BigDecimal totalInterest;
    private BigDecimal totalAmountPayable;
    private BigDecimal paidAmount;
    private BigDecimal remainingAmount;
}