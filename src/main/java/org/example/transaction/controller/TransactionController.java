package org.example.transaction.controller;

import jakarta.servlet.http.HttpSession;
import org.example.transaction.dto.TransactionRequest;
import org.example.transaction.service.TransactionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transactions/add")
    public String addTransaction(TransactionRequest request, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/register";
        }

        transactionService.addTransaction(userId, request);
        return "redirect:/home";
    }
}