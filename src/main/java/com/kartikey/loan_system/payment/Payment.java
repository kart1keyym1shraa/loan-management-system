package com.kartikey.loan_system.payment;

import com.kartikey.loan_system.loan.LoanApplication;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private LoanApplication loan;

    private BigDecimal amount;

    private LocalDateTime paidAt;

    private String status;

}