package com.re.session6_lesson5.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {

    @Async("securityTaskExecutor")
    public void writeAuditLog(
            String toAccount,
            double amount) {

        String threadName =
                Thread.currentThread().getName();

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String currentUser =
                authentication != null
                        ? authentication.getName()
                        : "UNKNOWN";

        System.out.println(
                "[AUDIT] Thread: " + threadName
        );

        System.out.println(
                "[AUDIT] User: " + currentUser
        );

        System.out.println(
                "[AUDIT] Transaction to: "
                        + toAccount
        );

        System.out.println(
                "[AUDIT] Amount: "
                        + amount
        );

        try {

            Thread.sleep(2000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.err.println(
                    "[AUDIT] Audit task interrupted"
            );

            return;
        }

        System.out.println(
                "[AUDIT] Successfully written to database"
        );
    }
}