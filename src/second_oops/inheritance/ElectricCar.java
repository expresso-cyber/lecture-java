package second_oops.inheritance;

/**
 * ElectricCar — GRANDCHILD (MULTILEVEL inheritance:
 * ElectricCar IS-A Car IS-A Vehicle).
 *
 * Demonstrates:
 *  - a second level of super(...) chaining (ElectricCar -> Car -> Vehicle)
 *  - overriding a method at EACH level (showInfo) with super.showInfo()
 *  - overriding a parent method with completely NEW logic (start())
 *  - inheriting members from TWO levels up (brand/year via Vehicle, refuel() via Car)
 *  - why final methods cannot be overridden (commented block)
 */
public class ElectricCar extends Car {

    private int batteryKWh;

    public ElectricCar(String brand, int year, int batteryKWh) {
        // Calls Car's constructor, which itself calls Vehicle's first.
        super(brand, year, 4, "Electric");
        this.batteryKWh = batteryKWh;
        System.out.println("  [ElectricCar] constructor -> battery=" + batteryKWh + " kWh");
    }

    /** Overrides start(): an EV starts silently, so the parent logic is replaced. */
    @Override
    public void start() {
        System.out.println("[ElectricCar] Silent electric motor engaged. No fuel needed.");
    }

    /** Overrides showInfo(): layers ElectricCar detail on top of Car and Vehicle output. */
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("[ElectricCar] Battery: " + batteryKWh + " kWh");
    }

    /*
     * Vehicle.finalRule() is final, so the block below does NOT compile:
     *
     *   @Override
     *   public void finalRule() { }
     *
     * Error: "finalRule() in Vehicle cannot override finalRule() in Vehicle;
     *        overridden method is final". Inheritance gives you the method,
     *        but not the right to rewrite it.
     */
}
