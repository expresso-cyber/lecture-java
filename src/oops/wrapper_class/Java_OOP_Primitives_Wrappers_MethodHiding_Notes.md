# Java OOP Concepts: Primitives, Wrapper Classes, Method Hiding & StackOverflowError

A structured study guide with simple explanations, interview-ready answers, Java code examples, console outputs, and point-wise explanations.

---

## 1. Why Java is NOT 100% Object-Oriented

### Key Points
* **Pure OOP rule:** Every single thing in the language must be an object.
* **Java's reality:** Java uses 8 basic **primitive data types** (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`) that are just raw values, not objects.
* **Static keyword:** Java allows `static` methods and variables to run directly through a class without creating any object.

### How to Explain in an Interview
> "Java is not a 100% pure object-oriented language because a pure OOP language requires everything to be an object. Java supports eight primitive data types like `int` and `boolean` which are not objects, and it also allows `static` members to be accessed directly through the class without creating an object."

### Simple Java Code Example
```java
class Demo {
    static int count = 10; // static variable + primitive data type

    static void showCount() {
        System.out.println("Count is: " + count);
    }

    public static void main(String[] args) {
        int age = 25; // Primitive value, NOT an object
        System.out.println("Age: " + age);

        // Calling static method without creating a Demo object
        Demo.showCount();
    }
}
```

### Output
```text
Age: 25
Count is: 10
```

### Code Explanation (Point-Wise)
* **`int age = 25;`:** `age` holds a plain numeric value directly in memory. It is not an object and has no methods attached to it.
* **`static int count = 10;`:** This variable belongs to the `Demo` class itself rather than an instance (object) of `Demo`.
* **`Demo.showCount();`:** We call `showCount()` directly using the class name `Demo` without using the `new` keyword to create an object—something a pure OOP language does not allow.

---

## 2. Wrapper Classes & the "100% OOP" Myth

### Key Points
* **What it is:** A wrapper class wraps a primitive data type inside an object (for example, `int` becomes `Integer`). *(Note: Primitives are **data types**, not "primitive classes.")*
* **Why it still isn't 100% OOP:** Even if you only use `Integer` instead of `int`, Java still converts it back to a raw primitive behind the scenes to perform math (called **unboxing**).
* **The `main` method:** Every Java program needs `public static void main` to start, which uses `static`—breaking the pure OOP rule.

### How to Explain in an Interview
> "Wrapper classes convert primitive data types into objects, which lets us use them in collections like `ArrayList`. However, using wrapper classes still doesn't make Java 100% object-oriented because Java internally unboxes them back into primitives to perform operations, and the entry point of any Java program still relies on a `static` main method."

### Simple Java Code Example
```java
public class WrapperExample {
    public static void main(String[] args) {
        Integer num1 = 10; // Autoboxing: primitive int 10 -> Integer object
        Integer num2 = 20; // Autoboxing: primitive int 20 -> Integer object

        // Java internally converts num1 and num2 back to primitive int (Unboxing) to add them,
        // then wraps the result back into an Integer object (Autoboxing).
        Integer sum = num1 + num2;

        System.out.println("Sum: " + sum);
    }
}
```

### Output
```text
Sum: 30
```

### Code Explanation (Point-Wise)
* **`Integer num1 = 10;`:** Java automatically wraps the raw primitive `10` into an `Integer` object. This automatic conversion is called **autoboxing**.
* **`num1 + num2`:** Objects cannot be added directly using `+`. Behind the scenes, Java extracts the raw `int` values (`10` and `20`) to add them. This is called **unboxing**.
* **`public static void main`:** Even though we only used `Integer` objects inside the program, the program still starts with a `static` method, proving the program is not 100% object-oriented.

---

## 3. Inheriting `final` and `static` Methods (Method Hiding)

