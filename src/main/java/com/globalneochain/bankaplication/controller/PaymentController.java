package com.globalneochain.bankaplication.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping("/transfer")
    public String transferMoney() {

        return "Transferred ₹ from fromAccount to toAccount";
    }

    @GetMapping("/status")
    public String getPaymentStatus() {
        return "Payment status for transaction ID: ";
    }
}
