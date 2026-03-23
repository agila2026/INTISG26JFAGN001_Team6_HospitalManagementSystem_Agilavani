package com.cognizant.util;

public class ConsoleUI {

    public static void displayHeader(String title) {
        System.out.println("\n========================================");
        System.out.println("  " + title);
        System.out.println("========================================\n");
    }

    public static void displayMenu(String[] options) {
        System.out.println("\n--- Main Menu ---");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.print("Enter your choice: ");
    }

    public static void displayMessage(String message) {
        System.out.println(message);
    }

    public static void displaySuccess(String message) {
        System.out.println("\n✓ SUCCESS: " + message);
    }

    public static void displayError(String message) {
        System.out.println("\n✗ ERROR: " + message);
    }

    public static void displaySeparator() {
        System.out.println("\n----------------------------------------");
    }
}
