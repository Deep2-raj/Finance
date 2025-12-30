package com.example.bank.model;

import com.example.bank.repository.TransactionRepository;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("SAVINGS")
public class SavingsAccount extends BankAccount {

    private BigDecimal withdrawalLimit;
//    @Autowired
//    private TransactionRepository transactionRepo;
//    @Autowired
//    private TransactionRepository transactionRepo;

    public SavingsAccount() {}

    public SavingsAccount(String accountNumber, String ownerName, BigDecimal balance, BigDecimal withdrawalLimit) {
        super(accountNumber, ownerName, balance);
        this.withdrawalLimit = withdrawalLimit;
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        boolean result = false;
        // Check withdrawal limit AND sufficient balance
        if (amount.compareTo(withdrawalLimit) <= 0 && getBalance().compareTo(amount) >= 0) {
            setBalance(getBalance().subtract(amount));

            Transaction tx = new Transaction(this, "WITHDRAW", amount);
            tx.setBankAccount(this);   // ensure two-way relationship is maintained
            getTransactions().add(tx);

            result = true;
        }
        return result;
    }
//@Override
//public boolean withdraw(BigDecimal amount) {
//    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
//        throw new IllegalArgumentException("Amount must be positive");
//
//    if (getBalance() == null) setBalance(BigDecimal.ZERO);
//    if (withdrawalLimit == null) setWithdrawalLimit(BigDecimal.ZERO);
//
//    if (amount.compareTo(withdrawalLimit) <= 0 && getBalance().compareTo(amount) >= 0) {
//        setBalance(getBalance().subtract(amount));
//        Transaction tx = new Transaction(this, "WITHDRAW", amount);
//        tx.setBankAccount(this);
//        getTransactions().add(tx);
//        return true;
//    }
//    return false;
//}

//@Override
//public boolean withdraw(BigDecimal amount) {
//    // 1️⃣ Check amount null
//    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
//        throw new IllegalArgumentException("Withdrawal amount must be positive and not null");
//    }
//
//    // 2️⃣ Ensure balance and withdrawalLimit are not null
//    if (getBalance() == null) setBalance(BigDecimal.ZERO);
//    if (withdrawalLimit == null) setWithdrawalLimit(BigDecimal.ZERO);
//
//    // 3️⃣ Check withdrawal limit AND sufficient balance
//    if (amount.compareTo(withdrawalLimit) <= 0 && getBalance().compareTo(amount) >= 0) {
//        setBalance(getBalance().subtract(amount));
//
//        // 4️⃣ Add transaction
//        Transaction tx = new Transaction(this, "WITHDRAW", amount);
//        tx.setBankAccount(this);   // ensure two-way relationship
//        getTransactions().add(tx);
//
//        return true;
//    }
//
//    return false; // exceeds limit or insufficient balance
//}


    // ---------- Getters & Setters ----------
    public BigDecimal getWithdrawalLimit() {
        return withdrawalLimit;
    }

    public void setWithdrawalLimit(BigDecimal withdrawalLimit) {
        this.withdrawalLimit = withdrawalLimit;
    }

}
