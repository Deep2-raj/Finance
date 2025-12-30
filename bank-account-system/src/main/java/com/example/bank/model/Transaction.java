package com.example.bank.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime date;

    private String type;

    private BigDecimal amount;

    // ✅ Cheque Number (for deposit & withdraw)
    @Column(name = "cheque_no")
    private String chequeNo;

    @ManyToOne
    @JoinColumn(name = "account_number")
    private BankAccount bankAccount;

    // Default constructor (required by JPA)
    public Transaction(){}

    //public Transaction(String fromAccount, String transferOut, BigDecimal negate, LocalDateTime now) {}
    //new Transaction(fromAccount, "TRANSFER_OUT", amount.negate(), LocalDateTime.now());

    // Constructor with "now" as timestamp
    public Transaction(BankAccount bankAccount, String type, BigDecimal amount) {
        this(bankAccount, type, amount, LocalDateTime.now());
    }

    // Constructor with custom timestamp
    public Transaction(BankAccount bankAccount, String type, BigDecimal amount, LocalDateTime date) {
        this.bankAccount = bankAccount;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }
    // ✅ Unified constructor
    public Transaction(BankAccount bankAccount,
                       String type,
                       BigDecimal amount,
                       String chequeNo,
                       LocalDateTime date) {
        this.bankAccount = bankAccount;
        this.type = type;
        this.amount = amount;
        this.chequeNo = chequeNo;
        this.date = date;
    }


//    public Transaction(String fromAccount, String transferOut, BigDecimal negate, LocalDateTime now) {
//    }

    // Getters & setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    // Alias for consistency with service code
    public void setAccount(BankAccount account) {
        this.bankAccount = account;
    }

    // getters & setters
    public String getChequeNo() {
        return chequeNo;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }
}
