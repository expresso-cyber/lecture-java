package second_oops.polymorphism;

/**
 * OverrideDemo — RUNTIME polymorphism (method overriding + upcasting).
 *
 * Chain: Notification (parent) -> EmailNotification, SmsNotification (children).
 * A parent-typed variable holds a child object; the JVM picks the overridden
 * method belonging to the ACTUAL object, not the variable type. That lookup
 * is called dynamic method dispatch.
 *
 * All three classes live in this one file so the example stays readable:
 * only OverrideDemo is public, matching the file name.
 */
class Notification {

    protected String message;

    public Notification(String message) {
        this.message = message;
    }

    /** The contract every channel must fulfil in its own way. */
    public void send() {
        System.out.println("[Notification] Generic send for: " + message);
    }
}

class EmailNotification extends Notification {

    private String emailAddress;

    public EmailNotification(String message, String emailAddress) {
        super(message);                       // constructor chaining to parent
        this.emailAddress = emailAddress;
    }

    /** OVERRIDE: same signature as Notification.send(). */
    @Override
    public void send() {
        System.out.println("[Email] To " + emailAddress + ": " + message);
    }
}

class SmsNotification extends Notification {

    private String phoneNumber;

    public SmsNotification(String message, String phoneNumber) {
        super(message);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send() {
        System.out.println("[SMS]  To " + phoneNumber + ": " + message);
    }
}

public class OverrideDemo {

    public static void main(String[] args) {

        // UPCASTING: parent references pointing at child objects. Legal always.
        Notification[] outbox = {
                new EmailNotification("Your order shipped", "roshan@example.com"),
                new SmsNotification("OTP: 4451", "+91-90000-00000"),
                new Notification("plain fallback message")   // parent object itself
        };

        // ONE loop, ONE method name. Each iteration runs the override of the
        // actual object stored at that index:
        //   index 0 -> EmailNotification.send()
        //   index 1 -> SmsNotification.send()
        //   index 2 -> Notification.send()
        for (Notification n : outbox) {
            n.send();   // decision made at RUNTIME by the JVM
        }

        // If a new PushNotification subclass is added tomorrow, this loop still
        // works unchanged — that is the practical payoff of runtime polymorphism.
    }
}
