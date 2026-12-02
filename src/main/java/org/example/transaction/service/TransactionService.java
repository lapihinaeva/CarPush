package org.example.transaction.service;

import org.example.transaction.dto.TransactionRequest;
import org.example.transaction.entity.Transaction;
import org.example.transaction.entity.TransactionCategory;
import org.example.transaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void addTransaction(Long userId, TransactionRequest request) {
        Transaction transaction = new Transaction();
        transaction.setUserId(userId);
        transaction.setCategory(TransactionCategory.valueOf(request.getCategory()));
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(transaction);
    }

    public List<Transaction> getUserTransactions(Long userId) {
        return transactionRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public BigDecimal getTotalAmount(Long userId) {
        return getUserTransactions(userId).stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<String> getChartLabels(Long userId) {
        Map<TransactionCategory, BigDecimal> grouped = getGroupedTotals(userId);
        List<String> labels = new ArrayList<>();

        for (TransactionCategory category : grouped.keySet()) {
            labels.add(getCategoryDisplayName(category));
        }

        return labels;
    }

    public List<BigDecimal> getChartValues(Long userId) {
        Map<TransactionCategory, BigDecimal> grouped = getGroupedTotals(userId);
        return new ArrayList<>(grouped.values());
    }

    private Map<TransactionCategory, BigDecimal> getGroupedTotals(Long userId) {
        List<Transaction> transactions = getUserTransactions(userId);

        Map<TransactionCategory, BigDecimal> grouped = new LinkedHashMap<>();
        for (Transaction transaction : transactions) {
            grouped.put(
                    transaction.getCategory(),
                    grouped.getOrDefault(transaction.getCategory(), BigDecimal.ZERO).add(transaction.getAmount())
            );
        }

        return grouped;
    }

    public String getCategoryDisplayName(TransactionCategory category) {
        return switch (category) {
            case FUEL -> "Топливо";
            case PARKING -> "Парковка";
            case CAR_WASH -> "Мойка";
            case SERVICE -> "Сервис";
            case FINES -> "Штрафы";
            case TOLL_ROADS -> "Платные дороги";
            case INSURANCE -> "Страховка";
            case OTHER -> "Другое";
        };
    }
}