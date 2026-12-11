package Banking;

public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("ACC001", "Jane Wanjiku", "Savings", 5000);

        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("ACC002");
        account2.setAccountHolder("John Otieno");
        account2.setAccountType("Current");

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println(account1.getAccountHolder() + " (" + account1.getAccountNumber()
                + ", " + account1.getAccountType() + ") has " + account1.getBalance());

        account1.setAccountHolder("Jane W. Kamau");
        account1.setAccountType("Current");

        account1.deposit(2000);
        account1.withdraw(1500);
        account2.deposit(10000);
        account2.withdraw(4000);


        account1.deposit(-500);
        account1.withdraw(0);
        account2.withdraw(50000);

        try {
            new BankAccount("", "Mary", "Savings", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new BankAccount("ACC003", "Mary", "Savings", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            account1.setAccountHolder("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}