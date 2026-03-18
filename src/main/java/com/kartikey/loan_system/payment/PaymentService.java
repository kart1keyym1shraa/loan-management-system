package com.kartikey.loan_system.payment;

import com.kartikey.loan_system.loan.LoanApplication;
import com.kartikey.loan_system.loan.LoanApplicationRepository;
import com.kartikey.loan_system.loan.LoanStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final LoanApplicationRepository loanRepo;

    @Transactional
    public Payment payEmi(Long loanId, BigDecimal amount) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        // 1️⃣ Check loan status
        if (loan.getStatus() != LoanStatus.ACTIVE) {
            throw new RuntimeException("Loan is not active. Payment not allowed.");
        }

        // 2️⃣ Protect against null paidAmount
        BigDecimal currentPaid = loan.getPaidAmount() == null
                ? BigDecimal.ZERO
                : loan.getPaidAmount();

        BigDecimal remainingAmount = loan.getRemainingAmount();

        // 3️⃣ Prevent overpayment
        if (amount.compareTo(remainingAmount) > 0) {
            throw new RuntimeException("Payment exceeds remaining loan amount");
        }

        // 4️⃣ Save payment record
        Payment payment = new Payment();
        payment.setLoan(loan);
        payment.setAmount(amount);
        payment.setPaidAt(LocalDateTime.now());
        payment.setStatus("SUCCESS");

        // 5️⃣ Update loan balance
        BigDecimal newPaid = currentPaid.add(amount);
        loan.setPaidAmount(newPaid);

        BigDecimal newRemaining = remainingAmount.subtract(amount);
        loan.setRemainingAmount(newRemaining);

        // 6️⃣ Auto close loan
        if (newRemaining.compareTo(BigDecimal.ZERO) == 0) {
            loan.setStatus(LoanStatus.CLOSED);
            loan.setClosedAt(LocalDateTime.now());
        }

        loanRepo.save(loan);

        return paymentRepository.save(payment);
    }
}