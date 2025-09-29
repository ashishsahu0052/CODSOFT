package Task_3;

public class Main {
    public static void main(String[] args) {
        // Create a bank account for the user
        BankAccount userAccount = new BankAccount("123456789", "John Doe", 1000.00);

        // Create ATM instance and connect it with the user's account
        ATM atm = new ATM(userAccount);

        // Start the ATM interface
        atm.start();
    }
}