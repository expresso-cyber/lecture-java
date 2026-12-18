package second_oops.encapsulation;

/**
 * BankAccount — the ENCAPSULATED class.
 *
 * The balance field is PRIVATE: no code outside this class can read or write
 * it directly. Every change must travel through the public methods below,
 * which validate the request first. That is the whole idea of encapsulation:
 * private data + public guarded behaviour.
 */
public class BankAccount {

    // private: visible ONLY inside BankAccount. Nothing else can touch it.
    private double balance;

    // private + final: cannot even be reassigned inside this class after construction.
    private final String accountHolder;

    // Constructor is the ONE legitimate way to set the starting balance.
    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        if (openingBalance < 0) {
            // Validation at the door: refuse impossible opening balances.
            System.out.println("[BankAccount] Negative opening balance not allowed. Starting at 0.");
            this.balance = 0;
        } else {
            this.balance = openingBalance;
        }
    }

    // GETTER: read-only access to private state.
    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    // DELIBERATELY NO setBalance(): balance must never be writable from outside.
    // This pattern makes the field effectively read-only to the outside world.

    /** Guarded write: deposit must be positive, or it is rejected. */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("[BankAccount] Deposit rejected: amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("[BankAccount] Deposited " + amount + ". New balance: " + balance);
    }

    /** Guarded write: withdrawals are limited by the available balance. */
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[BankAccount] Withdrawal rejected: amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("[BankAccount] Withdrawal rejected: insufficient funds (" + balance + " available).");
            return;
        }
        balance -= amount;
        System.out.println("[BankAccount] Withdrew " + amount + ". New balance: " + balance);
    }
}
