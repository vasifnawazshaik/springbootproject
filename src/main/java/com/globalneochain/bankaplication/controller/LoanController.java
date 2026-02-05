package com.globalneochain.bankaplication.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @PostMapping("/apply")
    public String applyLoan() {
        return "Loan applied successfully";
    }

    @GetMapping("/loanId")
    public String getLoanDetails() {
        return "Loan details for loan ID: " ;
    }

    @PutMapping("/loanId/approve")
    public String approveLoan() {
        return "Loan approved for loan ID: " ;
    }
}
