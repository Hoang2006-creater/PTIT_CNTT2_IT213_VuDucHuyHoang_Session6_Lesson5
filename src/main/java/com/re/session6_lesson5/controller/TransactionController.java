package com.re.session6_lesson5.controller;

import com.re.session6_lesson5.service.BankTransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final BankTransactionService bankTransactionService;

    public TransactionController(
            BankTransactionService bankTransactionService) {

        this.bankTransactionService =
                bankTransactionService;
    }

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam String toAccount,
            @RequestParam double amount) {

        bankTransactionService.executeTransfer(
                toAccount,
                amount
        );

        return "Transfer request accepted";
    }
}