import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nBank Account Management System");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. List All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    String accNum = scanner.nextLine();
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter initial balance: ");
                    double balance = scanner.nextDouble();
                    bank.createAccount(accNum, name, balance);
                    break;
                case 2:
                    System.out.print("Enter account number: ");
                    String depAcc = scanner.nextLine();
                    System.out.print("Enter deposit amount: ");
                    double depAmount = scanner.nextDouble();
                    bank.deposit(depAcc, depAmount);
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    String withAcc = scanner.nextLine();
                    System.out.print("Enter withdrawal amount: ");
                    double withAmount = scanner.nextDouble();
                    bank.withdraw(withAcc, withAmount);
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    String balAcc = scanner.nextLine();
                    bank.checkBalance(balAcc);
                    break;
                case 5:
                    bank.listAllAccounts();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
