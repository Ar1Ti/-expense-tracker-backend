
package com.expensetracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.dto.DashboardResponse;
import com.expensetracker.entity.Transaction;
import com.expensetracker.service.TransactionService;

@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://expense-tracker-frontend-rose-sigma.vercel.app"
	})
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/add")
    public Transaction addTransaction(@RequestBody Transaction transaction) {

        return transactionService.saveTransaction(transaction);

    }
    
    @GetMapping
    public List<Transaction> getAllTransactions() {

        return transactionService.getAllTransactions();

    }
    
    @GetMapping("/user/{userId}")
    public List<Transaction> getTransactionsByUserId(@PathVariable Long userId) {

        return transactionService.getTransactionsByUserId(userId);

    }
    
    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {

        return transactionService.getTransactionById(id);

    }
    
    @GetMapping("/dashboard/{userId}")
    public DashboardResponse getDashboard(@PathVariable Long userId) {
        return transactionService.getDashboard(userId);
    }
    
    @GetMapping("/user/{userId}/type/{type}")
    public List<Transaction> getTransactionsByUserIdAndType(
            @PathVariable Long userId,
            @PathVariable String type) {

        return transactionService.getTransactionsByUserIdAndType(userId, type);
    }
    
    @GetMapping("/user/{userId}/date-range")
    public List<Transaction> getTransactionsByDateRange(
            @PathVariable Long userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return transactionService.getTransactionsByDateRange(
                userId, startDate, endDate);
    }
    
    @GetMapping("/user/{userId}/recent")
    public List<Transaction> getRecentTransactions(@PathVariable Long userId) {

        return transactionService.getRecentTransactions(userId);

    }
    
    @PutMapping("/{id}")
    public Transaction updateTransaction(
            @PathVariable Long id,
            @RequestBody Transaction transaction) {

        return transactionService.updateTransaction(id, transaction);
    }
    
    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {

        transactionService.deleteTransaction(id);

        return "Transaction deleted successfully";

    }
}
