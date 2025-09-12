package org.example;

import java.util.Scanner;

public class ATMProject {
    public static void main(String[] args) {
        int balance = 1000,input,amount;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello, Welcome to ATM");
        System.out.println("Your balance is " + balance);

        while (balance > 0) {
            System.out.println();
            System.out.println("1. Deposit money");
            System.out.println("2. Withdraw money");
            System.out.println("3. Balance check");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");
            input = scanner.nextInt();

            if (input == 1) {
                System.out.print("Enter amount to deposit: ");
                amount = scanner.nextInt();
                balance += amount;
            } else if (input ==2) {
                System.out.print("Enter amount to withdraw: ");
                amount = scanner.nextInt();
                if (amount > balance) {
                    System.out.println("Insufficient balance");
                }else {
                    balance -= amount;
                }
            } else if (input == 3) {
                System.out.println("Your balance is " + balance + "USD");
            } else if (input == 4) {
                System.out.println("Exiting...");
                break;
            }else
                System.out.println("Invalid choice");

        }
        System.out.println( "Thank you for using our ATM");
        System.out.println( "Goodbye");
    }
}
