import java.util.Scanner;

public class ATMsimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Account Setup ---
        int pin = 1234;  // fixed PIN
        double balance = 10000.00;  // initial balance
        int enteredPin;

        System.out.println("========== WELCOME TO JAVA ATM ==========");
        System.out.print("Enter your PIN: ");
        enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("❌ Incorrect PIN. Access Denied.");
            return;
        }

        int choice;
        do {
            System.out.println("\n========= ATM MENU =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("💰 Your current balance: " + balance + " BDT");
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("✅ Successfully deposited " + deposit + " BDT");
                    } else {
                        System.out.println("⚠️ Invalid amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("✅ Successfully withdrew " + withdraw + " BDT");
                    } else if (withdraw > balance) {
                        System.out.println("❌ Insufficient balance!");
                    } else {
                        System.out.println("⚠️ Invalid amount.");
                    }
                    break;

                case 4:
                    System.out.println("👋 Thank you for using Java ATM. Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

