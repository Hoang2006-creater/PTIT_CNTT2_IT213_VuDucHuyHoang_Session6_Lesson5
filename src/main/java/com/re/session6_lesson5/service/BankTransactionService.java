package com.re.session6_lesson5.service;

import org.springframework.stereotype.Service;

@Service
public class BankTransactionService {

    private final AuditLogService auditLogService;

    public BankTransactionService(
            AuditLogService auditLogService) {

        this.auditLogService = auditLogService;
    }

    public void executeTransfer(
            String toAccount,
            double amount) {

        String threadName =
                Thread.currentThread().getName();

        System.out.println(
                "[BANK] Thread: " + threadName
        );

        System.out.println(
                "[BANK] Starting transfer..."
        );

        // Simulate Core Banking transaction
        System.out.println(
                "[BANK] Core Banking: Transferred "
                        + amount
                        + " to account "
                        + toAccount
        );

        // Call another Spring Bean
        auditLogService.writeAuditLog(
                toAccount,
                amount
        );

        System.out.println(
                "[BANK] API transaction flow finished."
        );
    }
}