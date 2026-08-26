
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String bankName = sc.nextLine();

        System.out.print("Enter User Id: ");
        int userId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name: ");
        String userName = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Account Type: ");
        String accountType = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        Bank bank = new Bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                balance
        );

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Display Bank Details");
            System.out.println("2. Display User Details");
            System.out.println("3. Display Account Details");
            System.out.println("4. Create Account Summary");
            System.out.println("5. Check Minimum Balance");
            System.out.println("6. Deposit");
            System.out.println("7. Withdraw");
            System.out.println("8. Check Balance");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bank.displayBankDetails();
                    break;

                case 2:
                    bank.displayUserDetails();
                    break;

                case 3:
                    bank.displayAccountDetails();
                    break;

                case 4:
                    System.out.println(bank.createAccountSummary());
                    break;

                case 5:
                    System.out.print("Enter minimum balance: ");
                    double minimumBalance = sc.nextDouble();

                    System.out.println(
                            bank.hasMinimumBalance(minimumBalance)
                    );
                    break;

                case 6:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();

                    System.out.println(
                            bank.deposit(depositAmount)
                    );
                    break;

                case 7:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();

                    System.out.println(
                            bank.withdraw(withdrawAmount)
                    );
                    break;

                case 8:
                    System.out.println(
                            bank.checkBalance()
                    );
                    break;

                case 0:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}
