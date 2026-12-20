package com.expensetracker.service;

import java.util.Scanner;

// User-defined Exception
class InvalidExpenseException extends Exception {
    public InvalidExpenseException(String message) {
        super(message);
    }
}

public class ExceptionHandlingLab {

    // throws demonstration
    public static void validateAmount(double amount)
            throws InvalidExpenseException {

        if (amount <= 0) {
            // throw demonstration
            throw new InvalidExpenseException(
                "Expense amount must be greater than zero."
            );
        }

        System.out.println("Valid expense amount: " + amount);
    }

    public static void main(String[] args) {

        System.out.println("===== EXCEPTION HANDLING LAB =====");

        // try-catch demonstration
        try {
            int number = 10 / 0;
            System.out.println(number);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e.getMessage());
        }

        // Multiple catch demonstration
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Exception: " + e.getMessage());
        }

        // User-defined Exception
        try {
            validateAmount(-100);
        } catch (InvalidExpenseException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        // Finally demonstration
        try {
            System.out.println("Executing try block.");
        } catch (Exception e) {
            System.out.println("Exception occurred.");
        } finally {
            System.out.println("Finally block always executes.");
        }

        System.out.println("===== EXCEPTION LAB COMPLETED =====");
    }
}