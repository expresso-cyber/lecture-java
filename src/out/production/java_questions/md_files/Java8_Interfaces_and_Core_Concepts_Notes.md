# JAVA 8 INTERFACES & CORE CONCEPTS
### A clear, practical, beginner-friendly study guide

**Topics:** Default & Static Methods · Interface Ambiguity · Functional Interfaces · Lambda Expressions · Generic Classes · Upcasting · Anonymous Classes

## Contents

1. [Quick Map of the Topics](#1-quick-map-of-the-topics)
2. [Default and Static Methods in Interfaces](#2-default-and-static-methods-in-interfaces)
3. [Resolving Ambiguity Between Interface Default Methods](#3-resolving-ambiguity-between-interface-default-methods)
4. [Functional Interfaces](#4-functional-interfaces)
5. [Lambda Expressions](#5-lambda-expressions)
6. [Generic Classes](#6-generic-classes)
7. [Upcasting](#7-upcasting)
8. [Anonymous Classes](#8-anonymous-classes)
9. [Anonymous Class vs Lambda Expression](#9-anonymous-class-vs-lambda-expression)
10. [Common Mistakes and Corrections](#10-common-mistakes-and-corrections)
11. [Practice Questions](#11-practice-questions)
12. [Rapid Revision Sheet](#12-rapid-revision-sheet)
13. [Source Files Covered](#13-source-files-covered)

---

## 1. Quick Map of the Topics

These concepts are related, but they solve different problems.

| Concept | Main purpose | Remember it as |
|---|---|---|
| `default` method | Gives an interface a method body that implementing classes receive | A method with a body inside an interface |
| `static` interface method | Provides a utility/related operation attached to the interface itself | Call it using `InterfaceName.methodName()` |
| Default-method ambiguity | Resolves a conflict when two interfaces provide the same default method signature | The implementing class must choose/define the behavior |
| Functional interface | Represents a contract with one abstract method | One abstract method = suitable for a lambda |
| Lambda expression | Provides a concise implementation of a functional interface | Short implementation of the single abstract method |
| Generic class | Lets a class work with different data types while retaining type checks | Reusable code with type parameters |
| Upcasting | Stores a subclass object in a superclass/interface reference | Parent-type reference → child object |
| Anonymous class | Creates an object of a one-off class implementation without naming that class in source code | An unnamed class body used immediately |

### Relationship overview

```text
                         JAVA CONCEPTS
                               |
          +--------------------+--------------------+
          |                    |                    |
      INTERFACES            TYPE SAFETY          OBJECT REFERENCES
          |                    |                    |
    +-----+------+          Generics             Upcasting
    |            |
  default      static
  methods      methods
    |
    +---- conflict when two interfaces have the same default method
    |                  |
    |              Resolve by overriding the method
    |
Functional interface
    |
    +---- can be implemented using a lambda expression
    |
    +---- can also be implemented using an anonymous class
```

---

## 2. Default and Static Methods in Interfaces

### 2.1 Your original notes

> In Java 8+ the main change in interface is that we can write normal method using `default` and `static` keyword.
>
> So it means: we can create a sub-class which inherits the interface using `implements` keyword.
>
> `default` Method in interface => We can access the default method of the interface by creating an object of the class.
>
> `static` Method in interface => As static belongs to the interface/class, not to the particular object, because it's memory is allocated in memory one time. So we can access the static method using `interfaceName.methodName`.

### Correction & clearer explanation

Your overall idea is right. A few details are worth making more precise:

1. A class **implements** an interface; it does not extend an interface. An interface can **extend** another interface.
2. Before Java 8, interface methods generally described behavior without providing ordinary instance-method implementations. Java 8 introduced **default methods** and **static methods** in interfaces.
3. A default method has a body and is available through an instance of a class that implements the interface. The implementing class may override it.
4. A static interface method belongs to the interface itself. Call it with `InterfaceName.methodName()`. It is **not inherited** by the implementing class, so `ImplementingClass.methodName()` is not the correct way to call that interface static method.
5. Rather than saying static methods occupy memory “one time,” it is clearer to say that a static method is associated with the type, not with an individual object.

### 2.2 What do `default` and `static` look like?

```java
interface Device {
    // Default method: available to implementing objects
    default void start() {
        System.out.println("Device is starting");
    }

    // Static method: called through the interface name
    static void showCategory() {
        System.out.println("General device");
    }
}

class Phone implements Device {
    // Phone receives Device.start() without needing to override it.
}

public class InterfaceMethodsDemo {
    public static void main(String[] args) {
        Phone phone = new Phone();
        phone.start();                 // Calls the default method

        Device.showCategory();         // Calls the interface static method

        // Phone.showCategory();       // Compile-time error: not inherited
        // phone.showCategory();       // Compile-time error: not an instance method
    }
}
```

**Expected output**

```text
Device is starting
General device
```

### 2.3 Flowchart: which syntax should I use?

```mermaid
flowchart TD
    A[Need to call an interface method?] --> B{Is it static?}
    B -- Yes --> C[Use InterfaceName.methodName()]
    B -- No --> D{Is it a default/instance method?}
    D -- Yes --> E[Call it through an implementing object]
```

### 2.4 Default method versus static method

| Point | `default` method | `static` method in an interface |
|---|---|---|
| Has a method body? | Yes | Yes |
| Associated with | An instance of an implementing class | The interface itself |
| Typical call | `object.method()` | `InterfaceName.method()` |
| Can implementing class override it? | Yes | No; it is not inherited as an instance method |
| Inherited by implementing class? | Available as an instance method, unless overridden | No |
| Main use | Add behavior that implementing classes may share or override | Keep a utility operation closely related to the interface |

### 2.5 The static-method rule in your note

> In interface we cannot inherit the interface static method in the sub-class as static belongs to the interface/class, not to the object of the sub-class. Also the static method of interface cannot be inherited and called from sub-class either through object or through `subClassName.staticMethodName`, in both the case in interface it will not work.
>
> But in the case of class, what we can do is we can access the static method of class using `subClassName.staticMethodName`.

**Correction & clearer explanation:** The rule for an interface static method is correct: call it through the interface name. For example, `Device.showCategory()`. An implementing class does not inherit it.

For class static methods, a subclass can refer to an accessible static method declared in a superclass using the subclass name, for example `Child.info()`. If the subclass declares another static method with the same signature, that declaration **hides** the superclass method; static methods are not overridden through runtime polymorphism. Prefer calling a static method through the type where it is declared when that makes the code clearer.

```java
class Parent {
    static void info() {
        System.out.println("Parent utility");
    }
}

class Child extends Parent {
}

class StaticClassDemo {
    public static void main(String[] args) {
        Parent.info();
        Child.info(); // Legal for an inherited class static method
    }
}
```

### Key points to remember

- Use `implements` when a class implements an interface.
- A `default` method has a body and can be called through an implementing object.
- A class may override a default method.
- An interface `static` method is called using `InterfaceName.methodName()`.
- Interface static methods are not inherited by implementing classes.
- Static methods in classes and static methods in interfaces have different inheritance/calling rules.

---

## 3. Resolving Ambiguity Between Interface Default Methods

### 3.1 What your source code demonstrates

Your `Ambiguity_Problem.java` defines two interfaces, `I` and `J`, and both provide a default method named `show()`. The class `childClass` implements both interfaces and defines its own `show()` method. The code then calls `J.super.show()` to select the `J` implementation.

Your source contains these lines:

```java
interface I {
    default void show() {
        System.out.println("This is method of I");
    }
}

interface J {
    default void show() {
        System.out.println("This is method of I");
    }
}

class childClass implements I, J {
    public void show() {
        // I.super.show(); // to get the method of interface I
        J.super.show();    // to get the method of interface J
    }
}
```

### Correction & clearer explanation

When a class implements two unrelated interfaces that provide the same default method signature, Java cannot simply choose one automatically. The class must resolve the conflict by overriding that method. Inside the overriding method, it may call a particular interface's default implementation with `InterfaceName.super.methodName()`.

In your original code, both interfaces print **“This is method of I.”** That appears to be a copy-and-paste mistake. The `J` implementation should say that it is `J`'s method so the selected implementation is visible in the output.

### 3.2 Corrected runnable example

```java
interface I {
    default void show() {
        System.out.println("This is the default method of I");
    }
}

interface J {
    default void show() {
        System.out.println("This is the default method of J");
    }
}

class ChildClass implements I, J {
    @Override
    public void show() {
        // Choose which interface implementation to call:
        J.super.show();

        // To choose I's implementation instead, use:
        // I.super.show();

        // You could also write a completely new implementation here.
    }
}

public class AmbiguityDemo {
    public static void main(String[] args) {
        ChildClass child = new ChildClass();
        child.show();
    }
}
```

**Expected output**

```text
This is the default method of J
```

### 3.3 ASCII diagram

```text
             interface I                  interface J
          +----------------+            +----------------+
          | default show() |            | default show() |
          +--------+-------+            +--------+-------+
                   \                            /
                    \                          /
                     +------------------------+
                     |       ChildClass       |
                     | implements I and J     |
                     |                        |
                     | overrides show()       |
                     | chooses I.super.show()  |
                     | or J.super.show()       |
                     +------------------------+
```

### 3.4 Flowchart: resolving the conflict

```mermaid
flowchart TD
    A[Class implements two interfaces] --> B[Both interfaces define same default method signature]
    B --> C[Class overrides that method]
    C --> D{Which behavior is needed?}
    D -- Use I implementation --> E[Call I.super.methodName()]
    D -- Use J implementation --> F[Call J.super.methodName()]
    D -- Custom behavior --> G[Write the desired method body]
```

### Key points to remember

- The conflict occurs when multiple interface default methods match the same method signature.
- The implementing class resolves the conflict by overriding the method.
- `I.super.show()` and `J.super.show()` explicitly call a chosen interface default implementation.
- The syntax `InterfaceName.super.methodName()` is used inside the implementing class's instance method.

---

## 4. Functional Interfaces

### 4.1 Your original comment

> Functional Interface: Interface which has exactly one abstract method, and default and static method can be more than one.
>
> Categories of functional interface
>
> 1. Consumer functional interface (example: `void display(int a)`)
> 2. Supplier functional interface (example: `void display()`)
> 3. Predicate functional interface (example: `boolean display(int a)`)
> 4. Function functional interface (example: `int display(int a)`)

### Correction & clearer explanation

The main definition is correct: a functional interface has **exactly one abstract method** (often called a *single abstract method*, or SAM). It may also declare multiple `default` and `static` methods. The `@FunctionalInterface` annotation is optional, but it asks the compiler to check that the interface follows this rule.

The four categories are standard interfaces in the `java.util.function` package. Your examples for `Consumer`, `Predicate`, and `Function` express the general idea, but the **Supplier example needs correction**: a supplier returns a value and takes no input. It is not defined as a `void` method.

### 4.2 The four common built-in functional interfaces

| Interface | Input | Return value | Main abstract method | Meaning |
|---|---|---|---|---|
| `Consumer<T>` | One value of type `T` | `void` | `accept(T value)` | Consume/use a value; no result is returned |
| `Supplier<T>` | No input | A value of type `T` | `get()` | Supply/create a value |
| `Predicate<T>` | One value of type `T` | `boolean` | `test(T value)` | Check a condition |
| `Function<T, R>` | One value of type `T` | A value of type `R` | `apply(T value)` | Convert/map one value into another |

**Easy memory trick:**

```text
Consumer  = takes input, returns nothing
Supplier  = takes no input, returns a value
Predicate = takes input, returns true/false
Function  = takes input, returns a result
```

### 4.3 A custom functional interface

Your file contains:

```java
interface P {
    void display();

    default void show() {
        System.out.println("This is the default method of Interface P");
    }
}
```

This is a functional interface because `display()` is its only abstract method. The `default` method does not count as an abstract method.

A clearer version uses the annotation and a more descriptive name:

```java
@FunctionalInterface
interface DisplayAction {
    void display(); // The single abstract method

    default void showHelp() {
        System.out.println("This is a default method");
    }

    static void printInfo() {
        System.out.println("DisplayAction utility method");
    }
}
```

Adding a second unrelated abstract method would cause a compilation error because the interface would no longer satisfy `@FunctionalInterface`.

### 4.4 Using the four built-in interfaces

```java
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        Consumer<String> consumer = text -> System.out.println(text);
        consumer.accept("Hello from Consumer");

        Supplier<String> supplier = () -> "A value from Supplier";
        System.out.println(supplier.get());

        Predicate<Integer> predicate = number -> number > 10;
        System.out.println(predicate.test(15));

        Function<String, Integer> function = text -> text.length();
        System.out.println(function.apply("Java"));
    }
}
```

**Expected output**

```text
Hello from Consumer
A value from Supplier
true
4
```

### 4.5 Functional-interface flow

```mermaid
flowchart TD
    A[Define an interface] --> B{How many abstract methods?}
    B -- Exactly one --> C[It can be a functional interface]
    C --> D[Optional: add @FunctionalInterface]
    D --> E[Implement using a class, anonymous class, or lambda]
    B -- More than one --> F[Not a functional interface for lambda assignment]
```

### Key points to remember

- One abstract method is the defining feature.
- Default and static methods are allowed in addition to that abstract method.
- `@FunctionalInterface` lets the compiler validate your intention.
- `Consumer` returns nothing; `Supplier` returns something without input.
- `Predicate` returns a boolean; `Function` transforms an input into a result.

---

## 5. Lambda Expressions

### 5.1 Your original comment

> lambda expression: The method which has no name. We can create lambda expression for only functional interface (the interface which has exactly one abstract method). Whatever we write into this lambda expression will written directly inside the body of interface abstract method. then we can call it using the interface variable and abstract method name (i.e., `interfaceName.abstractMehodName`).

### Correction & clearer explanation

A lambda expression is an **anonymous function-like expression** used to provide an implementation of a functional interface's single abstract method. Saying “a method with no name” is a useful first approximation, but a lambda is more precisely an expression that can be passed around as a value and used where a functional-interface implementation is expected.

The compiler determines the target functional interface from the context. You call the lambda through the interface's abstract method, or through a built-in functional interface method such as `Predicate.test()` or `Function.apply()`.

### 5.2 Basic syntax

```java
(parameters) -> expression
```

Or, when multiple statements are needed:

```java
(parameters) -> {
    // statements
    // return a value when the method requires one
}
```

Examples:

```java
(a, b) -> a + b           // Two parameters, expression body
number -> number % 2 == 0 // One parameter; parentheses may be omitted
() -> "Hello"            // No parameters
```

### 5.3 Corrected version of your lambda example

Your original code uses a custom interface for addition, another for checking whether a number is even, and `Predicate<Integer>` from Java's standard library. The approach is correct. The following version uses clearer names and explicitly shows how each abstract method is called.

```java
import java.util.function.Predicate;

@FunctionalInterface
interface AddOperation {
    int add(int a, int b);
}

@FunctionalInterface
interface EvenChecker {
    boolean isEven(int number);
}

public class LambdaExpressionDemo {
    public static void main(String[] args) {
        AddOperation addition = (a, b) -> a + b;
        System.out.println(addition.add(20, 30));

        EvenChecker checker = number -> number % 2 == 0;
        System.out.println(checker.isEven(23));

        Predicate<Integer> predicate = number -> number % 2 == 0;
        System.out.println(predicate.test(30));
    }
}
```

**Expected output**

```text
50
false
true
```

### 5.4 How does a lambda work?

```text
AddOperation addition = (a, b) -> a + b;
```

Read it as:

```text
AddOperation is a functional interface
             |
             v
It declares add(int, int), returning int
             |
             v
(a, b) -> a + b provides that method's implementation
             |
             v
addition.add(20, 30) invokes the implementation
             |
             v
Result: 50
```

### 5.5 When do we use a lambda?

Lambdas are especially useful when passing small behavior into another method, for example filtering a list, sorting data, responding to an event, or using methods such as `forEach`, `removeIf`, and `stream().filter()`.

```java
import java.util.Arrays;
import java.util.List;

public class LambdaListDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Ravi", "Anil");

        names.forEach(name -> System.out.println(name));
    }
}
```

### Key points to remember

- `->` separates the parameter list from the body.
- A lambda needs a target functional interface.
- Parentheses can be omitted for one inferred parameter, such as `number -> number * 2`.
- Use braces for a multi-statement body; use `return` when a value-returning block needs to return a result.
- The interface's abstract method name is still used when calling a custom functional interface; built-ins have names such as `accept`, `get`, `test`, and `apply`.

---

## 6. Generic Classes

### 6.1 Your original comment

> Generic class: In generic class we can decide what data should be provided to the variables and methods when we create a object of the class.

Your original code:

```java
class A<S, I, B> {
    S data;

    I add(I a) {
        return a;
    }
}
```

### Correction & clearer explanation

Your core idea is correct. A generic class declares **type parameters** so that the type is supplied when the class is used. This makes a class reusable with different types while allowing the compiler to check type compatibility.

A few specific observations about your example:

- `S`, `I`, and `B` are legal type-parameter names, although conventional names such as `T`, `R`, and `U` are easier for most Java developers to recognize.
- `S` determines the type of `data`.
- `I` determines the parameter and return type of `add`.
- `B` is declared but not used in the original class. That is legal, but it serves no purpose until it is used in a field, parameter, return type, or other type position.
- The method named `add` does **not add two numbers**. It simply returns the same value it receives. Rename it or change its implementation so that its behavior matches its name.

### 6.2 Corrected version that uses all three type parameters

This version stays close to your original structure but gives each type parameter a purpose.

```java
class A<S, I, B> {
    S data;
    B status;

    I echo(I value) {
        return value;
    }
}

public class GenericClassDemo {
    public static void main(String[] args) {
        A<String, Integer, Boolean> item = new A<>();

        item.data = "Hello";
        item.status = true;

        System.out.println(item.data);
        System.out.println(item.echo(20));
        System.out.println(item.status);
    }
}
```

**Expected output**

```text
Hello
20
true
```

The declaration `A<String, Integer, Boolean>` tells Java to treat `S` as `String`, `I` as `Integer`, and `B` as `Boolean` for that use of the class. The `<>` on the constructor side is the **diamond operator**; Java infers the same type arguments from the variable declaration.

### 6.3 Generic type mapping

```text
A<S, I, B>
   |  |  |
   |  |  +------ becomes Boolean
   |  +--------- becomes Integer
   +------------ becomes String

A<String, Integer, Boolean> item = new A<>();
```

### 6.4 A smaller, common example: `Box<T>`

```java
class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

public class BoxDemo {
    public static void main(String[] args) {
        Box<String> textBox = new Box<>();
        textBox.set("Java");
        System.out.println(textBox.get());

        Box<Integer> numberBox = new Box<>();
        numberBox.set(100);
        System.out.println(numberBox.get());
    }
}
```

**Expected output**

```text
Java
100
```

The same `Box<T>` class stores either a `String` or an `Integer`, depending on its type argument. A `Box<String>` will not accept an `Integer` through `set`, which helps catch mistakes at compile time.

### 6.5 Why use generics?

- **Reusability:** write a class once and use it with multiple data types.
- **Type safety:** detect many incompatible-type errors at compile time.
- **Less casting:** retrieve values with their expected types rather than manually casting from `Object`.
- **Clearer intent:** `Box<String>` tells the reader what kind of value the box should hold.

### Key points to remember

- A generic class declares type parameters between angle brackets, such as `<T>` or `<T, U>`.
- Provide concrete type arguments when creating a parameterized reference, such as `Box<String>`.
- Use reference types for generic type arguments; primitive types like `int` are represented by wrapper types such as `Integer`.
- A declared type parameter that is never used is usually unnecessary.
- A method's name should describe what it actually does.

---

## 7. Upcasting

### 7.1 Your original note

> upcasting: We can create and store the object of subclass in the variable of a class. Example: `A b = new B();`

Your `Upcasting.java` currently contains this structure:

```java
class A {
    void show() {
        System.out.println("This is show method of A");
    }
}

class B {
    void show() {
        System.out.println("This is Display method of A");
    }

    void display() {
        System.out.println("This is Display method of B");
    }
}
```

and then creates `B b = new B();`.

### Correction & clearer explanation

The note gives the right form of an upcasting assignment, **provided that `B` extends `A`** (or, more generally, that the object is assignable to the reference type). But in the source code, `B` does **not** extend `A`, and the program creates `B b = new B()`. That is ordinary object creation, not upcasting.

**Upcasting** means assigning a reference to a subclass object to a variable whose type is its superclass, or assigning an implementing object to a variable whose type is its interface. It is normally an implicit and safe widening of the reference type.

### 7.2 Corrected upcasting example

```java
class A {
    void show() {
        System.out.println("show() from A");
    }
}

class B extends A {
    @Override
    void show() {
        System.out.println("show() overridden in B");
    }

    void display() {
        System.out.println("display() from B");
    }
}

public class UpcastingDemo {
    public static void main(String[] args) {
        A reference = new B(); // Upcasting: B object, A reference
        reference.show();      // Runtime dispatch invokes B.show()

        // reference.display();
        // Compile-time error: display() is not declared in A.
    }
}
```

**Expected output**

```text
show() overridden in B
```

### 7.3 How the reference and object differ

```text
A reference = new B();
|             |
|             +------------------ object created: B
|
+-------------------------------- reference's declared type: A

The reference can directly access methods declared/visible through A.
For an overridden instance method, Java chooses the implementation
based on the actual object's runtime class.
```

### 7.4 Why can `show()` run but `display()` cannot?

There are two related rules:

1. **Compile-time access:** The compiler checks which methods are available through the reference's declared type. Since `reference` is declared as `A`, you can call methods available in `A`. `display()` exists only in `B`, so `reference.display()` does not compile.
2. **Runtime method dispatch:** If an accessible instance method is overridden in `B`, Java invokes `B`'s implementation when the actual object is a `B`. That is why `reference.show()` prints the message from `B`.

### 7.5 Upcasting to an interface

Upcasting is not limited to parent classes. An implementation object can be stored in a variable of an interface type:

```java
interface Printable {
    void print();
}

class Report implements Printable {
    @Override
    public void print() {
        System.out.println("Printing report");
    }
}

public class InterfaceUpcastingDemo {
    public static void main(String[] args) {
        Printable item = new Report();
        item.print();
    }
}
```

Here, `item` is a `Printable` reference, while the object created is a `Report`.

### Key points to remember

- Upcasting uses a superclass or interface reference for a subclass/implementing object.
- `B` must actually extend `A` for `A reference = new B()` to compile.
- The declared reference type controls which members can be called directly.
- An overridden instance method is selected according to the actual object's class at runtime.
- Upcasting does not change the object; it changes the type through which the object is referenced.

---

## 8. Anonymous Classes

### 8.1 Your original comment

> Anonymous class: A class which has body but does nto has class keyword and name. This is used when we want to create the store the data and method of the interface/class, here the object class/interface is not created, instead the anaonymous class implements/extends the interface/class and store in the respective interface/class variable.

Your code:

```java
I i = new I() {
    public void show() {
        System.out.println("This is show method");
    }
};

i.show();
```

### Correction & clearer explanation

Your code correctly creates an anonymous class that implements interface `I`, but the explanation needs a key correction: **an object is created**. What is not written explicitly is a named class declaration for that implementation. The expression `new I() { ... }` declares an anonymous class body and creates an instance of it.

An anonymous class is a class without an explicit name in the source code. It is often used for a one-off implementation of an interface or a one-off subclass of a class. In this example, `I` is the reference type; the object is an instance of the generated anonymous implementation class.

### 8.2 Corrected example

```java
interface MessageAction {
    void show();
}

public class AnonymousClassDemo {
    public static void main(String[] args) {
        MessageAction action = new MessageAction() {
            @Override
            public void show() {
                System.out.println("This is the show method");
            }
        };

        action.show();
    }
}
```

**Expected output**

```text
This is the show method
```

### 8.3 How to read the syntax

```text
MessageAction action = new MessageAction() {
    public void show() {
        // implementation
    }
};
```

```text
MessageAction action
        |
        +---- variable uses the interface type

new MessageAction() { ... }
        |
        +---- declares an anonymous implementation and creates its object

action.show()
        |
        +---- calls show() through the interface reference
```

### 8.4 Anonymous class with a class (not an interface)

An anonymous class can also extend a class. For example:

```java
class Greeting {
    void sayHello() {
        System.out.println("Hello");
    }
}

public class AnonymousSubclassDemo {
    public static void main(String[] args) {
        Greeting greeting = new Greeting() {
            @Override
            void sayHello() {
                System.out.println("Hello from an anonymous subclass");
            }
        };

        greeting.sayHello();
    }
}
```

The anonymous class here is a subclass of `Greeting` and overrides its method.

### Key points to remember

- An anonymous class has no explicitly declared name in source code.
- It can implement an interface or extend a class.
- `new InterfaceName() { ... }` creates an object of the anonymous implementation class.
- The object is stored in a variable whose declared type may be the interface or superclass.
- Anonymous classes can contain method implementations and instance-specific behavior.

---

## 9. Anonymous Class vs Lambda Expression

Both can provide behavior for a functional interface, but they are not identical.

| Point | Anonymous class | Lambda expression |
|---|---|---|
| Syntax | Uses `new Type() { ... }` | Uses `parameters -> expression/body` |
| Requires a functional interface? | No; can implement an interface with multiple abstract methods if all are implemented | Yes, it needs a functional-interface target type |
| Amount of code | Usually more verbose | Usually shorter |
| Can define its own additional instance methods? | Yes, in the anonymous class body, although they are not accessible through a broader interface reference without another type mechanism | No separate anonymous-class body in which to declare extra methods |
| `this` meaning | Refers to the anonymous class instance | Refers to the enclosing context; a lambda does not create a new `this` scope in the same way |
| Good use case | One-off implementation requiring multiple methods or extra instance behavior | Short implementation of one abstract method, especially callbacks and collection processing |

### Same task, two styles

**Anonymous class:**

```java
Runnable first = new Runnable() {
    @Override
    public void run() {
        System.out.println("Running");
    }
};
first.run();
```

**Lambda expression:**

```java
Runnable second = () -> System.out.println("Running");
second.run();
```

`Runnable` is a functional interface because it has one abstract method, `run()`. The lambda version is shorter because Java can infer the target interface from the variable declaration.

---

## 10. Common Mistakes and Corrections

| Mistake or misleading wording | Correction |
|---|---|
| “A class inherits an interface.” | A class **implements** an interface. An interface may **extend** another interface. |
| “A static interface method can be called using the implementing class name.” | Call it using the interface name, such as `Device.showCategory()`. |
| “A supplier is `void display()`.” | A supplier has no input and **returns** a value, for example `String get()`. |
| “A lambda is just a method with no name.” | That is a beginner-friendly shortcut; a lambda is an expression that implements a functional interface's single abstract method. |
| “`A b = new B()` is always valid.” | It is valid only when `B` is a subtype of `A` (or otherwise assignable to `A`). |
| “The object/interface is not created for an anonymous class.” | An object **is created**. The implementation class is not explicitly named in the source. |
| Two interfaces supply the same default method, so Java chooses one. | The implementing class must resolve the conflict by overriding the method. |
| A generic type parameter is declared but never used. | This is allowed but often unnecessary; use it meaningfully or remove it. |
| A method named `add` only returns its argument. | Rename it to match its behavior or implement actual addition. |
| Two interfaces both print “method of I.” | Use distinct messages to make it clear which implementation is being called. |

### Quick debugging checklist

When your Java code does not compile, ask:

1. Does the class use `implements` or `extends` correctly?
2. If using a lambda, does the target interface have exactly one abstract method?
3. If two defaults conflict, did the class override the method?
4. Am I calling an interface static method through the interface name?
5. Is the reference type compatible with the object type?
6. Does the code in this section belong in its own file with the matching public class name?

---

## 11. Practice Questions

Try answering these before checking the rapid revision section.

### Conceptual questions

1. What is a default method in an interface?
2. Why were default methods useful when interfaces evolved in Java 8?
3. How do you call a static method declared inside an interface?
4. Can a class inherit an interface static method? Explain.
5. What happens when two interfaces provide the same default method signature?
6. What does `I.super.show()` mean inside an implementing class?
7. Define a functional interface. What does SAM stand for?
8. Can a functional interface contain default and static methods?
9. What is the purpose of `@FunctionalInterface`?
10. Explain `Consumer`, `Supplier`, `Predicate`, and `Function` in simple words.
11. What is a lambda expression? What kind of interface does it need?
12. What does the arrow `->` represent in a lambda expression?
13. What is a generic class, and why are generics useful?
14. What does `Box<String>` mean?
15. Why is `A reference = new B()` an upcasting example only if `B` is a subtype of `A`?
16. In an upcasting example, why might `reference.display()` fail even if the object is a `B`?
17. What is an anonymous class?
18. Does creating an anonymous class create an object? Explain.
19. State two differences between an anonymous class and a lambda expression.
20. Give one real situation in which a lambda is more convenient than an anonymous class.

### Code-tracing questions

**Q1. What does this print?**

```java
interface Logger {
    default void log() {
        System.out.println("Default log");
    }
}

class AppLogger implements Logger {
}

class TraceOne {
    public static void main(String[] args) {
        new AppLogger().log();
    }
}
```

**Q2. What does this print?**

```java
import java.util.function.Predicate;

class TraceTwo {
    public static void main(String[] args) {
        Predicate<Integer> check = n -> n % 2 == 0;
        System.out.println(check.test(8));
        System.out.println(check.test(9));
    }
}
```

**Q3. Is this upcasting valid? Why or why not?**

```java
class Animal { }
class Dog extends Animal { }

Animal pet = new Dog();
```

**Q4. Why does this not compile?**

```java
interface First {
    default void go() { }
}

interface Second {
    default void go() { }
}

class Both implements First, Second { }
```

**Q5. Identify the issue.**

```java
class A<T, U> {
    T value;
}
```

There is no compilation error in this declaration. The point to notice is that `U` is unused, so it may be unnecessary unless it will be used elsewhere in the class.

### Answers to code-tracing questions

- **Q1:** `Default log`
- **Q2:** `true` then `false`
- **Q3:** Yes. `Dog` extends `Animal`, so a `Dog` reference value can be stored in an `Animal` variable.
- **Q4:** Both interfaces define the same default method. `Both` must override `go()` and may call `First.super.go()` or `Second.super.go()`.
- **Q5:** It compiles, but `U` is not used. Remove it or use it meaningfully.

---

## 12. Rapid Revision Sheet

### Interface methods

```java
interface Tools {
    default void use() { }       // Use through an implementing object
    static void help() { }       // Call Tools.help()
}
```

### Default-method ambiguity

```java
class Combined implements First, Second {
    @Override
    public void go() {
        First.super.go(); // Explicitly select First's default implementation
    }
}
```

### Functional interface and lambda

```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

Calculator add = (a, b) -> a + b;
System.out.println(add.calculate(2, 3)); // 5
```

### Built-in functional interfaces

```text
Consumer<T>      : accept(T) -> void
Supplier<T>      : get() -> T
Predicate<T>     : test(T) -> boolean
Function<T, R>   : apply(T) -> R
```

### Generics

```java
class Box<T> {
    T value;
}

Box<String> text = new Box<>();
```

### Upcasting

```java
class Parent { }
class Child extends Parent { }

Parent reference = new Child();
```

### Anonymous class

```java
Runnable task = new Runnable() {
    @Override
    public void run() {
        System.out.println("Working");
    }
};
```

### Lambda version

```java
Runnable task = () -> System.out.println("Working");
```

### Final memory hooks

- **Default** = instance behavior provided by an interface.
- **Static interface method** = call through the interface name.
- **Ambiguity** = override and explicitly choose a default if needed.
- **Functional interface** = one abstract method.
- **Lambda** = concise functional-interface implementation.
- **Generic** = type parameter makes a class reusable with type checks.
- **Upcasting** = parent/interface reference to a child/implementing object.
- **Anonymous class** = unnamed class implementation whose object is created immediately.

---

## 13. Source Files Covered

These notes consolidate the concepts found in the uploaded archive:

| Source file | Concepts included |
|---|---|
| `notes.txt` | Interface methods, static-method rules, functional interfaces, generics, upcasting, anonymous classes, lambda expressions |
| `default_and_static_methods/Normal_Method.java` | Default methods, static methods, implementing classes, related static-method notes |
| `Solving_Ambiguity_problem/Ambiguity_Problem.java` | Conflict between default methods from two interfaces; `I.super` / `J.super` selection |
| `functional_interface/functional_interface.java` | Functional-interface definition and common categories |
| `lambda_expression/Lambda_Expression.java` | Custom functional interfaces, lambdas, `Predicate<Integer>` |
| `Generic_class/Generic_Class.java` | Generic class and type arguments |
| `upcasting/Upcasting.java` | Class references and the example that needed to be corrected to demonstrate actual upcasting |
| `Anonymous_class/Anonymous_Class.java` | Anonymous implementation of an interface |

Compiled `.class` files in the archive were not used as the basis for the explanations; the Java source and notes provide the learning material.

---

<div align="center">

### You do not need to memorize every line.
### Understand what each concept solves, then practise writing a small example yourself.

**End of notes**

</div>
