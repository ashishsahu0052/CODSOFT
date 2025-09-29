package Task_3;

import java.util.Scanner;

public class ATM {
    private BankAccount userAccount;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.userAccount = account;
        this.scanner = new Scanner(System.in);
    }

    // Display the main menu
    private void displayMenu() {
        System.out.println("\n=== ATM INTERFACE ===");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Please choose an option (1-4): ");
    }

    // Check balance method
    private void checkBalance() {
        System.out.println("\n=== ACCOUNT BALANCE ===");
        System.out.printf("Account Holder: %s%n", userAccount.getAccountHolder());
        System.out.printf("Account Number: %s%n", userAccount.getAccountNumber());
        System.out.printf("Current Balance: $%.2f%n", userAccount.getBalance());
    }

    // Deposit method
    private void deposit() {
        System.out.println("\n=== DEPOSIT MONEY ===");
        System.out.print("Enter amount to deposit: $");

        try {
            double amount = scanner.nextDouble();

            if (amount <= 0) {
                System.out.println("Error: Deposit amount must be positive.");
                return;
            }

            if (userAccount.deposit(amount)) {
                System.out.printf("Successfully deposited $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", userAccount.getBalance());
            } else {
                System.out.println("Error: Deposit failed. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("Error: Please enter a valid number.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    // Withdraw method
    private void withdraw() {
        System.out.println("\n=== WITHDRAW MONEY ===");
        System.out.print("Enter amount to withdraw: $");

        try {
            double amount = scanner.nextDouble();

            if (amount <= 0) {
                System.out.println("Error: Withdrawal amount must be positive.");
                return;
            }

            if (!userAccount.canWithdraw(amount)) {
                System.out.println("Error: Insufficient funds or invalid amount.");
                System.out.printf("Current balance: $%.2f%n", userAccount.getBalance());
                return;
            }

            if (userAccount.withdraw(amount)) {
                System.out.printf("Successfully withdrew $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", userAccount.getBalance());
            } else {
                System.out.println("Error: Withdrawal failed. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("Error: Please enter a valid number.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    // Main ATM interface method
    public void start() {
        System.out.println("Welcome to the ATM!");
        System.out.println("====================");

        boolean running = true;

        while (running) {
            displayMenu();

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for using our ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1-4.");
                }
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number (1-4).");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }
}