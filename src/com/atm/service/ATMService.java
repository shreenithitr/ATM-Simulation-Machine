package com.atm.service;

import com.atm.model.Account;
import com.atm.model.Transaction;
import java.util.List;

public class ATMService {
    private final AuthService authService;

    public ATMService(AuthService authService) {
        this.authService = authService;
    }

    public double checkBalance() {
        Account account = authService.getLoggedInAccount();
        account.logBalanceCheck();
        return account.getBalance();
    }

    public boolean withdraw(double amount) {
        return authService.getLoggedInAccount().withdraw(amount);
    }

    public void deposit(double amount) {
        authService.getLoggedInAccount().deposit(amount);
    }

    public List<Transaction> getMiniStatement() {
        List<Transaction> all = authService.getLoggedInAccount().getTransactions();
        return all.subList(Math.max(0, all.size() - 5), all.size());
    }
}
