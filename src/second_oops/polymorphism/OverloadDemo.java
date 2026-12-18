package second_oops.polymorphism;

/**
 * OverloadDemo — COMPILE-TIME polymorphism (method overloading).
 *
 * Overloading = one method name, several parameter lists inside the SAME class.
 * The compiler chooses the version whose parameters match the call — this
 * decision happens at compile time, which is why it is called compile-time
 * polymorphism. Constructors can be overloaded the same way.
 */
public class OverloadDemo {

    // ---------- overloaded instance methods ----------
    // All named printDetails(); only the parameter list differs.
    // Return type alone can NEVER overload a method.

    public void printDetails() {                       // 0 parameters
        System.out.println("Details: (nothing given)");
    }

    public void printDetails(String name) {           // 1 parameter
        System.out.println("Details: name=" + name);
    }

    public void printDetails(String name, int age) {   // 2 parameters
        System.out.println("Details: name=" + name + ", age=" + age);
    }

    public void printDetails(int age, String name) {  // order counts: this is a DIFFERENT overload
        System.out.println("Details: age-first (" + age + ") for " + name);
    }

    // ---------- overloaded CONSTRUCTORS ----------
    // Same trick, applied to construction.

    private String title;

    public OverloadDemo() {              // no-arg constructor
        this.title = "anonymous";
    }

    public OverloadDemo(String title) {  // parameterised constructor
        this.title = title;
    }

    public void announce() {
        System.out.println("Demo instance titled: " + title);
    }

    public static void main(String[] args) {
        OverloadDemo demo = new OverloadDemo("Overloading");

        // The compiler binds EACH call below to a specific overload
        // while compiling — before the program even runs.
        demo.printDetails();
        demo.printDetails("Roshan");
        demo.printDetails("Roshan", 26);
        demo.printDetails(26, "Roshan");   // order changed -> other overload runs

        System.out.println();
        new OverloadDemo().announce();          // uses no-arg constructor
        demo.announce();                        // uses String constructor
    }
}
