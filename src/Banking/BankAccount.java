package Banking;

public class BankAccount {
    private static final String UNASSIGNED = "UNASSIGNED";

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        accountNumber = UNASSIGNED;
        accountHolder = "Unknown";
        accountType = "Savings";
        balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (this.accountNumber != null && !this.accountNumber.equals(UNASSIGNED)) {
            throw new IllegalStateException("Account number cannot be changed.");
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if ("Savings".equalsIgnoreCase(accountType)) {
            this.accountType = "Savings";
        } else if ("Current".equalsIgnoreCase(accountType)) {
            this.accountType = "Current";
        } else {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Withdrawal rejected: insufficient funds.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ". New balance: " + balance);
        }
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type:   " + accountType);
        System.out.println("Balance:        " + balance);
        System.out.println();
    }
}

