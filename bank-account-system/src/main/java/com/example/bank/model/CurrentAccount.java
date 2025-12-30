package com.example.bank.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CURRENT")
public class CurrentAccount extends BankAccount {

    private BigDecimal overdraftLimit;

    public CurrentAccount() {}

    public CurrentAccount(String accountNumber, String ownerName, BigDecimal balance, BigDecimal overdraftLimit) {
        super(accountNumber, ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        // Allow withdrawal within overdraft limit
        if (getBalance().add(overdraftLimit).compareTo(amount) >= 0) {
            setBalance(getBalance().subtract(amount));

            Transaction tx = new Transaction(this, "WITHDRAW", amount);
            tx.setBankAccount(this);   // ensure both sides of relation are in sync
            getTransactions().add(tx);

            return true;
        }
        return false;
    }

    // ---------- Getters & Setters ----------
    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(BigDecimal overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
}
