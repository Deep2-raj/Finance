package com.example.bank.controller;

import com.example.bank.DTO.TransferRequest;
import com.example.bank.model.BankAccount;
import com.example.bank.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.AccountNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/bank")
public class BankController {

    @Autowired
    private BankService bankService;

    // -------------------- Account Creation --------------------

    @PostMapping("/create/savings")
    public BankAccount createSavings(@RequestParam String accountNumber,
                                     @RequestParam String ownerName,
                                     @RequestParam BigDecimal initialDeposit,
                                     @RequestParam BigDecimal withdrawalLimit) {
        return bankService.createSavingsAccount(accountNumber, ownerName, initialDeposit, withdrawalLimit);
    }

    @PostMapping("/create/current")
    public BankAccount createCurrent(@RequestParam String accountNumber,
                                     @RequestParam String ownerName,
                                     @RequestParam BigDecimal initialDeposit,
                                     @RequestParam BigDecimal overdraftLimit) {
        return bankService.createCurrentAccount(accountNumber, ownerName, initialDeposit, overdraftLimit);
    }

    // -------------------- Deposit --------------------

    // Uses current system timestamp


    // -------------------- Withdraw --------------------

    // -------------------- Balance & Transactions --------------------

    @GetMapping("/balance/{accountNumber}")
    public BigDecimal getBalance(@PathVariable String accountNumber) {
        return bankService.getBalance(accountNumber);
    }

    @GetMapping("/transactions/{accountNumber}")
    public Object getTransactions(@PathVariable String accountNumber) {
        return bankService.getTransactions(accountNumber);
    }

    @DeleteMapping("/accounts/{accountNumber}")
    public ResponseEntity<String> deleteAccount(@PathVariable String accountNumber) throws AccountNotFoundException {
        boolean deleted = bankService.deleteAccount(accountNumber);

        if (deleted) {
            return ResponseEntity.ok("Account deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Account not found");
        }
    }

    @PutMapping("/accounts/{accountNumber}/updateLimit")
    public ResponseEntity<String> updateWithdrawalLimit(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal newLimit) {

        bankService.updateWithdrawalLimit(accountNumber, newLimit);

        return ResponseEntity.ok("Withdrawal limit updated successfully");
    }
    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam(required = false) String chequeNo,
            @RequestParam(required = false) String dateTime) {

        LocalDateTime txTime = (dateTime == null)
                ? LocalDateTime.now()
                : LocalDateTime.parse(dateTime);

        return ResponseEntity.ok(
                bankService.deposit(accountNumber, amount, chequeNo, txTime)
        );
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam(required = false) String chequeNo,
            @RequestParam(required = false) String dateTime) {

        LocalDateTime txTime = (dateTime == null)
                ? LocalDateTime.now()
                : LocalDateTime.parse(dateTime);

        return ResponseEntity.ok(
                bankService.withdraw(accountNumber, amount, chequeNo, txTime)
        );
    }


    @PostMapping("/transfer")
    public ResponseEntity<String> transferAmount(@RequestBody TransferRequest request) {
        boolean success = bankService.transfer(
                request.getFromAccount(),
                request.getToAccount(),
                request.getAmount()
        );

        if (success) {
            return ResponseEntity.ok("Amount transferred successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Transfer failed");
        }
    }
}





