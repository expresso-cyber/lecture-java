# Java OOP Study Notes & Practice Code

---

## 1. Four Pillars of OOP (Your Notes & Corrections)

### 1) Encapsulation
* **Your Original Note:**
  > Wrapping data members and member function in a single unit (i.e, class). We can write access modifiers on class properties (data members and member function) like `public`, `private`, `default` and `protected`. So basically we keep data members (fields/variables) `private` and accessing/updating them safely via `public` getters and setters (as shown in your `Person` class).

* **Additional Note**: `this` keyword is used for pointing to the current class properties.
* **Status:** **Mostly Correct**
* **Corrections & Additions:**
  * Java has **4** access modifiers (`public`, `private`,  `protected` and `default`).
  * True encapsulation also relies on **data hiding**: keeping variables `private` and accessing/updating them safely via `public` getters and setters (as shown in your `Person` class).

---

### 2) Abstraction
* **Your Original Note:**
  > Hiding unnecessary implementation process from user and showing necessary information. We can implement Abstraction in Java using `abstract` class and `interface`.
* **Status:** **Correct**
* **Corrections & Additions:**
  * `abstract` classes achieve **partial abstraction** (0–100%, because they can include both abstract methods without a body and concrete methods with a body).
  * `interface`s achieve **full abstraction** (100%, aside from `default` and `static` methods introduced in Java 8+).

---

### 3) Polymorphism
* **Your Original Note:**
  > One entity can perform multiple task.
  > Two types of polymorphism:
  > a) **Compile-time polymorphism:** Method overloading -> Method with the same name, but they have different number of parameters or different data type of parameters. Method overloading is the example of compile time polymorphism.
  > b) **Runtime polymorphism:** Method overriding is the example of Runtime polymorphism.
* **Status:** **Correct**
* **Corrections & Additions:**
  * **Method Overloading:** You can also overload by changing the **sequence/order of parameter data types** (e.g., `display(String a, int b)` vs. `display(int a, String b)`). Changing *only* the return type does **not** count as overloading.
  * **Method Overriding:** Requires **inheritance** (parent-child relationship) and must keep the **exact same method name and parameter list** as the parent class.

---

### 4) Inheritance
* **Your Original Note:**
  > *(Left blank in your code)*
* **Status:** **Missing — Completed Below**
* **Definition & Key Points:**
  * A mechanism where one class (**child / subclass**) acquires the properties and behaviors (fields and methods) of another class (**parent / superclass**) using the **`extends`** keyword.
  * Promotes **code reusability** and establishes an **"IS-A"** relationship (e.g., a `Student` *is a* `Person`).

---

## 2. Additional Notes (`static` Keyword)

* **Your Original Note:**
  > We don't have to create a new object for the properties of a class which is `static`, example `static int a;`. Static property memory allocation is done only one time.
* **Status:** **Correct**
* **Corrections & Additions:**
  * `static` members belong to the **class**, not individual objects, so you access them directly via `ClassName.propertyName`.
  * Memory for `static` variables is allocated **only once** when the class is loaded into memory and is shared across all instances.
  * A `static` method **cannot** directly access non-static variables/methods or use the `this` and `super` keywords.

---

## 3. Organized & Commented Java Code

```java
package classPractice;

/**
 * Main driver class demonstrating Object creation, default field values,
 * Encapsulation, and OOP study notes.
 */
public class classPractice {

    public static void main(String[] args) {

        // ==========================================
        // 1. OBJECT CREATION & DEFAULT VALUES (Pen)
        // ==========================================
        Pen yellowPen = new Pen();

        // Intentionally called before initialization to observe default 'null' values
        yellowPen.write();

        // Assigning values to instance variables
        yellowPen.penColor = "yellow & white";
        yellowPen.inkColor = "yellow";
        // yellowPen.write();

        Pen greenPen = new Pen();
        greenPen.penColor = "green & white";
        greenPen.inkColor = "green";
        // greenPen.write();

        // ==========================================
        // 2. ENCAPSULATION EXAMPLE (Person)
        // ==========================================
        Person p = new Person();

        // Setting private fields safely using public setter methods
        p.setFirstName("Roshan");
        p.setLastName("Rai");
        p.setGender('M');
        p.setAge(22);
        p.setAddress("Borivali [W]");

        // Retrieving private field values using public getter methods
        System.out.println(p.getFirstName());
        System.out.println(p.getLastName());
        System.out.println(p.getGender());
        System.out.println(p.getAge());
        System.out.println(p.getAddress());
    }
}

/**
 * Represents a Pen with basic attributes and behavior.
 */
class Pen {
    String penColor;
    String inkColor;

    void write() {
        System.out.println("I am writing with " + penColor + " pen and ink Color is " + inkColor);
    }
}

/**
 * Demonstrates Encapsulation by keeping fields private
 * and exposing controlled access via getters and setters.
 */
class Person {
    // Private data members (Data Hiding)
    private String fName;
    private String lastName;
    private char gender;
    private int age;
    private String address;
    String data;

    // --- Setters ---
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

    // --- Getters ---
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
