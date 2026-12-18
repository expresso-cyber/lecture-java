package second_oops.accessmodifiers.animal;

/**
 * Animal — the class under test.
 *
 * It declares ONE member per access level so the boundary of each level can be
 * observed from outside:
 *
 *   publicName    (public)    -> visible everywhere
 *   protectedName (protected) -> same package + subclasses in other packages
 *   defaultName   (default)   -> same package only (no keyword = package-private)
 *   privateName   (private)   -> this class only
 *
 * This package (`animal`) is where Animal lives; the other sub-packages
 * (`pet`, `zoo`) look at Animal from outside and reveal what they can and
 * cannot reach.
 */
public class Animal {

    // ---------- FIELDS, one per modifier level ----------
    public String publicName = "I am public";
    protected String protectedName = "I am protected";
    String defaultName = "I am default (package-private)";   // no modifier = default
    private String privateName = "I am private";

    // ---------- METHODS, one per modifier level ----------
    public void publicMethod() {
        System.out.println("[Animal] public method called.");
    }

    protected void protectedMethod() {
        System.out.println("[Animal] protected method called.");
    }

    void defaultMethod() {
        System.out.println("[Animal] default (package-private) method called.");
    }

    private void privateMethod() {
        System.out.println("[Animal] private method called.");
    }

    // ---------- The private members still WORK inside their own class ----------
    public void everythingInsideMyOwnClass() {
        // Inside Animal ALL four levels are accessible, including private ones.
        System.out.println("[Animal] Inside my own class I can see everything:");
        System.out.println("         " + publicName);
        System.out.println("         " + protectedName);
        System.out.println("         " + defaultName);
        System.out.println("         " + privateName);
        privateMethod();        // private is callable here, nowhere else
        defaultMethod();
        protectedMethod();
        publicMethod();
    }

    // ---------- Encapsulation bridge for the private field ----------
    // Outside code cannot touch privateName directly, but a public getter may
    // expose it in a controlled way. This is encapsulation + access control
    // working together.
    public String getPrivateName() {
        return privateName;
    }

    public void usePrivateMethod() {
        privateMethod();        // reachable from outside only through this public wrapper
    }
}
