package com.kartikey.loan_system.loan;

import org.springframework.data.domain.Page;

public interface LoanService {

    LoanResponseDto applyLoan(LoanRequestDto request);

    Page<LoanResponseDto> getAllLoans(int page, int size, String sortBy, String direction);

    Page<LoanResponseDto> getLoansByUser(Long userId, int page, int size);

    LoanResponseDto approveLoan(Long loanId);

    LoanResponseDto getLoanBalance(Long loanId);

    LoanResponseDto rejectLoan(Long loanId);
}