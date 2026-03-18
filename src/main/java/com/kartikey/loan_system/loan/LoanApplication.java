package com.kartikey.loan_system.loan;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.kartikey.loan_system.auth.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;
    private Integer tenureMonths;
    private Double interestRate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

   @JsonIgnore
   @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDateTime appliedAt;

    @Column(precision = 10, scale = 2)
    private BigDecimal emi;

    @Column(precision = 10, scale = 2)
    private BigDecimal totalInterest = BigDecimal.ZERO;

    @Column(precision = 10, scale = 2)
    private BigDecimal totalAmountPayable;

    private LocalDateTime approvedAt;

    private LocalDateTime closedAt;


    @Column(nullable = false)
    private BigDecimal paidAmount = BigDecimal.ZERO;

    @Column(nullable = false)
    private BigDecimal remainingAmount = BigDecimal.ZERO;

}