package com.vishnu.bank.service;

import com.vishnu.bank.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    private double balance = 1000.0;

    @TrackExecution
    public String deposit(int amount) {
        balance += amount;
        return "Deposited " + amount + ", new balance: " + balance;
    }

    @TrackExecution
    public String withdraw(int amount) {
        if (balance < amount) {
            throw new RuntimeException("Insufficient balance: " + balance);
        }
        balance -= amount;
        return "Withdrew " + amount + ", new balance: " + balance;
    }

    @TrackExecution
    public double getBalance() {
        return balance;
    }
}