### Key Points
* **Both are inherited:** A child class receives both `final` and `static` methods from its parent class and can use them.
* **Neither can be overridden:**
  * A **`final` method** is locked. You cannot rewrite it in the child class at all (causes a compile-time error).
  * A **`static` method** belongs to the class, not an object. If you write the same `static` method in the child class, it doesn't override the parent's method—it simply covers it up. This is called **method hiding**.

### How to Explain in an Interview
> "Both `final` and `static` methods are inherited by a child class, but neither can be overridden. A `final` method cannot be redeclared in a subclass at all. For a `static` method, if the child class defines a method with the exact same signature, it doesn't override the parent method—it hides it, which is known as method hiding."

### Simple Java Code Example
```java
class Parent {
    final void lockedMethod() {
        System.out.println("Parent final method: Inherited, cannot be changed.");
    }

    static void staticMethod() {
        System.out.println("Parent static method.");
    }
}

class Child extends Parent {
    // Trying to redeclare lockedMethod() here would cause a COMPILE-TIME ERROR.

    // This does NOT override Parent.staticMethod(); it HIDES it.
    static void staticMethod() {
        System.out.println("Child static method (Hiding parent method).");
    }
}

public class InheritanceTest {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.lockedMethod();    // Inherited from Parent

        Parent.staticMethod(); // Calls Parent's version
        Child.staticMethod();  // Calls Child's version (Method Hiding)
    }
}
```

### Output
```text
Parent final method: Inherited, cannot be changed.
Parent static method.
Child static method (Hiding parent method).
```

### Code Explanation (Point-Wise)
* **`obj.lockedMethod();`:** The `Child` class did not write `lockedMethod()`, yet `obj` can call it because `final` methods are inherited from `Parent`.
* **`static void staticMethod()` in `Child`:** Because `staticMethod()` has the exact same name and parameters as the one in `Parent`, it hides the parent's version instead of overriding it.
* **`Parent.staticMethod()` vs `Child.staticMethod()`:** Which static method runs depends on the **class name** used to call it, not the object type.

---

## 4. Calling a Hidden `static` Method & `StackOverflowError`

### Key Points
* **Normal behavior:** Calling `ChildClass.staticMethod()` runs the child's version of the method smoothly with **no errors**.
* **Why `StackOverflowError` happens:** This error has nothing to do with method hiding. It only happens when a method gets stuck calling **itself** over and over forever (infinite recursion).
* **Example of the mistake:** If `ChildClass.show()` calls `ChildClass.show()` inside itself by accident instead of calling `ParentClass.show()`, the program crashes with a `StackOverflowError`.

### How to Explain in an Interview
> "Calling a hidden static method using `ChildClass.methodName()` executes the child class's version normally without any error. A `StackOverflowError` only occurs if a method accidentally calls itself recursively without a base condition—for instance, if the child's static method calls itself instead of `ParentClass.methodName()`."

### Simple Java Code Example
```java
class Parent {
    static void show() {
        System.out.println("Parent show()");
    }
}

class Child extends Parent {
    static void show() {
        // CORRECT WAY to call parent's hidden method:
        Parent.show();
        System.out.println("Child show()");

        // MISTAKE THAT CAUSES StackOverflowError:
        // If you write Child.show(); here, it calls itself forever!
    }
}

public class StackOverflowDemo {
    public static void main(String[] args) {
        // Runs cleanly with NO error:
        Child.show();
    }
}
```

### Output
```text
Parent show()
Child show()
```
*(Note: If `Parent.show();` is replaced with `Child.show();`, the program crashes with `Exception in thread "main" java.lang.StackOverflowError`.)*

### Code Explanation (Point-Wise)
* **`Child.show();` in `main`:** Calling the hidden static method with the child class name executes normally and prints both lines without any error.
* **`Parent.show();` inside `Child.show()`:** To call the parent's hidden static method from inside the child class, you must explicitly use `Parent.show()`.
* **How `StackOverflowError` happens:** If you mistakenly write `Child.show()` (or simply `show()`) inside `Child.show()`, the method keeps calling itself endlessly until Java's call stack memory fills up and throws a `StackOverflowError`.
