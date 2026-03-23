package com.cognizant.util;

import com.cognizant.exception.InvalidInputException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {

    public static String getValidString(Scanner scanner, String prompt, boolean allowEmpty) throws InvalidInputException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        if (!allowEmpty && input.isEmpty()) {
            throw new InvalidInputException("Input cannot be empty");
        }
        return input;
    }

    public static int getValidInt(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input. Please enter a valid integer", e);
        }
    }

    public static double getValidDouble(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input. Please enter a valid decimal number", e);
        }
    }

    public static LocalDate getValidDate(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt + " (yyyy-MM-dd): ");
        try {
            return LocalDate.parse(scanner.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            throw new InvalidInputException("Invalid date format. Please use yyyy-MM-dd", e);
        }
    }

    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static boolean isValidPhoneNumber(String phone) {
        return phone.matches("^[0-9]{10}$");
    }
}
