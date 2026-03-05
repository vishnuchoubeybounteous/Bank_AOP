package com.vishnu.bank.service;

import org.springframework.stereotype.Service;

@Service
public class AuditService {
    public void logTransaction(String action) {
        System.out.println("Audit logged: " + action);
    }
}
