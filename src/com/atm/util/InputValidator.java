package com.atm.util;

public class InputValidator {

    public static boolean isValidAmount(String input) {
        try {
            double value = Double.parseDouble(input);
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidAccountNumber(String input) {
        return input != null && input.matches("\\d{6}");
    }

    public static boolean isValidPin(String input) {
        return input != null && input.matches("\\d{4}");
    }
}
