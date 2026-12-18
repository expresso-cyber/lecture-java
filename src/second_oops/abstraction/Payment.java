package second_oops.abstraction;

/**
 * Payment — an INTERFACE (the second abstraction tool).
 *
 * An interface is a pure CAPABILITY contract: "anything that is payable can
 * pay(amount)". Unrelated classes can share this contract without sharing a
 * superclass, and a class may implement SEVERAL interfaces at once.
 *
 * Members of an interface:
 *  - methods without a body are implicitly public abstract (see pay()).
 *  - fields are implicitly public static final, i.e. constants (see MAX_AMOUNT).
 *  - since Java 8 an interface may also define default methods (with a body,
 *    inherited by implementers — see receipt()) and static helpers (see info()).
 */
public interface Payment {

    // Constant: implicitly public static final.
    double MAX_AMOUNT = 100000;

    // The contract: implementers MUST provide pay().
    void pay(double amount);

    // default method: OPTIONAL to override, implementers get this body for free.
    default void receipt() {
        System.out.println("[Payment] Receipt generated. Thank you.");
    }

    // static method: belongs to the interface itself, called as Payment.info().
    static void info() {
        System.out.println("[Payment] This interface caps a single payment at " + MAX_AMOUNT);
    }
}

/**
 * Refundable — a tiny SECOND interface used purely to demonstrate that one
 * class can implement MULTIPLE interfaces (Java's answer to multiple
 * inheritance of type).
 */
interface Refundable {

    void refund(double amount);
}
