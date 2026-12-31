# Java OOP — Complete Study Guide

**A single, comprehensive Markdown reference for Java Object-Oriented Programming (OOP)**

This guide combines the notes from the three Java examples (`fourPillars`, `Inheritance`, and `Modifier`) with the additional `java-oop-notes-v3(1).md` attachment. It uses simple English while keeping the correct Java/OOP terminology. It includes flowcharts, ASCII diagrams, Java examples, outputs, corrections, and revision notes.

> **Recommended study order:** Start with the foundations and four OOP pillars, continue to inheritance, then study modifiers and access control. Finish with the attached `classPractice` example and the quick-revision sections.

---

## Master table of contents

- [How to read these notes](#how-to-read-these-notes)
- [OOP and Java foundations](#oop-and-java-foundations)
- [Concept map: how the topics connect](#concept-map-how-the-topics-connect)
- [Part I: The four pillars of OOP](#part-i-the-four-pillars-of-oop)
- [Part II: Inheritance](#part-ii-inheritance)
- [Part III: Modifiers, access control, and encapsulation](#part-iii-modifiers-access-control-and-encapsulation)
- [Part IV: Additional notes from the attached Markdown file](#part-iv-additional-notes-from-the-attached-markdown-file)
- [Appendix A: Complete practice program from the attachment](#appendix-a-complete-practice-program-from-the-attachment)
- [Appendix B: Quick revision tables](#appendix-b-quick-revision-tables)

---

## How to read these notes

1. Read the definition in simple English.
2. Follow the ASCII diagram or flowchart to understand the relationship.
3. Read the Java example and predict the output before viewing it.
4. Pay attention to the **Important** notes. They clarify common mistakes in beginner comments.
5. Practise changing the example yourself in a Java project.

## OOP and Java foundations

### What is Object-Oriented Programming (OOP)?

**Object-Oriented Programming (OOP)** is a way to organise a program around classes and objects. A class describes the data and actions that its objects can have.

| Term | Simple meaning | Example |
|---|---|---|
| Class | A blueprint that defines fields and methods | `Pen` |
| Object | An instance of a class | `yellowPen` |
| Field / data member | A variable declared in a class | `penColor` |
| Method / member function | A function declared in a class | `write()` |
| State | The current data stored in an object | A pen's colour and ink colour |
| Behaviour | What an object can do | A pen can `write()` |
| Constructor | A special member used when an object is created | `new Pen()` calls a constructor |

```text
                     CLASS: Pen
              +-----------------------+
              | Fields / data         |
              |   penColor             |
              |   inkColor             |
              |                       |
              | Method / behaviour    |
              |   write()              |
              +-----------------------+
                       /      \
                      /        \
                     v          v
          +----------------+  +----------------+
          | yellowPen      |  | greenPen       |
          | penColor=yellow|  | penColor=green |
          | inkColor=yellow|  | inkColor=green |
          +----------------+  +----------------+
             Object 1             Object 2
```

### Example: two objects created from one class

```java
class Pen {
    String penColor;
    String inkColor;

    void write() {
        System.out.println(
            "I am writing with " + penColor
            + " pen and ink color is " + inkColor
        );
    }
}

class PenDemo {
    public static void main(String[] args) {
        Pen yellowPen = new Pen();
        yellowPen.penColor = "yellow & white";
        yellowPen.inkColor = "yellow";
        yellowPen.write();

        Pen greenPen = new Pen();
        greenPen.penColor = "green & white";
        greenPen.inkColor = "green";
        greenPen.write();
    }
}
```

Output:

```text
I am writing with yellow & white pen and ink color is yellow
I am writing with green & white pen and ink color is green
```

The two objects are created from the same class, but each object has its own instance-field values. Changing `yellowPen.penColor` does not change `greenPen.penColor`.

### What happens when fields are not initialized?

Java gives fields default values if no value is assigned to them. For reference types such as `String`, the default is `null`. For numeric primitive types such as `int`, the default is `0`; for `boolean`, it is `false`; and for `char`, it is the null character (`'\u0000'`). Local variables inside a method do not receive these automatic default values and must be assigned before use.

For example, calling `write()` immediately after `new Pen()` prints `null` for both string fields because they have not been assigned yet:

```text
I am writing with null pen and ink color is null
```

### `this` keyword

`this` refers to the **current object**. It is often used when a method parameter has the same name as an instance field.

```java
class Person {
    private String firstName;

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}
```

Here, `this.firstName` means the object's field, while `firstName` by itself means the method parameter.

```text
setFirstName("Roshan")
          |
          v
+----------------------------------+
| Current Person object             |
| this.firstName = "Roshan"         |
+----------------------------------+
```

**Important:** `this` refers to the current **object**, not just the class. A static method has no current object, so it cannot use `this` directly.

---

## Concept map: how the topics connect

```mermaid
flowchart TD
    A[Java program] --> B[Classes and objects]
    B --> C[Fields and methods]
    C --> D[OOP principles]
    D --> E[Encapsulation]
    D --> F[Abstraction]
    D --> G[Inheritance]
    D --> H[Polymorphism]
    E --> I[Data hiding, getters, setters]
    F --> J[Abstract classes and interfaces]
    G --> K[extends and implements]
    G --> L[Method overriding]
    H --> M[Overloading and overriding]
    I --> N[Access modifiers]
    N --> O[public, protected, package-private, private]
    O --> P[Other modifier topics]
    P --> Q[static, abstract, final]
```

```text
                         JAVA OOP
                            |
               +------------+------------+
               |                         |
          CLASSES / OBJECTS           MODIFIERS
               |                         |
               v                         v
      Fields + Methods          Access / Behaviour
               |
               v
        FOUR OOP PILLARS
   +-----------+-----------+-----------+-----------+
   |           |           |           |           |
   v           v           v           v           v
Encapsulation Abstraction Inheritance Polymorphism
   |           |           |           |
   v           v           v           v
Data hiding  Interfaces  Reuse with  Overloading /
Getters      Abstract    extends     Overriding
Setters      classes
```

---


# Part I: The Four Pillars of OOP

> **Goal:** Learn the four pillars of Object-Oriented Programming (OOP) in a sensible order, using simple definitions, Java examples, flowcharts, and ASCII diagrams.

### 1. What is OOP?

**Object-Oriented Programming (OOP)** is a way of writing programs by organising code around **classes** and **objects**.

- A **class** is a blueprint that defines fields and methods.
- An **object** is an instance of a class.
- A **field** stores data (state).
- A **method** defines behaviour (an action).

Example: `Pen` is a class. `yellowPen` and `greenPen` are separate objects created from that class.

```text
                Class: Pen
        +-------------------------+
        | Fields:                 |
        |   penColor              |
        |   inkColor              |
        |                         |
        | Method:                 |
        |   write()               |
        +-------------------------+
                /         \
               /           \
              v             v
      Object: yellowPen  Object: greenPen
      penColor=yellow    penColor=green
      inkColor=yellow    inkColor=green
```

### 2. The four pillars

The **four pillars of OOP** are **Encapsulation, Abstraction, Inheritance, and Polymorphism**. The order below is a useful learning sequence; the pillars work together in real programs.

```mermaid
flowchart TD
    A[Object-Oriented Programming] --> B[Encapsulation]
    A --> C[Abstraction]
    A --> D[Inheritance]
    A --> E[Polymorphism]
    B --> F[Control access to data]
    C --> G[Show what is needed; hide implementation details]
    D --> H[Reuse and extend a class]
    E --> I[One interface or method name; different behaviours]
```

```text
                  FOUR PILLARS OF OOP
                           |
        +------------------+------------------+
        |                  |                  |
        v                  v                  v
  Encapsulation       Abstraction        Inheritance
  Protect/control     Hide internal       Reuse and extend
  access to data      implementation      an existing class
        |
        +--------------------------------------+
                                               v
                                         Polymorphism
                                      Different behaviours
                                      through a common type
```

### 3. Pillar 1 — Encapsulation

**Definition:** Encapsulation means keeping data and the methods that use that data together in a class, while controlling access to the data.

**In simple words:** Protect an object's data and allow it to be read or changed through methods you choose.

Common techniques:

- Declare fields `private` when direct access should be restricted.
- Provide public getters to read values where needed.
- Provide public setters to update values, and validate input inside setters when appropriate.
- Use `this` to refer to the current object's fields when a parameter has the same name.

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

Usage:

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

### 4. Pillar 2 — Abstraction

**Definition:** Abstraction means showing the essential features of an object while hiding unnecessary implementation details.

**In simple words:** Show the user what an object can do without requiring the user to know every internal step.

Java supports abstraction through **abstract classes** and **interfaces**.

#### Example: abstract class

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

Usage:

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

### 5. Pillar 3 — Inheritance

**Definition:** Inheritance lets a subclass inherit accessible fields and methods from a superclass. A class uses `extends` to inherit from another class.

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

Usage:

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

Java commonly teaches five inheritance structures: single, multilevel, hierarchical, multiple, and hybrid. Multiple inheritance through classes is not supported; classes can implement multiple interfaces. See Part II: Inheritance above for diagrams and details of all five structures.

### 6. Pillar 4 — Polymorphism

**Definition:** Polymorphism means “many forms.” The same method name or common parent type can be used with different behaviours, depending on the context or actual object.

The two commonly taught types are **compile-time polymorphism** and **runtime polymorphism**.

#### 6.1 Compile-time polymorphism — method overloading

**Method overloading** means having multiple methods with the same name but different parameter lists. The difference can be the number, types, or order of parameter types. Changing only the return type is not enough.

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

Usage:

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

#### 6.2 Runtime polymorphism — method overriding

**Method overriding** means a subclass provides its own implementation of an inherited instance method with a compatible signature.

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

Usage:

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

### 7. Flowchart: how the four pillars help a program

```mermaid
flowchart TD
    A[Design a class and its objects] --> B[Encapsulation: control access to data]
    B --> C[Abstraction: expose essential operations]
    C --> D{Can a new class reuse an existing type?}
    D -->|Yes| E[Inheritance: extend the parent type]
    D -->|No| F[Use a suitable independent class or interface]
    E --> G[Polymorphism: allow suitable implementations to vary]
    F --> G
    G --> H[Program with organised, reusable behaviour]
```

The pillars are related but are not mandatory steps that every class must use. A small class might use encapsulation without inheritance, for example.

### 8. Your `Pen` example: class and objects

Your `Pen` example is useful for understanding a **class**, **objects**, **instance fields**, and **instance methods**. By itself, it does not fully demonstrate encapsulation because `penColor` and `inkColor` are not private.

```java
class Pen {
    String penColor;
    String inkColor;

    void write() {
        System.out.println(
            "I am writing with " + penColor
            + " pen and ink color is " + inkColor
        );
    }
}
```

Usage:

```java
Pen yellowPen = new Pen();
yellowPen.penColor = "yellow & white";
yellowPen.inkColor = "yellow";
yellowPen.write();

Pen greenPen = new Pen();
greenPen.penColor = "green & white";
greenPen.inkColor = "green";
greenPen.write();
```

**Output**

```text
I am writing with yellow & white pen and ink color is yellow
I am writing with green & white pen and ink color is green
```

The two objects have separate instance-field values. Changing `yellowPen.penColor` does not change `greenPen.penColor`.

### 9. Revision table

| Pillar | Main idea | Java feature commonly used | Example question |
|---|---|---|---|
| Encapsulation | Control access to data | `private`, methods, validation | How can a class protect its fields? |
| Abstraction | Expose essential operations; hide implementation details | `abstract` class, `interface` | How can a caller use an operation without knowing its internal steps? |
| Inheritance | Reuse and extend an existing type | `extends`, `implements` | How can `Dog` reuse `Animal` behaviour? |
| Polymorphism | Different implementations through a common method or type | Overloading and overriding | Why can `sound()` behave differently for `Dog` and `Cat`? |

### 10. Suggested study order

1. Learn **class**, **object**, **field**, **method**, and constructors.
2. Learn **encapsulation** with `private`, getters, setters, and validation.
3. Learn **abstraction** with abstract classes and interfaces.
4. Learn **inheritance** with `extends` and `implements`.
5. Learn **polymorphism** with method overloading and method overriding.
6. Practise combining the four pillars in one small project.

---

# Part II: Inheritance

> **Goal:** Understand inheritance, the five commonly taught inheritance structures, method overriding, and the diamond problem in Java.

### 1. What is inheritance?

**Inheritance** is an OOP feature in which a child class (also called a **subclass**) inherits accessible fields and methods from a parent class (also called a **superclass**).

In Java, a class inherits from another class using `extends`.

```text
Parent class (Superclass)
        |
        | extends
        v
Child class (Subclass)
```

Inheritance supports **code reusability** and can represent an **IS-A relationship**. For example, `Dog` is an `Animal`.

### 2. Your example: single inheritance

```java
package oops;

public class Inheritance {
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
}

class A {
    int a;
    int b;

    void show() {
        System.out.println("Class A");
    }
}

class B extends A {
    int c;
    int d;

    @Override
    void show() {
        System.out.println("Class B");
    }
}
```

**Output**

```text
Class B
```

#### What happens step by step?

1. `B extends A` declares that `B` inherits from `A`.
2. `B` gets access to the inherited fields `a`, `b` and the accessible method `show()`.
3. `B` declares its own `show()` method with the same signature.
4. This is **method overriding**. `@Override` asks the compiler to check that the method really overrides an inherited method.
5. `new B()` creates a `B` object. Calling `b.show()` runs `B`'s implementation, so it prints `Class B`.

```text
              +-----------------------+
              |       Class A         |
              |  int a, int b         |
              |  show()               |
              +-----------------------+
                         ^
                         | extends
                         |
              +-----------------------+
              |       Class B         |
              |  int c, int d         |
              |  overrides show()     |
              +-----------------------+
                         |
                         v
                 b.show() call
                         |
                         v
                   "Class B"
```

**Important:** Constructors are not inherited. Also, private members are not directly accessible from a subclass. Inheritance does not mean every member of the parent can be used freely by the child.

### 3. Types of inheritance

These five names are commonly taught when describing inheritance structures. Java supports some directly with classes and uses interfaces for structures requiring multiple parent types.

#### 3.1 Single inheritance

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

#### 3.2 Multilevel inheritance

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

#### 3.3 Hierarchical inheritance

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

#### 3.4 Multiple inheritance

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

#### 3.5 Hybrid inheritance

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

### 4. Flowchart: which inheritance structure is it?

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

### 5. Method overriding and `@Override`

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

### 6. The diamond problem

The **diamond problem** describes ambiguity that can arise when a type could inherit the same method implementation through multiple paths.

```text
          A
         / \
        B   C
         \ /
          D
```

Java avoids the classic multiple-class inheritance version because a class cannot extend both `B` and `C`. Interfaces can still create a default-method conflict. When a class inherits conflicting interface `default` methods, it must resolve the conflict, usually by overriding the method.

### 7. Key terms

| Term | Meaning |
|---|---|
| `extends` | Declares class inheritance |
| `implements` | Declares that a class implements one or more interfaces |
| Superclass / parent class | The class being inherited from |
| Subclass / child class | The class that extends another class |
| Method overriding | A subclass provides its own implementation of an inherited method |
| `@Override` | An annotation that asks the compiler to verify overriding/implementation |
| IS-A relationship | A relationship such as “a Dog is an Animal” |

### 8. Quick revision

- **Single:** one parent class, one child class.
- **Multilevel:** inheritance continues through a chain.
- **Hierarchical:** several child classes share one parent.
- **Multiple:** Java disallows multiple parent classes, but a class can implement multiple interfaces.
- **Hybrid:** a combination of structures; interfaces can be used to model combinations that classes alone cannot express.
- **Method overriding:** a subclass changes an inherited method's implementation.

---

# Part III: Modifiers, Access Control, and Encapsulation

> **Goal:** Understand packages, access modifiers, non-access modifiers, getters/setters, and a common cause of `StackOverflowError`.

### 1. Package

A **package** groups related classes, interfaces, and other Java types. It helps organise code and avoid naming conflicts.

```java
package oops;
```

The statement above places the class in the `oops` package. The package declaration, when used, appears at the beginning of the source file.

### 2. What is a modifier?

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

### 3. Access modifiers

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

#### Access decision flowchart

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

### 4. Non-access modifiers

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

### 5. Encapsulation: using a getter and setter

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

Usage:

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

### 6. Example based on your code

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

### 7. `StackOverflowError`

A `StackOverflowError` can occur when a thread's call stack runs out of space. A common cause is recursion that continues without reaching a proper **base case**.

```java
static void repeatForever() {
    repeatForever(); // No stopping condition
}
```

This example illustrates the problem; do not run it as a normal application test. Recursion is not automatically wrong. A recursive method should have a base case that stops further recursive calls.

### 8. Quick revision

- A **package** organises related Java types.
- **Access modifiers** control where classes and members can be used.
- **Non-access modifiers** such as `static`, `abstract`, and `final` change behaviour or meaning.
- **Encapsulation** helps protect data by controlling access through class methods.
- A `StackOverflowError` can occur when the call stack is exhausted, often because of unbounded recursion.

---

# Part IV: Additional Notes from the Attached Markdown File

This part keeps the extra explanations and code details from the uploaded `java-oop-notes-v3(1).md`. Some of the general concepts are explained in Parts I–III; this part highlights the attachment's original points and includes its practice program in a standalone code block.

## Four pillars: original note ideas and clarifications

### 1. Encapsulation

The original note describes encapsulation as wrapping data members and member functions in a single unit (a class). It also points out that access modifiers can be used on class members and that `this` refers to the current class's data members.

**Clarifications:**

- In Java, the common wording is that encapsulation bundles data and methods in a class while controlling access to the data.
- Java has four member access levels: `public`, `protected`, package-private (no modifier), and `private`.
- `this` means the current object. It is commonly used to distinguish an instance field from a parameter with the same name.
- Data hiding is commonly implemented by making fields `private` and exposing controlled access through methods such as getters and setters. A setter can validate data before assigning it.

### 2. Abstraction

The original note describes abstraction as hiding unnecessary implementation processes and showing the information or operations needed by the user. Java supports abstraction through abstract classes and interfaces.

**Clarifications:**

- An abstract class may contain abstract methods (without bodies) and concrete methods (with bodies). Beginner materials often call this **partial abstraction**.
- Interfaces are often introduced as a way to specify a contract independently from implementation. Modern Java interfaces can also contain `default`, `static`, and private methods, so the statement that interfaces always provide exactly 100% abstraction is a simplified teaching convention rather than a complete rule for every modern Java interface.

### 3. Polymorphism

The original note says that one entity can perform multiple tasks. It distinguishes compile-time polymorphism (method overloading) and runtime polymorphism (method overriding).

**Method overloading:**

- Methods share a name but have different parameter lists.
- Overloads may differ by number of parameters, parameter data types, or the order of parameter data types.
- Changing only the return type does not create a valid overload.

```java
class DisplayDemo {
    void display(String value, int count) { }
    void display(int count, String value) { }
}
```

The two methods above are overloaded because the parameter type order differs.

**Method overriding:**

- A subclass provides a specific implementation of an inherited instance method.
- It uses the same method name and a compatible parameter list and must satisfy Java's return-type and access rules.
- `@Override` asks the compiler to verify that the method actually overrides or implements a method.

### 4. Inheritance

The attached note added a missing definition: inheritance is a mechanism through which a child class (subclass) acquires accessible fields and methods from a parent class (superclass) using `extends`. It promotes code reusability and represents an **IS-A** relationship, such as `Student` is a `Person`.

### Additional notes about `static`

The attached note explains that a static property can be accessed without creating an object and that static data is shared across all instances. For example, `static int a;` belongs to the class rather than an individual object.

```text
+--------------------------------+
| Class: Counter                  |
| static int total  (shared)      |
+--------------------------------+
           /             \
          v               v
+----------------+  +----------------+
| Object 1       |  | Object 2       |
| int value = 10 |  | int value = 20 |
+----------------+  +----------------+

The instance field value belongs to each object.
The static field total belongs to the class and is shared.
```

A static method cannot directly access instance fields or instance methods because it does not have a current object. It also cannot use `this` or `super` directly. It can access instance members through an object reference.

### `StackOverflowError`

The original comment says that `StackOverflowError` happens when the same function repeatedly calls itself. A more precise explanation is that `StackOverflowError` can occur when a thread's call stack runs out of space. Unbounded recursion is a common cause, whether the calls are direct or happen through multiple methods.

```text
repeat() --> repeat() --> repeat() --> repeat() --> ...
    (No base case / no stopping condition)

Eventually, the thread's call stack may be exhausted.
```

```java
static void repeatForever() {
    repeatForever(); // Demonstration only: no base case
}
```

Do not run the method above as a normal test. Recursion is valid when it has an appropriate base case and the call depth is manageable.

## Note about `main()`

For compatibility with the conventional Java launcher and older Java versions, use:

```java
public static void main(String[] args) {
    // Program starts here
}
```

The earlier `static void main(String[] args)` form is not the conventional entry-point signature for broad compatibility. Some newer Java versions support additional launchable `main` forms, but `public static void main(String[] args)` is the clearest choice for beginner notes.

---

# Appendix A: Complete Practice Program from the Attachment

The following is a reformatted version of the `classPractice` program included in the uploaded Markdown file. It demonstrates object creation, default field values, and encapsulation through getters and setters. The age-handling behaviour is retained from that attachment so its original example remains understandable.

> **Compile note:** Save this source as `classPractice.java` inside a folder matching the `classPractice` package, or change the package declaration to match your project. Java convention is to capitalise class names (`ClassPractice`), but the original class name is retained here to match the attachment.

```java
package classPractice;

/**
 * Main driver class demonstrating object creation, default field values,
 * and encapsulation through getters and setters.
 */
public class classPractice {

    public static void main(String[] args) {

        // ==========================================
        // 1. OBJECT CREATION AND DEFAULT VALUES (Pen)
        // ==========================================
        Pen yellowPen = new Pen();

        // These String fields have not been assigned values yet.
        // Their default value is null, so the output contains "null".
        yellowPen.write();

        // Assign values to the instance variables.
        yellowPen.penColor = "yellow & white";
        yellowPen.inkColor = "yellow";
        // yellowPen.write(); // Uncomment to print the assigned values.

        Pen greenPen = new Pen();
        greenPen.penColor = "green & white";
        greenPen.inkColor = "green";
        // greenPen.write(); // Uncomment to print the assigned values.

        // ==========================================
        // 2. ENCAPSULATION EXAMPLE (Person)
        // ==========================================
        Person p = new Person();

        // Set private fields through public setter methods.
        p.setFirstName("Roshan");
        p.setLastName("Rai");
        p.setGender('M');
        p.setAge(22);
        p.setAddress("Borivali [W]");

        // Read private fields through public getter methods.
        System.out.println(p.getFirstName());
        System.out.println(p.getLastName());
        System.out.println(p.getGender());
        System.out.println(p.getAge());
        System.out.println(p.getAddress());
    }
}

/** Represents a pen with basic attributes and behaviour. */
class Pen {
    String penColor;
    String inkColor;

    void write() {
        System.out.println(
            "I am writing with " + penColor
            + " pen and ink Color is " + inkColor
        );
    }
}

/**
 * Demonstrates encapsulation by keeping most data fields private
 * and exposing access through getter and setter methods.
 */
class Person {
    // Private data members: this is data hiding.
    private String fName;
    private String lastName;
    private char gender;
    private int age;
    private String address;

    // This field is package-private because it has no access modifier.
    String data;

    // Setters
    public void setFirstName(String firstName) {
        this.fName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Getters
    public String getFirstName() {
        return fName;
    }

    public String getLastName() {
        return lastName;
    }

    public char getGender() {
        return gender;
    }

    public int getAge() {
        // This behaviour is retained from the attached example:
        // invalid age is reported and the method returns 1.
        if (age < 1) {
            System.out.println("Invalid age");
            return 1;
        }
        return age;
    }

    public String getAddress() {
        return address;
    }
}
```

### Expected output from the attached program

```text
I am writing with null pen and ink Color is null
Roshan
Rai
M
22
Borivali [W]
```

The `Pen` object's fields default to `null` until values are assigned. The program only calls `yellowPen.write()` before assignment; the later `write()` calls remain commented out in the attachment.

### Important improvement for age validation

The attached code assigns any value in `setAge()` and checks the value later in `getAge()`. A more usual design is to validate when setting the value, so invalid data is rejected immediately. For example:

```java
public void setAge(int age) {
    if (age < 1) {
        throw new IllegalArgumentException("Age must be at least 1");
    }
    this.age = age;
}

public int getAge() {
    return age;
}
```

This is an improvement option, not a change to the retained attached example above.

---

# Appendix B: Quick Revision Tables

## Four pillars of OOP

| Pillar | Main idea | Common Java tools | Simple memory cue |
|---|---|---|---|
| Encapsulation | Bundle data and methods; control access to data | `private`, getters, setters, validation, `this` | Protect data |
| Abstraction | Show essential operations and hide implementation details | `abstract` classes, interfaces | Show what; hide how |
| Inheritance | Reuse and extend an existing type | `extends`, `implements` | Child gets accessible behaviour |
| Polymorphism | Use a common method/type with different behaviour | Overloading, overriding | Many forms |

## Five commonly taught inheritance structures

| Structure | Diagram | Java support |
|---|---|---|
| Single | `A -> B` | Supported with classes |
| Multilevel | `A -> B -> C` | Supported with classes |
| Hierarchical | `A -> B, C, D` | Supported with classes |
| Multiple | `A, B -> C` | Not supported by extending multiple classes; interfaces can be implemented together |
| Hybrid | Combination of structures | Can be modelled using interfaces where multiple type inheritance is needed |

## Access modifiers

| Access modifier | Same class | Same package | Subclass in another package | Unrelated class in another package |
|---|---:|---:|---:|---:|
| `public` | Yes | Yes | Yes, if the declaring type is accessible | Yes, if the declaring type is accessible |
| `protected` | Yes | Yes | Yes, subject to protected-access rules | No |
| Package-private (no modifier) | Yes | Yes | No, unless also in same package | No |
| `private` | Yes | No | No | No |

## Non-access modifiers covered in these notes

| Modifier | Meaning |
|---|---|
| `static` | Member belongs to the class rather than each individual object |
| `abstract` | Class cannot be instantiated directly; abstract method has no body |
| `final` on a variable | Variable can be assigned only once |
| `final` on a method | Method cannot be overridden |
| `final` on a class | Class cannot be extended |

## Essential terms

| Term | Meaning |
|---|---|
| Package | Groups related Java types |
| Class | Blueprint defining fields and methods |
| Object | Instance of a class |
| Field | Variable declared in a class |
| Method | Defines behaviour/action |
| `extends` | Declares class inheritance |
| `implements` | Declares that a class implements one or more interfaces |
| Superclass / parent | Class being inherited from |
| Subclass / child | Class that extends another class |
| Method overloading | Same method name with different parameter lists |
| Method overriding | Subclass provides its own implementation of an inherited method |
| `@Override` | Asks the compiler to verify overriding or interface implementation |
| Getter | Reads and returns a value |
| Setter | Updates a value, optionally after validation |
| Data hiding | Restrict direct access to data, often with `private` fields |
| `StackOverflowError` | An error that can occur when the call stack runs out of space |

## Final learning checklist

- [ ] I can explain the difference between a class and an object.
- [ ] I can identify fields, methods, and instance variables.
- [ ] I can explain the four pillars of OOP in simple words.
- [ ] I can explain encapsulation, data hiding, getters, setters, and `this`.
- [ ] I can explain abstraction through abstract classes and interfaces.
- [ ] I can draw single, multilevel, hierarchical, multiple, and hybrid inheritance structures.
- [ ] I know that Java classes cannot extend multiple classes, but can implement multiple interfaces.
- [ ] I can distinguish method overloading from method overriding.
- [ ] I know when `@Override` is valid.
- [ ] I can explain `public`, `protected`, package-private, and `private`.
- [ ] I can explain `static`, `abstract`, and `final`.
- [ ] I can explain why a missing recursion base case may cause `StackOverflowError`.
- [ ] I can predict the output of the `Pen`, `Person`, `Modifier`, and `Inheritance` examples.

---

**End of Java OOP Complete Study Guide**
