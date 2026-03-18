package com.kartikey.loan_system.loan;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    // APPLY LOAN
    @PostMapping("/apply")
    public ResponseEntity<LoanResponseDto> applyLoan(
            @Valid @RequestBody LoanRequestDto request) {

        return ResponseEntity.ok(
                loanService.applyLoan(request)
        );
    }

    // SEE USER LOANS (temporary userId = 1 until JWT added)
    @GetMapping("/my-loans")
    public ResponseEntity<Page<LoanResponseDto>> getMyLoans(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return ResponseEntity.ok(
                loanService.getLoansByUser(1L, page, size)
        );
    }

    // GET ALL LOANS WITH PAGINATION
    @GetMapping
    public ResponseEntity<Page<LoanResponseDto>> getAllLoans(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return ResponseEntity.ok(
                loanService.getAllLoans(page, size, sortBy, direction)
        );
    }

    // APPROVE LOAN
    @PutMapping("/approve/{loanId}")
    public ResponseEntity<LoanResponseDto> approveLoan(@PathVariable Long loanId) {
        return ResponseEntity.ok(
                loanService.approveLoan(loanId)
        );

    }

    @GetMapping("/{id}/balance")
    public LoanResponseDto getLoanBalance(@PathVariable Long id) {
        return loanService.getLoanBalance(id);
    }

    // REJECT LOAN
    @PutMapping("/reject/{loanId}")
    public ResponseEntity<LoanResponseDto> rejectLoan(@PathVariable Long loanId) {
        return ResponseEntity.ok(
                loanService.rejectLoan(loanId)
        );
    }
}