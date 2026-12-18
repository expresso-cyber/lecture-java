package second_oops.abstraction;

/**
 * AbstractionDemo — ties abstract class + interface + polymorphism together.
 *
 * Sections:
 *   1. Abstract class hierarchy: Circle and Square implement Shape's contract.
 *   2. Shape[] loop -> runtime polymorphism on the abstract method area().
 *   3. Named class implementing MULTIPLE interfaces.
 *   4. Anonymous inner class: implement Payment on the spot, no named class.
 *   5. Interface constants / static / default methods.
 *
 * Circle, Square and CashPayment are package-private and live in this file
 * on purpose, so the abstraction classes can be compared side by side.
 */
class Circle extends Shape {

    private double radius;

    public Circle(String name, double radius) {
        super(name);               // constructor chaining into the abstract parent
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;   // HOW circles compute area — hidden detail
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Square extends Shape {

    private double side;

    public Square(String name, double side) {
        super(name);
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;                  // HOW squares compute area — hidden detail
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }
}

/** One class implementing TWO interfaces: Payment AND Refundable. */
class CashPayment implements Payment, Refundable {

    private String cashier;

    public CashPayment(String cashier) {
        this.cashier = cashier;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Cash] " + cashier + " collected Rs." + amount + " in cash.");
    }

    @Override
    public void refund(double amount) {
        System.out.println("[Cash] " + cashier + " refunded Rs." + amount + " in cash.");
    }
}

public class AbstractionDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Abstract class: subclasses fulfil the contract ===");
        Shape circle = new Circle("Circle-1", 3);      // parent-typed reference is fine
        Shape square = new Square("Square-1", 4);       // abstract classes cannot be new'ed themselves

        System.out.println("\n=== 2. Runtime polymorphism on the abstract method ===");
        // Caller says WHAT (area), objects decide HOW.
        Shape[] shapes = { circle, square };
        for (Shape s : shapes) {
            s.describe();    // describe() is concrete (shared); area()/perimeter() come from subclasses
        }

        System.out.println("\n=== 3. Interface: multiple implementations of one contract ===");
        Payment cardPayment = new Payment() {           // anonymous inner class
            @Override
            public void pay(double amount) {
                System.out.println("[Card] Paid Rs." + amount + " via card terminal.");
            }
        };
        cardPayment.pay(2500);
        cardPayment.receipt();      // default method: body inherited from the interface

        System.out.println("\n=== 4. One class implementing TWO interfaces ===");
        CashPayment cash = new CashPayment("Counter-3");
        cash.pay(499);
        cash.refund(100);           // method from Refundable
        cash.receipt();             // default method from Payment

        System.out.println("\n=== 5. Interface constants and static methods ===");
        Payment.info();                       // static method on the interface itself
        System.out.println("Interface constant MAX_AMOUNT = " + Payment.MAX_AMOUNT);

        System.out.println("\n=== 6. What abstraction HIDES ===");
        System.out.println("Calling code only knows: describe() / pay(amount).");
        System.out.println("Whether area() uses pi*r*r or side*side never leaks out.");
        System.out.println("Adding a Triangle subclass later needs no caller changes.");
    }
}
