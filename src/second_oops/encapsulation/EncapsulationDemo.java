package second_oops.encapsulation;

/**
 * EncapsulationDemo — proof that the guards work.
 *
 * Try to break the account from here and every attempt is either impossible
 * (private field not accessible) or rejected by validation inside BankAccount.
 */
public class EncapsulationDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Roshan", 5000);

        // Reading state is fine — through the getter only.
        System.out.println("Holder : " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());

        // The following line is IMPOSSIBLE and is left commented on purpose.
        // Un-commenting it gives: "balance has private access in BankAccount".
        // account.balance = 1000000;   // COMPILE ERROR: encapsulation blocks it.

        // All writes go through guarded methods:
        account.deposit(2000);   // valid
        account.deposit(-500);   // rejected by validation
        account.withdraw(1000);  // valid
        account.withdraw(999999);// rejected: insufficient funds

        System.out.println("Final balance: " + account.getBalance());

        // Takeaway: the object's data can only change in ways the class allows,
        // and BankAccount could later change its internal representation
        // (e.g. store cents as long) without breaking any caller.
    }
}
