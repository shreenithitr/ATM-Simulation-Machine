package com.atm.util;

public class ConsoleHelper {

    public static void printHeader(String title) {
        String line = "=".repeat(45);
        System.out.println("\n" + line);
        System.out.printf("   %s%n", title);
        System.out.println(line);
    }

    public static void printSuccess(String message) {
        System.out.println("✔ " + message);
    }

    public static void printError(String message) {
        System.out.println("✘ " + message);
    }

    public static void printInfo(String message) {
        System.out.println("  " + message);
    }

    public static void printMenu() {
        System.out.println("\n  1. Check Balance");
        System.out.println("  2. Deposit");
        System.out.println("  3. Withdraw");
        System.out.println("  4. Mini Statement");
        System.out.println("  5. Logout");
        System.out.print("\nChoose an option: ");
    }
}
