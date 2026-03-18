package com.kartikey.loan_system.loan;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanRequestDto {

    @NotNull
    @Min(1)
    private BigDecimal amount;

    @NotNull
    @Min(1)
    private Integer tenureMonths;

    @NotNull
    @Min(1)
    private Double interestRate;
}