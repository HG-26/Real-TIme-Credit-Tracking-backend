
package com.credex.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "credit_accounts")
public class CreditAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String providerName;

    private String category;

    private Double balance;

    private Double used;

    private Double allocated;

    private LocalDate expiryDate;

    private String status;

    public CreditAccount() {
    }

    public CreditAccount(
            String providerName,
            String category,
            Double balance,
            Double used,
            Double allocated,
            LocalDate expiryDate,
            String status) {

        this.providerName = providerName;
        this.category = category;
        this.balance = balance;
        this.used = used;
        this.allocated = allocated;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }
@JsonProperty("name")
public String getProviderName() {
    return providerName;
}
    public String getCategory() {
        return category;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getUsed() {
        return used;
    }

    public Double getAllocated() {
        return allocated;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setUsed(Double used) {
        this.used = used;
    }

    public void setAllocated(Double allocated) {
        this.allocated = allocated;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
