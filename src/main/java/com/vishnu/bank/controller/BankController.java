package com.vishnu.bank.controller;

import com.vishnu.bank.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BankController {

    @Autowired
    private BankService bankService;

    @PostMapping("/deposit")
    public String deposit(@RequestParam int amount) {
        return bankService.deposit(amount);
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int amount) {
        return bankService.withdraw(amount);
    }

    @GetMapping("/balance")
    public double balance() {
        return bankService.getBalance();
    }
}
