# Java Interface Concepts & Study Notes

## 1. Annotated Code & Notes

```java
package oops;

interface X {
    void getData();
}

interface Y {
    void getData();
}

class Z implements X, Y {
    @Override
    public void getData() {
        System.out.println("Getting data from Z");
    }
}

public class InterfaceConcept {
    public static void main(String[] args) {
        Z obj = new Z();
        obj.getData();

        // Interface:

        // Interface provide 100% abstraction, whereas abstract class provide up to 100% abstraction
        // -> [Note]: Prior to Java 8, interfaces provided 100% abstraction. Since Java 8/9, interfaces can have default, static, and private methods with bodies, so they also provide up to 100% abstraction.

        // We write interface using the interface keyword, in abstract class we use abstract keyword
        // -> [Note]: Spot on!

        // By default the data members ( variables ) of the interface is set to public static final, but in abstract class we have to explicitly provide abstract keyword to its method
        // -> [Note]: Interface variables are 'public static final' constants, while abstract classes can have regular instance variables. (Keep method rules separate from variable rules!)

        // By default the member functions ( methods ) of the interface has public abstract ( non-access modifier )
        // -> [Note]: Accurate for standard interface methods (unless marked 'default', 'static', or `private`). In an abstract class, you must explicitly use the 'abstract' keyword for abstract methods.

        // We can inherit inheritance using implements keyword , whereas in class we use extends keyword to inherit from the parent class
        // -> [Note]: Wording tweak: A class "implements an interface" using 'implements', and "inherits a class" using 'extends' (an interface also uses 'extends' to inherit another interface).

        // Using interface we can resolve the conflict of Diamond Ambiguity Problem
        // -> [Note]: True for abstract methods since they have no body. However, if two interfaces have the same 'default' method, the implementing class must explicitly override it to resolve the conflict.

        // The method of the class which inherits the interface should be explicitly set to public
        // -> [Note]: Spot on! Because interface methods are implicitly 'public', overriding them requires 'public' so you don't reduce visibility.
    }
}
```

---

## 2. Java 8+ Diamond Problem with `default` Methods

When two interfaces provide a `default` method with the exact same signature, Java enforces an explicit override in the implementing class to resolve the ambiguity. You can still invoke a specific interface's default implementation using `InterfaceName.super.methodName()`.

```java
package oops;

interface A {
    default void show() {
        System.out.println("Default show() from Interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Default show() from Interface B");
    }
}

class C implements A, B {
    // Must override show() to resolve the Diamond Ambiguity Problem
    @Override
    public void show() {
        // Call Interface A's default method
        A.super.show();
        // Call Interface B's default method
        B.super.show();
        // Custom implementation
        System.out.println("Resolved show() in Class C");
    }
}

public class DefaultMethodDiamond {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
```

---

## 3. Quick Revision Summary: Interface vs. Abstract Class

| Feature | Interface | Abstract Class |
| :--- | :--- | :--- |
| **Keyword** | `interface` | `abstract class` |
| **Abstraction Level** | Up to 100% (100% before Java 8; Java 8+ supports `default`, `static`, and `private` methods) | Up to 100% (can have both abstract and concrete methods) |
| **Variables** | Implicitly `public static final` (constants) | Can have instance, static, final, or non-final variables |
| **Methods** | Implicitly `public abstract` (unless `default`, `static`, or `private`) | Must explicitly use `abstract` for abstract methods; supports all access modifiers |
| **Inheritance Keyword** | A class uses `implements`; an interface uses `extends` | A class uses `extends` |
| **Multiple Inheritance** | Supported (a class can implement multiple interfaces) | Not supported (a class can extend only one class) |
| **Overriding Visibility** | Overridden methods in an implementing class must be `public` | Overridden methods can keep the same or wider access modifier |
