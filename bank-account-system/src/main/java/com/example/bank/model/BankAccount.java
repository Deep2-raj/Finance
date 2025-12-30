package com.example.bank.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "account_type")
public abstract class BankAccount {

    @Id
    private String accountNumber;

    private String ownerName;

    private BigDecimal balance;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "bankAccount", orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "bankAccount", orphanRemoval = true)
//    private List<Transaction> transactions = new ArrayList<>();

    // ---------------- Constructors ----------------
    public BankAccount(String accountNumber, String ownerName, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public BankAccount() {}

    // ---------------- Business Methods ----------------
    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);

        Transaction tx = new Transaction(this, "DEPOSIT", amount);
        tx.setBankAccount(this);   // ensure relationship is set both ways
        transactions.add(tx);
    }

    public boolean withdraw(BigDecimal amount) {
        if (balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);

            Transaction tx = new Transaction(this, "WITHDRAW", amount);
            tx.setBankAccount(this);   // ensure relationship is set both ways
            transactions.add(tx);

            return true;
        }
        return false;
    }


    // ---------------- Getters & Setters ----------------
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}
