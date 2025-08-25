import java.util.*;

public class ATM {
    
    private static double balance = 0.0;

    
    private static final String ACCOUNT_NUMBER = "1234567890"; 
    private static final String PIN = "1234"; 

    
    private static List<String> miniStatement = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to ATM Machine =====");

        
        System.out.print("Enter your 10-digit Account Number: ");
        String enteredAccNo = sc.next();

        
        if (enteredAccNo.length() != 10) {
            System.out.println("❌ Invalid account number! Must be 10 digits.");
            sc.close();
            return;
        }

        
        int attempts = 0;
        boolean authenticated = false;

        while (attempts < 3) {
            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = sc.next();

            if (!enteredPin.matches("\\d{4}")) {
                System.out.println("❌ PIN must be exactly 4 digits!");
                attempts++;
                continue;
            }

            if (enteredAccNo.equals(ACCOUNT_NUMBER) && enteredPin.equals(PIN)) {
                authenticated = true;
                break;
            } else {
                System.out.println("❌ Incorrect Account Number or PIN!");
                attempts++;
            }
        }

        if (!authenticated) {
            System.out.println("⚠️ Card blocked! Too many wrong attempts.");
            sc.close();
            return;
        }

        // ATM Menu
        int option;
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit(sc);
                    break;
                case 3:
                    withdraw(sc);
                    break;
                case 4:
                    showMiniStatement();
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM!");
                    System.out.println("⚠️ Please collect your ATM card.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 5);

        sc.close();
    }

    // Check balance
    private static void checkBalance() {
        System.out.println("Your current balance is: ₹" + balance);
    }

    // Deposit
    private static void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ₹");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
            miniStatement.add("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Withdraw
    private static void withdraw(Scanner sc) {
        if (balance <= 0) {
            System.out.println("No funds available. Please deposit first.");
            return;
        }

        System.out.print("Enter amount to withdraw: ₹");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
            miniStatement.add("Withdrawn: ₹" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Mini Statement
    private static void showMiniStatement() {
        System.out.println("\n===== Mini Statement =====");
        if (miniStatement.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (int i = 0; i < miniStatement.size(); i++) {
                System.out.println((i + 1) + ". " + miniStatement.get(i));
            }
            System.out.println("-----------------------------");
            System.out.println("Final Balance: ₹" + balance);
        }
    }
}
