# Java OOPs & Modifiers — Study Notes

> Structured Java notes with definitions, examples, outputs, ASCII diagrams, and flowcharts.

## Table of Contents

- [1. What Is OOPs?](#1-what-is-oops)
- [2. The Four Pillars](#2-the-four-pillars)
  - [Encapsulation](#encapsulation)
    - [Example: `Person`](#example-person)
  - [Abstraction](#abstraction)
    - [Example: Abstract Class](#example-abstract-class)
  - [Polymorphism](#polymorphism)
    - [Method Overloading](#method-overloading)
    - [Method Overriding](#method-overriding)
  - [Inheritance](#inheritance)
- [3. Types of Inheritance](#3-types-of-inheritance)
  - [Single Inheritance](#single-inheritance)
  - [Multilevel Inheritance](#multilevel-inheritance)
  - [Hierarchical Inheritance](#hierarchical-inheritance)
  - [Multiple Inheritance](#multiple-inheritance)
  - [Hybrid Inheritance](#hybrid-inheritance)
- [4. Flowchart: Which Inheritance Structure Is It?](#4-flowchart-which-inheritance-structure-is-it)
- [5. Method Overriding and `@Override`](#5-method-overriding-and-override)
- [6. The Diamond Problem](#6-the-diamond-problem)
- [7. Key Terms](#7-key-terms)
- [8. Quick Revision](#8-quick-revision)
- [Java Modifiers](#java-modifiers)
  - [Package](#package)
  - [What Is a Modifier?](#what-is-a-modifier)
  - [Access Modifiers](#access-modifiers)
    - [Access Decision Flowchart](#access-decision-flowchart)
  - [Non-Access Modifiers](#non-access-modifiers)
    - [`static`](#static)
    - [`abstract`](#abstract)
    - [`final`](#final)
  - [Encapsulation: Using a Getter and Setter](#encapsulation-using-a-getter-and-setter)
  - [Example Based on Your Code](#example-based-on-your-code)
  - [`StackOverflowError`](#stackoverflowerror)
  - [Modifier Quick Revision](#modifier-quick-revision)

---

## 1. What Is OOPs?

> **Definition:** OOPs ( Object Oriented Programming system ) is a way of writing programs by organising code around classes and objects

- A **class** is a blueprint that defines fields and methods.
- An **object** is an instance of a class.
- A **field** stores data (state).
- A **method** defines behavior (an action).

Example: `Pen` is a class. `yellowPen` and `greenPen` are separate objects created from that class.

## 2. The Four Pillars

The four pillars of OOP are Encapsulation, Abstraction, Inheritance, and Polymorphism. The order below is a useful learning sequence; the pillars work together in real programs.

### Encapsulation

> **In simple words:** Wrapping data members and member functions in a single unit. So basically in encapsulation we keep data members ( fields/variables ) private and access/update them safely via public getters and setters.

**Additional point:** We can provide access modifier like 'public', 'private', 'protected' and 'default' to the properties of class ( data member and member function ).

**Common techniques:**

- Declare fields `private` when direct access should be restricted.
- Provide public getters to read values where needed.
- Provide public setters to update values, and validate input inside setters when appropriate.
- Use `this` to refer to the current object's properties when a parameter has the same name.

#### Example: `Person`

```java
class Person {
    private String firstName;
    private int age;

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setAge(int age) {
        if (age < 1) {
            throw new IllegalArgumentException("Age must be at least 1");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
```

**Usage:**

```java
Person p = new Person();
p.setFirstName("Roshan");
p.setAge(22);
System.out.println(p.getFirstName());
System.out.println(p.getAge());
```

**Output**

```text
Roshan
22
```

Encapsulation does not mean every field must have a getter and setter. Provide only the access that the class needs to expose.

```text
Code outside the class
        |
        | calls setAge(22) or getAge()
        v
+-----------------------------------+
| Person                            |
| private int age;                  |
|                                   |
| setAge(...)  -> validates input   |
| getAge()     -> returns the value |
+-----------------------------------+
```

### Abstraction

> **Definition:** Hiding unnecessary implemention from user and showing them only necessary information.

We can achieve abstraction using abstract class and interfaces.

**Abstract class:** abstract class achieve partial abstraction upto 100% (0-100%) because they can include both abstract method ( A method without a body ) and concrete method (a normal method with a body).

**Interface:** interface achieve full abstraction (100%, aside from 'default' and 'static' method introduced in java 8+)

#### Example: Abstract Class

```java
abstract class Payment {
    abstract void pay(double amount);

    void showReceiptMessage() {
        System.out.println("Payment processed");
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}
```

**Usage:**

```java
Payment payment = new CardPayment();
payment.pay(500.0);
payment.showReceiptMessage();
```

**Output**

```text
Paid by card: 500.0
Payment processed
```

The caller uses the `Payment` methods without needing to know all the internal steps of card processing. This is a simplified learning example, not a real payment implementation.

```text
Caller
  |
  | calls pay(500.0)
  v
Payment abstraction
  |
  | actual object is CardPayment
  v
CardPayment implementation
  |
  v
Performs its version of pay(...)
```

**Important:** An abstract class can contain both abstract methods and concrete methods. An interface can contain abstract methods and, in modern Java, `default`, `static`, and private methods too. Therefore, it is too broad to say that every interface always gives exactly “100% abstraction.”

### Polymorphism

> **Definition:** One entity can perform multiple task.

There are two types of polymorphism:

#### Method Overloading

1. Runtime Polymorphism: Method overloading is the example of Runtime Polymorphism. Method overloading: The method with the same name, but with the different number of parameter and different data type of parameter.

```java
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

**Usage:**

```java
Calculator calc = new Calculator();
System.out.println(calc.add(2, 3));
System.out.println(calc.add(2, 3, 4));
System.out.println(calc.add(2.5, 3.5));
```

**Output**

```text
5
9
6.0
```

The compiler chooses the matching overload based on the arguments and the method signatures.

#### Method Overriding

2. Compile Time polymorphism: Method Overriding is the example of Compile time polymorphism.

Method overriding: To achieve Method overriding we have to use inheritance ( Parent-Child relationship ) and child method should have the exact same method name, method type and same number of parameter as the parent class.

```java
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
```

**Usage:**

```java
Animal first = new Dog();
Animal second = new Cat();
first.sound();
second.sound();
```

**Output**

```text
Dog barks
Cat meows
```

Both variables have the declared type `Animal`, but each refers to a different actual object. At runtime, the corresponding overridden method runs.

```text
             Animal reference
                /       \
               v         v
          new Dog()   new Cat()
              |          |
              v          v
         Dog.sound()  Cat.sound()
          "Dog barks"  "Cat meows"
```

### Inheritance

> **Definition:** A mechanism where one class (child, subclass) acquires the properties ((data member and member function) OR (fields and behaviour)) of another class using the extends keyword.

**Advantage of using inheritance:** Promotes code reusability and establishes an "IS-A" relationship (e.g., a Student is a Person).

**Definition:** Inheritance lets a subclass inherit accessible fields and methods from a superclass. A class uses `extends` to inherit from another class.

**Definition 2:** **Inheritance** is an OOP feature in which a child class (also called a **subclass**) inherits accessible fields and methods from a parent class (also called a **superclass**).

**In simple words:** A child class can reuse and extend behaviour from a parent class.

```java
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}
```

**Usage:**

```java
Dog dog = new Dog();
dog.eat();  // Inherited method from Animal
dog.bark(); // Method declared in Dog
```

**Output**

```text
Animal is eating
Dog is barking
```

```text
+----------------------+
| Animal (Superclass)  |
| eat()                |
+----------------------+
           ^
           | extends
           |
+----------------------+
| Dog (Subclass)       |
| bark()               |
+----------------------+
```

This represents an **IS-A relationship**: a `Dog` is an `Animal`.

Java commonly teaches five inheritance structures: single, multilevel, hierarchical, multiple, and hybrid. Multiple inheritance through classes is not supported; classes can implement multiple interfaces.

**Important:** Constructors are not inherited. Also, private members are not directly accessible from a subclass. Inheritance does not mean every member of the parent can be used freely by the child.

## 3. Types of Inheritance

These five names are commonly taught when describing inheritance structures. Java supports some directly with classes and uses interfaces for structures requiring multiple parent types.

### Single Inheritance

One child class extends one parent class.

```text
A (Parent)
    |
    v
B (Child)
```

```java
class A { }

class B extends A { }
```

Java supports this using classes.

### Multilevel Inheritance

A class extends a class that already extends another class.

```text
A (Grandparent)
        |
        v
B (Parent)
        |
        v
C (Child)
```

```java
class A { }

class B extends A { }

class C extends B { }
```

`C` inherits accessible members from `B` and, through the chain, from `A`.

### Hierarchical Inheritance

Multiple child classes extend the same parent class.

```text
             A (Parent)
           /     |     \
          v      v      v
         B       C       D
       (Child) (Child) (Child)
```

```java
class A { }

class B extends A { }

class C extends A { }

class D extends A { }
```

Java supports this using classes.

### Multiple Inheritance

Multiple inheritance means that one child type inherits from more than one parent type.

```text
A (Parent 1)       B (Parent 2)
       \             /
        \           /
         v         v
           C (Child)
```

**Java does not allow a class to extend two or more classes.** However, a class can implement multiple interfaces:

```java
interface Printable {
    void print();
}

interface Saveable {
    void save();
}

class Document implements Printable, Saveable {
    @Override
    public void print() {
        System.out.println("Printing document");
    }

    @Override
    public void save() {
        System.out.println("Saving document");
    }
}
```

### Hybrid Inheritance

**Hybrid inheritance** is a combination of two or more inheritance structures.

A structure that would require a class to inherit from multiple classes cannot be written that way in Java. Related designs can be built with interfaces.

```text
             +----------------+
             |   Interface I  |
             +----------------+
                  ^       ^
                  |       |
          +-------+       +-------+
          |                       |
  +---------------+       +---------------+
  | Interface J   |       | Interface K   |
  +---------------+       +---------------+
          ^                       ^
          |                       |
          +-----------+-----------+
                      |
                      v
               +-------------+
               | Class D     |
               | implements  |
               | J and K     |
               +-------------+
```

The exact structure depends on the design. The key point is that Java interfaces can support multiple type inheritance without allowing a class to extend multiple classes.

## 4. Flowchart: Which Inheritance Structure Is It?

```mermaid
flowchart TD
    A[Start: inspect parent-child relationships] --> B{How many direct parent classes?}
    B -->|One| C{Does the chain have more than one level?}
    C -->|No| D[Single inheritance]
    C -->|Yes| E[Multilevel inheritance]
    B -->|One parent has several children| F[Hierarchical inheritance]
    B -->|A child needs multiple parent types| G[Java: use interfaces for multiple type inheritance]
    G --> H[May form a hybrid structure]
```

## 5. Method Overriding and `@Override`

**Method overriding** occurs when a subclass supplies its own implementation of an inherited instance method with a compatible signature.

```java
class Parent {
    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child");
    }
}
```

- `@Override` is written above the method in `Child`, not above the original `show()` method in `Parent`.
- If `@Override` is placed on a method that does not actually override or implement an applicable method, the compiler reports an error.
- Overriding is related to **runtime polymorphism** because the implementation selected for an overridden instance method depends on the actual object.

## 6. The Diamond Problem

The **diamond problem** describes ambiguity that can arise when a type could inherit the same method implementation through multiple paths.

```text
          A
         / \
        B   C
         \ /
          D
```

Java avoids the classic multiple-class inheritance version because a class cannot extend both `B` and `C`. Interfaces can still create a default-method conflict. When a class inherits conflicting interface `default` methods, it must resolve the conflict, usually by overriding the method.

## 7. Key Terms

| Term | Meaning |
|---|---|
| `extends` | Declares class inheritance |
| `implements` | Declares that a class implements one or more interfaces |
| Superclass / parent class | The class being inherited from |
| Subclass / child class | The class that extends another class |
| Method overriding | A subclass provides its own implementation of an inherited method |
| `@Override` | An annotation that asks the compiler to verify overriding/implementation |
| IS-A relationship | A relationship such as “a Dog is an Animal” |

## 8. Quick Revision

- **Single:** one parent class, one child class.
- **Multilevel:** inheritance continues through a chain.
- **Hierarchical:** several child classes share one parent.
- **Multiple:** Java disallows multiple parent classes, but a class can implement multiple interfaces.
- **Hybrid:** a combination of structures; interfaces can be used to model combinations that classes alone cannot express.
- **Method overriding:** a subclass changes an inherited method's implementation.

---

## Java Modifiers

> **Goal:** Understand packages, access modifiers, non-access modifiers, getters/setters, and a common cause of `StackOverflowError`.

### Package

A **package** groups related classes, interfaces, and other Java types. It helps organise code and avoid naming conflicts.

```java
package oops;
```

The statement above places the class in the `oops` package. The package declaration, when used, appears at the beginning of the source file.

### What Is a Modifier?

A **modifier** changes the accessibility or behaviour of a class, field, method, or constructor.

```text
                         MODIFIERS
                             |
                +------------+------------+
                |                         |
         ACCESS MODIFIERS          NON-ACCESS MODIFIERS
                |                         |
       public, protected,          static, final, abstract,
       private, package-private    and other Java modifiers
```

### Access Modifiers

Access modifiers control **where a class member can be accessed**.

| Access level | Same class | Same package | Subclass in another package | Unrelated class in another package |
|---|---:|---:|---:|---:|
| `public` | Yes | Yes | Yes, if the declaring type is accessible | Yes, if the declaring type is accessible |
| `protected` | Yes | Yes | Yes, subject to Java's protected-access rules | No |
| Package-private (no modifier) | Yes | Yes | No, unless it is also in the same package | No |
| `private` | Yes | No | No | No |

**Important notes:**

- `public` does not automatically make an inaccessible class accessible. The declaring class must also be accessible.
- `private` members are accessible only within the class that declares them.
- `protected` members are accessible within the same package and, under specific rules, by subclasses in other packages.
- **Package-private** is the name for the access level used when no access modifier is written. `default` is not a keyword for this access level.
- A top-level class can be `public` or package-private. It cannot be declared `private` or `protected`.

#### Access Decision Flowchart

```mermaid
flowchart TD
    A[Need to access a member?] --> B{Where is the code?}
    B -->|Inside the declaring class| C[private and other access levels may be usable]
    B -->|Inside the same package| D[public, protected, and package-private are usable]
    B -->|Subclass in another package| E{Is the member protected or public?}
    E -->|Yes| F[Check Java protected-access rules]
    E -->|No| G[Not accessible directly]
    B -->|Unrelated class in another package| H{Is the member public?}
    H -->|Yes| I[Also check whether the declaring class is accessible]
    H -->|No| G
```

### Non-Access Modifiers

Non-access modifiers change the behaviour or meaning of a class or member rather than simply deciding who may access it.

#### `static`

A `static` field or method belongs to the **class**, not to each individual object.

```java
class Counter {
    static int total = 0; // Shared by all Counter objects
    int value = 0;        // Each object has its own value
}
```

Access static members through the class name when practical:

```java
Counter.total = 5;
System.out.println(Counter.total);
```

A static method has no current object. Therefore, it cannot directly use instance fields or instance methods, and it cannot use `this` or `super` directly. It can access instance members through an object reference.

```text
Counter class
+---------------------------+
| static total = 5          |  <-- one class-level field
+---------------------------+
       /             \
  Counter object 1  Counter object 2
  value = 10        value = 20
  (own field)       (own field)
```

#### `abstract`

- An **abstract class** cannot be instantiated directly.
- An **abstract method** has a declaration but no method body.
- A concrete subclass must implement inherited abstract methods. An abstract subclass may leave them unimplemented.

```java
abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

#### `final`

The meaning of `final` depends on what it modifies.

| Use | Meaning |
|---|---|
| `final` variable | Can be assigned only once |
| `final` method | Cannot be overridden in a subclass |
| `final` class | Cannot be extended |

For an object reference, `final` prevents the reference from being reassigned. It does **not** automatically make the object itself immutable.

```java
final int MAX_RETRIES = 3;
// MAX_RETRIES = 4; // Compilation error
```

### Encapsulation: Using a Getter and Setter

**Encapsulation** means keeping data and the methods that work with it together in a class, while controlling access to the data. A common approach is to make fields `private` and provide public methods where access is needed.

```java
class PrivateDemo {
    private static int b = 30;

    public static int getB() {
        return b;
    }

    public static void setB(int newValue) {
        b = newValue;
    }
}
```

**Usage:**

```java
PrivateDemo.setB(40);              // Update through the setter
System.out.println(PrivateDemo.getB()); // Read through the getter
```

```text
Caller
  |
  | setB(40) / getB()
  v
+--------------------------------+
|          PrivateDemo           |
|  private static int b           |
|              ^                 |
|      controlled access          |
+--------------------------------+
```

A setter can validate data before changing a field. Getters and setters are useful tools for encapsulation, but not every field must always have both.

### Example Based on Your Code

```java
package oops;

public class Modifier {
    public static void main(String[] args) {
        PublicDemo.a = 20;
        System.out.println(PublicDemo.a);
        // PrivateDemo.b = 30; // Compilation error: b is private
        PrivateDemo.setB(30);
        System.out.println(PrivateDemo.getB());
    }
}

class PublicDemo {
    public static int a = 10;
}

class PrivateDemo {
    private static int b = 30;

    public static int getB() {
        return b;
    }

    public static void setB(int b) {
        PrivateDemo.b = b;
    }
}
```

**Output**

```text
20
30
```

`PublicDemo.a` is a `public static` field, so the example accesses it through the class name. `PrivateDemo.b` is private, so `Modifier` must use the public getter/setter methods instead of accessing `b` directly.

> **Note:** `PublicDemo` and `PrivateDemo` have no class-level access modifier, so they are package-private. Their `public` members do not make those classes themselves accessible from every package.

### `StackOverflowError`

A `StackOverflowError` can occur when a thread's call stack runs out of space. A common cause is recursion that continues without reaching a proper **base case**.

```java
static void repeatForever() {
    repeatForever(); // No stopping condition
}
```

This example illustrates the problem; do not run it as a normal application test. Recursion is not automatically wrong. A recursive method should have a base case that stops further recursive calls.

### Modifier Quick Revision

- A **package** organises related Java types.
- **Access modifiers** control where classes and members can be used.
- **Non-access modifiers** such as `static`, `abstract`, and `final` change behaviour or meaning.
- **Encapsulation** helps protect data by controlling access through class methods.
- A `StackOverflowError` can occur when the call stack is exhausted, often because of unbounded recursion.
