package com.example.bank.service;

import com.example.bank.model.*;
import com.example.bank.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bank.repository.TransactionRepository;

import jakarta.transaction.Transactional;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BankServiceImpl implements BankService {

    @Autowired
    private BankAccountRepository accountRepo;
    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private TransactionRepository transactionRepo;
    private final SavingsAccountRepository savingsAccountRepository;

    @Autowired
    private TransactionRepository transactionRepository;


//    @Autowired
//    private TransactionRepository transactionRepo;

    @Autowired
    public BankServiceImpl(SavingsAccountRepository savingsAccountRepository) {
        this.savingsAccountRepository = savingsAccountRepository;
    }

    @Override
    public BankAccount createSavingsAccount(String accountNumber, String ownerName, BigDecimal initialDeposit, BigDecimal withdrawalLimit) {
        SavingsAccount account = new SavingsAccount(accountNumber, ownerName, initialDeposit, withdrawalLimit);
        return accountRepo.save(account);
    }

    @Override
    public BankAccount createCurrentAccount(String accountNumber, String ownerName, BigDecimal initialDeposit, BigDecimal overdraftLimit) {
        CurrentAccount account = new CurrentAccount(accountNumber, ownerName, initialDeposit, overdraftLimit);
        return accountRepo.save(account);
    }

    @Override
    @Transactional
    public boolean deposit(String accountNumber, BigDecimal amount) {
        return deposit(accountNumber, amount, LocalDateTime.now()); // default = now
    }

    @Transactional
    public boolean deposit(String accountNumber, BigDecimal amount, LocalDateTime dateTime) {
        BankAccount account = accountRepo.findById(accountNumber).orElse(null);
        if (account != null) {
            account.deposit(amount);
            accountRepo.save(account);

            // Save transaction with timestamp
            Transaction tx = new Transaction(account, "DEPOSIT", amount, dateTime);
            transactionRepo.save(tx);

            return true;
        }
        return false;
    }


    @Override
    @Transactional
    public boolean withdraw(String accountNumber, BigDecimal amount) {
        return withdraw(accountNumber, amount, LocalDateTime.now()); // default = now
    }

    @Transactional
    public boolean withdraw(String accountNumber, BigDecimal amount, LocalDateTime dateTime) {
        BankAccount account = accountRepo.findById(accountNumber).orElse(null);
        if (account != null && account.withdraw(amount)) {
            accountRepo.save(account);

            // Save transaction with timestamp
            Transaction tx = new Transaction(account,"WITHDRAW", amount, dateTime);
            tx.setAccount(account);
            transactionRepo.save(tx);

            return true;
        }
        return false;
    }

    @Override
    public BigDecimal getBalance(String accountNumber) {
        return accountRepo.findByAccountNumber(accountNumber).getBalance();
    }

    @Override
    public List<Transaction> getTransactions(String accountNumber) {
        return transactionRepo.findByBankAccount_AccountNumber(accountNumber);
    }


    @Override
    @Transactional
    public boolean deleteAccount(String accountNumber) throws AccountNotFoundException {
        BankAccount account = accountRepo.findById(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));

        // Because transactions are cascade ALL with orphanRemoval, they will be deleted automatically
        accountRepo.delete(account);
        return true;
    }


    @Override
    public void updateWithdrawalLimit(String accountNumber, BigDecimal newLimit) {
        SavingsAccount account = savingsAccountRepository.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setWithdrawalLimit(newLimit);
        savingsAccountRepository.save(account);
    }

    @Override
    @Transactional
    public  boolean transfer(String fromAccount, String toAccount, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        // Fetch both accounts
        BankAccount sender = bankAccountRepository.findById(fromAccount).orElse(null);
        BankAccount receiver = bankAccountRepository.findById(toAccount).orElse(null);

        if (sender == null || receiver == null) {
            return false;
        }

        // Check sender balance
        if (sender.getBalance().compareTo(amount) < 0) {
            return false;
        }

        // Perform transfer
        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        bankAccountRepository.save(sender);
        bankAccountRepository.save(receiver);

        // Save transactions (optional but recommended)
        Transaction debit = new Transaction(sender, "TRANSFER_OUT",
                amount.negate(), LocalDateTime.now());
        Transaction credit = new Transaction(receiver, "TRANSFER_IN",
                amount, LocalDateTime.now());

        transactionRepository.save(debit);
        transactionRepository.save(credit);

        return true;
    }
    @Override
    @Transactional
    public boolean deposit(String accountNumber,
                           BigDecimal amount,
                           String chequeNo,
                           LocalDateTime dateTime) {

        BankAccount account = accountRepo.findById(accountNumber).orElse(null);
        if (account == null) return false;

        account.setBalance(account.getBalance().add(amount));

        Transaction tx = new Transaction(
                account,
                "DEPOSIT",
                amount,
                chequeNo,
                dateTime
        );

        transactionRepository.save(tx);
        accountRepo.save(account);
        return true;
    }

    @Override
    @Transactional
    public boolean withdraw(String accountNumber,
                            BigDecimal amount,
                            String chequeNo,
                            LocalDateTime dateTime) {

        BankAccount account = accountRepo.findById(accountNumber).orElse(null);
        if (account == null || !account.withdraw(amount)) return false;

        Transaction tx = new Transaction(
                account,
                "WITHDRAW",
                amount,
                chequeNo,
                dateTime
        );

        transactionRepository.save(tx);
        accountRepo.save(account);
        return true;
    }


}
