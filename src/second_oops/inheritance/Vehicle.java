package second_oops.inheritance;

/**
 * Vehicle — the PARENT (superclass) of this hierarchy.
 *
 * Everything common to all vehicles is written ONCE here:
 * state (brand, year) and behaviour (start(), showInfo()).
 * Subclasses inherit all of it and only add or refine their own bits.
 */
public class Vehicle {

    // protected: usable by this class, same-package classes, AND subclasses
    // in other packages. private fields here would force getters everywhere.
    protected String brand;
    protected int year;

    // static: one shared counter for the WHOLE hierarchy, not per object.
    public static int vehicleCount = 0;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        vehicleCount++;
        // Printed so the constructor-chaining order is visible when running the demo.
        System.out.println("  [Vehicle] constructor -> brand=" + brand + ", year=" + year);
    }

    /** Inherited as-is by every subclass. */
    public void start() {
        System.out.println("[Vehicle] Generic engine started.");
    }

    /** Designed to be OVERRIDDEN: subclasses add their own details. */
    public void showInfo() {
        System.out.println("[Vehicle] " + brand + " (" + year + ")");
    }

    /** final method: inherited, but subclasses may NOT override it. */
    public final void finalRule() {
        System.out.println("[Vehicle] Rule from the parent: every vehicle must be registered.");
    }
}
