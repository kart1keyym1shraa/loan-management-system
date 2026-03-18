package com.kartikey.loan_system.loan;

import com.kartikey.loan_system.auth.User;
import com.kartikey.loan_system.auth.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;



import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanApplicationRepository loanRepository;
    private final UserRepository userRepository;
    private final LoanMapper loanMapper;

    @Override
    @Transactional
    public LoanResponseDto applyLoan(LoanRequestDto request) {

        // TEMP USER (jab tak JWT login fully wired nahi hota)
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        LoanApplication loan = LoanApplication.builder()
                .amount(request.getAmount())
                .tenureMonths(request.getTenureMonths())
                .interestRate(request.getInterestRate())
                .status(LoanStatus.APPLIED)
                .user(user)
                .appliedAt(LocalDateTime.now())
                .build();

        return loanMapper.toDto(loanRepository.save(loan));
    }

    @Override
    public Page<LoanResponseDto> getAllLoans(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        // TESTING


        return loanRepository.findAll(pageable)
                .map(loanMapper::toDto);
    }

    @Override
    public Page<LoanResponseDto> getLoansByUser(Long userId, int page, int size) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Pageable pageable = PageRequest.of(page, size);

        return loanRepository.findByUser(user, pageable)
                .map(loanMapper::toDto);
    }


    @Override
    @Transactional
    public LoanResponseDto approveLoan(Long loanId) {

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));

        if (loan.getStatus() != LoanStatus.APPLIED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Only APPLIED loans can be approved");
        }

        BigDecimal principal = loan.getAmount();
        BigDecimal annualRate = BigDecimal.valueOf(loan.getInterestRate());
        int months = loan.getTenureMonths();

        BigDecimal monthlyRate = annualRate
                .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);

        BigDecimal emi;
        BigDecimal totalPayable;
        BigDecimal totalInterest;

        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            emi = principal.divide(BigDecimal.valueOf(months), 2, RoundingMode.HALF_UP);
            totalPayable = principal.setScale(2, RoundingMode.HALF_UP);
            totalInterest = BigDecimal.ZERO;
        } else {
            BigDecimal onePlusRPowerN = (monthlyRate.add(BigDecimal.ONE)).pow(months);
            emi = principal
                    .multiply(monthlyRate)
                    .multiply(onePlusRPowerN)
                    .divide(onePlusRPowerN.subtract(BigDecimal.ONE), 2, RoundingMode.HALF_UP);

            totalPayable = emi.multiply(BigDecimal.valueOf(months)).setScale(2, RoundingMode.HALF_UP);
            totalInterest = totalPayable.subtract(principal).setScale(2, RoundingMode.HALF_UP);
        }

        // 🔥 State initialize
        loan.setStatus(LoanStatus.ACTIVE);
        loan.setApprovedAt(LocalDateTime.now());
        loan.setEmi(emi);
        loan.setTotalAmountPayable(totalPayable);
        loan.setTotalInterest(totalInterest);

        loan.setPaidAmount(BigDecimal.ZERO);
        loan.setRemainingAmount(totalPayable);

        return loanMapper.toDto(loanRepository.save(loan));
    }

    @Transactional
    public LoanResponseDto payEmi(Long loanId, BigDecimal amount) {

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));

        // only running loans can accept payment


        // STEP 4 validation yahi hoga (below explain karunga)
        if (amount.compareTo(loan.getRemainingAmount()) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Amount exceeds remaining balance");
        }

        // update paid amount
        BigDecimal newPaid = loan.getPaidAmount().add(amount);
        loan.setPaidAmount(newPaid);

        // calculate remaining
        BigDecimal remaining = loan.getTotalAmountPayable().subtract(newPaid);
        loan.setRemainingAmount(remaining);

        // auto close logic


        return loanMapper.toDto(loanRepository.save(loan));
    }

    @Override
    public LoanResponseDto getLoanBalance(Long loanId) {

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));

        return loanMapper.toDto(loan);
    }


    @Override
    @Transactional
    public LoanResponseDto rejectLoan(Long loanId) {

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));

        if (loan.getStatus() != LoanStatus.APPLIED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Only APPLIED loans can be rejected");
        }

        loan.setStatus(LoanStatus.REJECTED);

        return loanMapper.toDto(loanRepository.save(loan));
    }
    private void validateProcessableLoan(LoanApplication loan) {

        if (loan.getStatus() != LoanStatus.APPLIED &&
                loan.getStatus() != LoanStatus.PENDING) {

            throw new IllegalStateException("Loan already processed");
        }
    }
    private void validatePendingLoan(LoanApplication loan) {
        if (loan.getStatus() != LoanStatus.PENDING) {
            throw new IllegalStateException("Loan already processed");
        }
    }
}