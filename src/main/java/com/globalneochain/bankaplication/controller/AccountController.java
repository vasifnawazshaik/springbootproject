package com.globalneochain.bankaplication.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @PostMapping("/create")
    public String createAccount() {
        return "Account created successfully";
    }

    @GetMapping("/accountNumber")
    public String getAccountDetails() {
        return "Account details for account number: " ;
    }

   
}
