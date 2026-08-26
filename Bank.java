
public class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName,
            int userId,
            String userName,
            long accountNumber,
            String accountType,
            double balance) {

        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name : " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User Id : " + userId);
        System.out.println("User Name : " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Type : " + accountType);
        System.out.println("Current Balance : " + balance);
    }

    String createAccountSummary() {
        return "Bank Name : " + bankName
                + "\nUser name : " + userName
                + "\nAccount number : " + accountNumber
                + "\nAccount type : " + accountType
                + "\nBalance : " + balance;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        boolean res = false;

        if (balance >= minimumBalance) {
            res = true;
        }

        return res;

    }

    boolean deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            return true;
        }
        return false;
    }

    boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }
        return false;
    }

    double checkBalance() {
        return balance;
    }

}
