package second_oops.inheritance;

/**
 * Car — CHILD of Vehicle (SINGLE inheritance: Car IS-A Vehicle).
 *
 * Demonstrates:
 *  - constructor chaining with super(...)
 *  - inherited members used as if declared locally (brand, year, start())
 *  - METHOD OVERRIDING with super.showInfo() to EXTEND parent behaviour
 *  - new child-specific members (doors, fuelType, refuel())
 *  - METHOD OVERLOADING (two refuel() versions, resolved at compile time)
 */
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        // super(...) must be the FIRST statement: the Vehicle part of the object
        // is built before the Car part adds its own fields.
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
        System.out.println("  [Car] constructor -> doors=" + doors + ", fuel=" + fuelType);
    }

    /** Child-specific capability that Vehicle knows nothing about. */
    public void refuel() {
        System.out.println("[Car] Refuelling with " + fuelType + ".");
    }

    /** OVERLOAD: same name, different parameters — chosen at COMPILE time. */
    public void refuel(double litres) {
        System.out.println("[Car] Refuelling " + litres + " litres of " + fuelType + ".");
    }

    /** OVERRIDE: same signature as Vehicle.showInfo(); chosen at RUNTIME. */
    @Override
    public void showInfo() {
        super.showInfo();   // reuse the parent's output instead of copying it
        System.out.println("[Car]   Doors: " + doors + ", Fuel: " + fuelType);
    }
}
