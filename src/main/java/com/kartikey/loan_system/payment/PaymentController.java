package com.kartikey.loan_system.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/pay")
    public ResponseEntity<Payment> payEmi(
            @RequestParam Long loanId,
            @RequestParam BigDecimal amount) {

        return ResponseEntity.ok(
                paymentService.payEmi(loanId, amount)
        );
    }
}