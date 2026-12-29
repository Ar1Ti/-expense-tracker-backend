
package com.expensetracker.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.expensetracker.dto.DashboardResponse;
import com.expensetracker.entity.Transaction;
import com.expensetracker.entity.User;
import com.expensetracker.repository.TransactionRepository;
import com.expensetracker.repository.UserRepository;

@Service
public class TransactionService {

	private final TransactionRepository transactionRepository;

	private final UserRepository userRepository;

	public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository) {

		this.transactionRepository = transactionRepository;
		this.userRepository = userRepository;
	}

	public Transaction saveTransaction(Transaction transaction) {

		Long userId = transaction.getUser().getId();

		User user = userRepository.findById(userId).orElse(null);

		if (user == null) {
			return null;
		}

		transaction.setUser(user);

		return transactionRepository.save(transaction);
	}

	public List<Transaction> getAllTransactions() {
		return transactionRepository.findAll();
	}

	public Transaction getTransactionById(Long id) {

		return transactionRepository.findById(id).orElse(null);

	}

	public List<Transaction> getTransactionsByUserId(Long userId) {

		return transactionRepository.findByUserId(userId);

	}

	public Transaction updateTransaction(Long id, Transaction updatedTransaction) {

		Transaction existingTransaction = transactionRepository.findById(id).orElse(null);

		if (existingTransaction != null) {

			existingTransaction.setType(updatedTransaction.getType());
			existingTransaction.setAmount(updatedTransaction.getAmount());
			existingTransaction.setCategory(updatedTransaction.getCategory());
			existingTransaction.setDate(updatedTransaction.getDate());
			existingTransaction.setDescription(updatedTransaction.getDescription());

			return transactionRepository.save(existingTransaction);
		}

		return null;
	}

	public void deleteTransaction(Long id) {
		transactionRepository.deleteById(id);
	}
	
	
	public BigDecimal getTotalIncome(Long userId) {
	    return transactionRepository.getTotalIncomeByUserId(userId);
	}
	
	public BigDecimal getTotalExpenses(Long userId) {
	    return transactionRepository.getTotalExpensesByUserId(userId);
	}
	
	public DashboardResponse getDashboard(Long userId) {
	    BigDecimal income = getTotalIncome(userId);
	    BigDecimal expenses = getTotalExpenses(userId);
	    BigDecimal balance = income.subtract(expenses);
	    return new DashboardResponse(income, expenses, balance);
	}
	
	public List<Transaction> getTransactionsByUserIdAndType(Long userId, String type) {
	    return transactionRepository.findByUserIdAndType(userId, type);

	}
	
	public List<Transaction> getTransactionsByDateRange(
	        Long userId, LocalDate startDate, LocalDate endDate) {

	    return transactionRepository.findByUserIdAndDateBetween(
	            userId, startDate, endDate);
	}
	
	public List<Transaction> getRecentTransactions(Long userId) {
	    return transactionRepository.findTop5ByUserIdOrderByDateDesc(userId);
	}
	
	
}