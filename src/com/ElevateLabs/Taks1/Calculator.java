package com.ElevateLabs.Taks1;

import java.util.Scanner;

public class Calculator {

    
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double division(double a, double b) {
        return a / b;
    }

    // Read a double safely
    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            } else {
                System.out.println(" → Enter a valid number.");
                sc.next(); // discard invalid input
            }
        }
    }

    // Print menu
    public static void printMenu() {
        System.out.println("\n--- Simple Java Calculator ---");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();

            int choice = 0;
            while (true) {
                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    break;
                } else {
                    System.out.print(" → Enter a valid choice (1-5): ");
                    sc.next(); 
                }
            }

            switch (choice) {
                case 1: {
                    double a = readDouble(sc, "Enter the first number: ");
                    double b = readDouble(sc, "Enter the second number: ");
                    System.out.printf("Result: %.2f%n", add(a, b));
                    break;
                }
                case 2: {
                    double a = readDouble(sc, "Enter the first number: ");
                    double b = readDouble(sc, "Enter the second number: ");
                    System.out.printf("Result: %.2f%n", subtract(a, b));
                    break;
                }
                case 3: {
                    double a = readDouble(sc, "Enter the first number: ");
                    double b = readDouble(sc, "Enter the second number: ");
                    System.out.printf("Result: %.2f%n", multiply(a, b));
                    break;
                }
                case 4: {
                    double a = readDouble(sc, "Enter the dividend: ");
                    double b;
                    while (true) {
                        b = readDouble(sc, "Enter the divisor: ");
                        if (b != 0) break;
                        System.out.println(" → Divisor cannot be zero. Try again.");
                    }
                    System.out.printf("Result: %.2f%n", division(a, b));
                    break;
                }
                case 5: {
                    running = false;
                    System.out.println("Calculator closed. Goodbye!");
                    break;
                }
                default:
                    System.out.println(" → Choose a valid option (1-5).");
            }
        }

        sc.close();
    }
}
