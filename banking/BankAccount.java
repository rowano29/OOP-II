package banking;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;   // "Savings" or "Current"
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "UNKNOWN";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // Parameterised constructor (a constructor cannot return a boolean,
    // so invalid values are reported and safe defaults are used instead)
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        // Start with safe defaults
        this.accountNumber = "UNASSIGNED";
        this.accountHolder = "UNKNOWN";
        this.accountType = "Savings";
        this.balance = 0.0;

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
        } else {
            this.accountNumber = accountNumber.trim();
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder cannot be empty.");
        } else {
            this.accountHolder = accountHolder.trim();
        }

        if (!setAccountType(accountType)) {
            // error message already printed by setAccountType
        }

        if (initialBalance < 0) {
            System.out.println("Error: Initial balance cannot be negative.");
        } else {
            this.balance = initialBalance;
        }
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    // Setters (no setBalance, balance changes only via deposit/withdraw;
    // no setAccountNumber, since the account number is fixed once assigned)
    public boolean setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder cannot be empty.");
            return false;
        }
        this.accountHolder = accountHolder.trim();
        return true;
    }

    public boolean setAccountType(String accountType) {
        if (accountType != null) {
            if (accountType.trim().equalsIgnoreCase("Savings")) {
                this.accountType = "Savings";
                return true;
            }
            if (accountType.trim().equalsIgnoreCase("Current")) {
                this.accountType = "Current";
                return true;
            }
        }
        System.out.println("Error: Account type must be Savings or Current.");
        return false;
    }

    // Deposit: returns true if successful, false if invalid
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit must be positive.");
            return false;
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New balance: " + balance);
        return true;
    }

    // Withdraw: returns true if successful, false if invalid
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: " + balance);
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | New balance: " + balance);
        return true;
    }

    // Display details
    public void displayAccountDetails() {
        System.out.println("---------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println("---------------------------");
    }
}