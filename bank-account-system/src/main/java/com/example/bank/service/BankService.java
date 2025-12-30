package com.example.bank.service;

import com.example.bank.model.BankAccount;
import com.example.bank.model.Transaction;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface BankService {
    BankAccount createSavingsAccount(String accountNumber, String ownerName, BigDecimal initialDeposit, BigDecimal withdrawalLimit);
    BankAccount createCurrentAccount(String accountNumber, String ownerName, BigDecimal initialDeposit, BigDecimal overdraftLimit);
    //final SavingsAccountRepository savingsAccountRepository;
    // Default methods (use current timestamp)
    boolean deposit(String accountNumber, BigDecimal amount);
    boolean withdraw(String accountNumber, BigDecimal amount);

    // Overloaded methods (custom timestamp)
    boolean deposit(String accountNumber, BigDecimal amount, LocalDateTime dateTime);
    boolean withdraw(String accountNumber, BigDecimal amount, LocalDateTime dateTime);

    boolean deposit(String accountNumber,
                    BigDecimal amount,
                    String chequeNo,
                    LocalDateTime dateTime);

    boolean withdraw(String accountNumber,
                     BigDecimal amount,
                     String chequeNo,
                     LocalDateTime dateTime);

    boolean deleteAccount(String accountNumber) throws AccountNotFoundException;

    BigDecimal getBalance(String accountNumber);

    List<Transaction> getTransactions(String accountNumber);

    void updateWithdrawalLimit(String accountNumber, BigDecimal newLimit);

    boolean transfer(String fromAccount, String toAccount, BigDecimal amount);

}
