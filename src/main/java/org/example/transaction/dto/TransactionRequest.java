package org.example.transaction.dto;

import java.math.BigDecimal;

public class TransactionRequest {

    private String category;
    private BigDecimal amount;
    private String description;

    public TransactionRequest() {
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}