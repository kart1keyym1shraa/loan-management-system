package com.kartikey.loan_system.loan;

import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponseDto toDto(LoanApplication loan) {
        return LoanResponseDto.builder()
                .loanID(loan.getId())
                .amount(loan.getAmount())
                .tenureMonths(loan.getTenureMonths())
                .interestRate(loan.getInterestRate())
                .status(loan.getStatus().name())
                .userId(loan.getUser().getId())
                .emi(loan.getEmi())
                .appliedAt(loan.getAppliedAt())
                .totalInterest(loan.getTotalInterest())
                .totalAmountPayable(loan.getTotalAmountPayable())
                .build();
    }
}