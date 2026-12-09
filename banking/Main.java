package banking;

public class Main {

    public static void main(String[] args) {

        // 1. Creating objects using constructors
        BankAccount account1 = new BankAccount("ACC001", "Rowan", "Savings", 5000);
        BankAccount account2 = new BankAccount("ACC002", "Amina Otieno", "Current", 12000);
        BankAccount account3 = new BankAccount(); // default constructor

        // 2. Accessing information using getters
        System.out.println("=== Getters ===");
        System.out.println("Account 1 holder: " + account1.getAccountHolder());
        System.out.println("Account 1 balance: " + account1.getBalance());
        System.out.println("Account 2 type: " + account2.getAccountType());

        // 3. Modifying attributes using setters
        System.out.println("\n=== Setters ===");
        account3.setAccountHolder("John Kamau");
        account3.setAccountType("Current");
        account2.setAccountHolder("Amina Otieno-Mwangi");

        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();

        // 4. Depositing money
        System.out.println("\n=== Deposits ===");
        account1.deposit(2500);
        account2.deposit(1000);

        // 5. Withdrawing money
        System.out.println("\n=== Withdrawals ===");
        account1.withdraw(1500);
        account2.withdraw(4000);

        // 6. Handling invalid transactions (using the boolean returned)
        System.out.println("\n=== Invalid transactions ===");

        if (!account1.deposit(-500)) {
            System.out.println("Transaction failed: invalid deposit.");
        }

        if (!account1.withdraw(0)) {
            System.out.println("Transaction failed: invalid withdrawal amount.");
        }

        if (!account1.withdraw(1000000)) {
            System.out.println("Transaction failed: insufficient funds.");
        }

        if (!account2.setAccountHolder("  ")) {
            System.out.println("Update failed: account holder cannot be empty.");
        }

        // Invalid constructor values: errors are printed and defaults are used
        System.out.println("\n=== Invalid account creation ===");
        BankAccount badAccount = new BankAccount("", "No Number", "Savings", -50);
        badAccount.displayAccountDetails();

        // Final state
        System.out.println("\n=== Final account details ===");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}