# Abstraction — Notes (detailed)

## 1. Definition
Abstraction means exposing only the essential behaviour ("WHAT") while hiding the
implementation ("HOW"). When you call area() on a Shape you should not care whether
the maths inside is pi*r*r or side*side. Compare:
- Encapsulation: protect internal data.
- Abstraction:   hide internal mechanics of behaviour.

## 2. Two tools in Java

### abstract class
Syntax:
    public abstract class Shape {
        protected String name;                 // state allowed
        public Shape(String name) { ... }      // constructor allowed
        public void describe() { ... }          // concrete method allowed
        public abstract double area();          // NO body: subclass must implement
    }
Key rules:
- Cannot be instantiated: `new Shape(...)` is a compile error.
- May mix abstract methods (no body) and normal methods (with body).
- May have fields, constructors, any access modifiers.
- A subclass MUST implement every inherited abstract method,
  otherwise the subclass itself must be declared abstract.
- Use an abstract class when subclasses share STATE + partial behaviour.
  Here every shape has a name and can describe() itself; only the area formula differs.

### interface
Syntax:
    public interface Payment {
        void pay(double amount);            // implicitly public abstract
        default void receipt() { ... }       // Java 8+: method with a body
        static void info() { ... }           // Java 8+: helper on the interface itself
    }
Key rules:
- Methods are implicitly public abstract (unless default/static/private).
- Fields are implicitly public static final — constants only.
- A class implements an interface with `implements` and MUST give bodies to all
  abstract methods.
- A class may implement MANY interfaces (Java's answer to multiple inheritance
  of type). A class may also extend one class AND implement several interfaces.
- Use an interface when unrelated classes share only a CAPABILITY
  (payable, printable, comparable) rather than state.

## 3. abstract class vs interface (quick compare)
| Aspect            | abstract class              | interface                     |
|-------------------|-----------------------------|-------------------------------|
| Keyword           | abstract class / extends    | interface / implements         |
| Multiple?         | only one                    | many                           |
| Fields            | any kind                    | public static final only       |
| Method bodies      | yes                         | default/static/private methods |
| Constructors       | yes                         | no                             |
| When to prefer     | shared state + partial code | pure capability contract       |

## 4. How abstraction, inheritance and polymorphism meet
1. Abstraction defines the contract: `abstract double area()`.
2. Inheritance transmits it: Shape -> Circle, Shape -> Square.
3. Subclasses fulfil it with their own formula.
4. Polymorphism exploits it: a `Shape[]` loop calls area() once, and every
   object computes its own area. Adding Triangle later requires ZERO changes
   to the loop — that is the practical payoff of abstraction.

## 5. Extra styles shown in the demo
- Anonymous inner class: implement Payment on the spot without a named class
  (`new Payment() { public void pay(...) {...} }`) — handy for one-off behaviour.
- A class can implement multiple interfaces at once (CashPayment implements
  Payment and Refundable in the demo file).

## Files in this package
- Shape.java          abstract class with abstract area()/perimeter() + describe().
- Payment.java        interface with abstract pay(), default receipt(), static info(),
                      plus a second small interface Refundable to show multiple implements.
- AbstractionDemo.java main(): Circle/Square subclasses, anonymous Payment,
                      multiple interface implementation, compile-time safety notes.
