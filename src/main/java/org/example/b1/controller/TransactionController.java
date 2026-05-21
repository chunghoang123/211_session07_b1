package org.example.b1.controller;

import lombok.RequiredArgsConstructor;
import org.example.b1.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/pay")
    public String pay() {

        transactionService.processPayment("123456", 5000);

        return "Thanh toán thành công";
    }
}