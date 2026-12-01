
package atm;

import java.util.Scanner;
import atm.Account;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account[] accounts = {
            new Account("1001", "John", "1234", 5000),
            new Account("1002", "David", "2345", 10000),
            new Account("1003", "Alice", "3456", 7500),
            new Account("1004", "Robert", "4567", 12000),
            new Account("1005", "Smith", "5678", 3000)
        };

        Account loggedInAccount = null;

        System.out.println("====== ATM SYSTEM ======");

        // Login
        while (loggedInAccount == null) {

            System.out.print("\nEnter Account Number: ");
            String accountNumber = sc.nextLine();

            Account selectedAccount = null;

            // Find account
            for (Account account : accounts) {
                if (account.getAccountNumber().equals(accountNumber)) {
                    selectedAccount = account;
                    break;
                }
            }

            if (selectedAccount == null) {
                System.out.println("Account not found!");
                continue;
            }

            // Verify PIN (maximum 3 attempts)
            while (true) {

                System.out.print("Enter PIN: ");
                String pin = sc.nextLine();

                if (selectedAccount.verifyPin(pin)) {
                    loggedInAccount = selectedAccount;
                    break;
                }


                System.out.println("Login failed!");

                if (selectedAccount.isBlocked()) {
                    break;
                }
            }

            if (loggedInAccount == null) {
                System.out.println("Please try again.");
            }
        }

        System.out.println("\nWelcome, " + loggedInAccount.getHolderName());

        // ATM Menu
        int choice;

        do {
            System.out.println("\n====== ATM MENU ======");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: ₹"
                            + loggedInAccount.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ₹");
                    double depositAmount = sc.nextDouble();

                    loggedInAccount.deposit(depositAmount);
                    System.out.println("Deposit processed.");
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ₹");
                    double withdrawAmount = sc.nextDouble();

                    if (loggedInAccount.withdraw(withdrawAmount)) {
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println("Insufficient balance or invalid amount!");
                    }
                    break;

                case 4:
                    loggedInAccount.showStatements();
                    break;

                case 5:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
