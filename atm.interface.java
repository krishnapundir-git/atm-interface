import java.util.Scanner;

// Represents the user's bank account (stores the balance)
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void credit(double amount) {
        balance += amount;
    }

    public void debit(double amount) {
        balance -= amount;
    }
}

// Represents the ATM machine, connected to a BankAccount
class ATM {
    private BankAccount account;
    private Scanner sc;

    public ATM(BankAccount account, Scanner sc) {
        this.account = account;
        this.sc = sc;
    }

    // Withdraw money with validation
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Failed: Amount must be greater than 0.");
        } else if (amount > account.getBalance()) {
            System.out.println("Failed: Insufficient balance.");
        } else {
            account.debit(amount);
            System.out.printf("Success: Rs. %.2f withdrawn. Please collect your cash.%n", amount);
        }
    }

    // Deposit money with validation
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Failed: Amount must be greater than 0.");
        } else {
            account.credit(amount);
            System.out.printf("Success: Rs. %.2f deposited.%n", amount);
        }
    }

    // Show current balance
    public void checkBalance() {
        System.out.printf("Your current balance: Rs. %.2f%n", account.getBalance());
    }

    // Keep asking until the user enters a valid number
    private double readAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // User interface (menu)
    public void start() {
        System.out.println("=== WELCOME TO THE ATM ===");
        boolean running = true;

        while (running) {
            System.out.println("\n1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    withdraw(readAmount("Enter amount to withdraw: Rs. "));
                    break;
                case "2":
                    deposit(readAmount("Enter amount to deposit: Rs. "));
                    break;
                case "3":
                    checkBalance();
                    break;
                case "4":
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 4.");
            }
        }
    }
}

// Main class (file name must match this class)
public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(5000.00); // starting balance
        ATM atm = new ATM(account, sc);
        atm.start();
        sc.close();
    }
}
