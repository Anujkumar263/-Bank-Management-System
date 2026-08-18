
public class BankApplication {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        Bank bank = new Bank(
                "SBI",
                101,
                "Anuj Kumar",
                123456789012L,
                "Savings",
                25000.50
        );

        bank.displayBankDetails();

        bank.displayUserDetails();

        bank.displayAccountDetails();

        String summary = bank.createAccountSummary();
        System.out.println("\nAccount Summary:");
        System.out.println(summary);

        boolean result = bank.hasMinimumBalance(10000);
        System.out.println("\nHas Minimum Balance : " + result);
    }

}
