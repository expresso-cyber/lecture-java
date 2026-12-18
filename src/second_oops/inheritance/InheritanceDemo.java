package second_oops.inheritance;

/**
 * InheritanceDemo — runs every flavour of inheritance in one program.
 *
 * Sections:
 *   1. Constructor chaining order (Vehicle -> Car -> ElectricCar print lines)
 *   2. Multilevel inheritance + super.showInfo() layering
 *   3. Hierarchical inheritance (Car and Motorbike as sibling subclasses)
 *   4. Runtime polymorphism with a parent-typed variable
 *   5. Static member shared across the whole hierarchy
 */
public class InheritanceDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Constructor chaining: watch the print order ===");
        System.out.println("Creating an ElectricCar:");
        ElectricCar ev = new ElectricCar("Tesla", 2025, 82);
        // Prints [Vehicle] then [Car] then [ElectricCar]: the parent part of the
        // object is always fully constructed before the child part.

        System.out.println("\n=== 2. Multilevel inheritance ===");
        ev.start();          // ElectricCar's override runs
        ev.refuel();         // inherited from Car (ONE level up)
        ev.finalRule();      // inherited from Vehicle (TWO levels up), cannot be overridden
        ev.showInfo();       // ElectricCar -> Car -> Vehicle output, thanks to super.showInfo()

        System.out.println("\n=== 3. Hierarchical inheritance ===");
        Motorbike bike = new Motorbike("Royal Enfield", 2024, false);
        bike.start();        // Motorbike's own override
        bike.showInfo();     // Vehicle output + Motorbike detail

        System.out.println("\n=== 4. Runtime polymorphism (parent variable, child object) ===");
        // A Vehicle reference may legally hold ANY subclass object (upcasting).
        Vehicle[] garage = {
                new Car("Honda", 2021, 4, "Petrol"),
                new Motorbike("Yamaha", 2023, false),
                ev
        };
        // One loop, one method call — each object runs ITS OWN overridden version.
        // The compiler only knows these are Vehicles; the JVM dispatches by object type.
        for (Vehicle v : garage) {
            v.start();
            v.showInfo();
        }

        System.out.println("\n=== 5. Static member shared by the whole hierarchy ===");
        System.out.println("Vehicles created in total: " + Vehicle.vehicleCount);
        System.out.println("Same counter seen via Car:  " + Car.vehicleCount);
        // Both lines print the same number: static members live on the class
        // hierarchy, not per object.
    }
}
