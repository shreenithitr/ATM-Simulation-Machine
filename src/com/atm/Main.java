package com.atm;

import com.atm.model.Account;
import com.atm.service.ATMService;
import com.atm.service.AuthService;
import com.atm.util.ConsoleHelper;
import com.atm.util.InputValidator;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AuthService authService = new AuthService();
    private static final ATMService atmService = new ATMService(authService);

    public static void main(String[] args) {
        ConsoleHelper.printHeader("Welcome to Java ATM Simulation");

        while (true) {
            System.out.print("\nEnter Account Number (or 'exit'): ");
            String accountNumber = scanner.nextLine().trim();
            if (accountNumber.equalsIgnoreCase("exit")) break;

            if (!InputValidator.isValidAccountNumber(accountNumber)) {
                ConsoleHelper.printError("Account number must be 6 digits.");
                continue;
            }

            Account account = attemptLogin(accountNumber);
            if (account == null) {
                ConsoleHelper.printError("Too many failed attempts. Card blocked.");
                continue;
            }

            ConsoleHelper.printSuccess("Welcome, " + account.getHolderName() + "!");
            runSession();
        }

        System.out.println("\nThank you for using the ATM. Goodbye!");
        scanner.close();
    }

    private static Account attemptLogin(String accountNumber) {
        int maxAttempts = authService.getMaxAttempts();
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            if (!InputValidator.isValidPin(pin)) {
                ConsoleHelper.printError("PIN must be 4 digits. Attempt " + attempt + "/" + maxAttempts);
                continue;
            }

            Account account = authService.login(accountNumber, pin);
            if (account != null) return account;

            ConsoleHelper.printError("Invalid PIN. Attempt " + attempt + "/" + maxAttempts);
        }
        return null;
    }

    private static void runSession() {
        while (true) {
            ConsoleHelper.printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    ConsoleHelper.printInfo(String.format("Balance: $%.2f", atmService.checkBalance()));
                    break;
                case "2":
                    handleDeposit();
                    break;
                case "3":
                    handleWithdraw();
                    break;
                case "4":
                    handleMiniStatement();
                    break;
                case "5":
                    authService.logout();
                    ConsoleHelper.printSuccess("Logged out successfully.");
                    return;
                default:
                    ConsoleHelper.printError("Invalid option. Choose 1-5.");
            }
        }
    }

    private static void handleDeposit() {
        System.out.print("Enter deposit amount: $");
        String input = scanner.nextLine().trim();
        if (!InputValidator.isValidAmount(input)) {
            ConsoleHelper.printError("Invalid amount.");
            return;
        }
        double amount = Double.parseDouble(input);
        atmService.deposit(amount);
        ConsoleHelper.printSuccess(String.format("Deposited $%.2f. New Balance: $%.2f", amount, atmService.checkBalance()));
    }

    private static void handleWithdraw() {
        System.out.print("Enter withdrawal amount: $");
        String input = scanner.nextLine().trim();
        if (!InputValidator.isValidAmount(input)) {
            ConsoleHelper.printError("Invalid amount.");
            return;
        }
        double amount = Double.parseDouble(input);
        if (atmService.withdraw(amount)) {
            ConsoleHelper.printSuccess(String.format("Dispensed $%.2f. New Balance: $%.2f", amount, atmService.checkBalance()));
        } else {
            ConsoleHelper.printError("Insufficient funds or invalid amount.");
        }
    }

    private static void handleMiniStatement() {
        ConsoleHelper.printHeader("Mini Statement (Last 5 Transactions)");
        var transactions = atmService.getMiniStatement();
        if (transactions.isEmpty()) {
            ConsoleHelper.printInfo("No transactions found.");
        } else {
            transactions.forEach(t -> ConsoleHelper.printInfo(t.toString()));
        }
    }
}
