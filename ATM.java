import java.util.Scanner;
public class ATM {
    private BankAccount account;
    private Scanner sc = new Scanner(System.in);

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {
        System.out.println("=== ATM BANKING SYSTEM ===");

        if (!login()) {
            System.out.println("Too many wrong attempts. Card blocked.");
            return;
        }

        int choice;
        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    System.out.println("Deposited. New balance: " + account.getBalance());
                    break;
                case 3:
                    System.out.print("Amount to withdraw: ");
                    if (account.withdraw(sc.nextDouble())) {
                        System.out.println("Done. New balance: " + account.getBalance());
                    } else {
                        System.out.println("Invalid amount or insufficient balance.");
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private boolean login() {
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter PIN: ");
            if (account.checkPin(sc.nextInt())) {
                return true;
            }
            System.out.println("Wrong PIN. Attempts left: " + (3 - i));
        }
        return false;
    }
}