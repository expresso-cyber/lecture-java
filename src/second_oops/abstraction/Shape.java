package second_oops.abstraction;

/**
 * Shape — an ABSTRACT CLASS.
 *
 * Why abstract? Every shape can describe() itself in a generic way (concrete
 * method below), but there is no single formula for area(): circles use pi*r*r,
 * squares use side*side. So area() stays ABSTRACT — a promise that every
 * concrete subclass will supply its own version.
 *
 * Key rules visible here:
 *  - `new Shape(...)` is forbidden: abstract classes cannot be instantiated.
 *  - Fields and constructors ARE allowed in an abstract class; subclasses call
 *    them through super(...).
 *  - A subclass MUST implement every abstract method, or declare itself abstract.
 */
public abstract class Shape {

    // STATE lives here because abstract classes may hold fields.
    protected String name;

    // CONSTRUCTOR: never invoked with `new Shape(...)` directly, but always
    // reachable by subclasses through super(name).
    protected Shape(String name) {
        this.name = name;
    }

    /** CONCRETE method: shared implementation for every subclass. */
    public void describe() {
        System.out.println("Shape [" + name + "] area = " + area()
                + ", perimeter = " + perimeter());
    }

    /** ABSTRACT methods: contract only, no body, terminated with ';'. */
    public abstract double area();

    public abstract double perimeter();
}
