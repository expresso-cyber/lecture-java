# Java Generic Classes: Complete & Simple Study Guide

A complete, easy-to-understand guide covering Java Generic Classes, Bounded Types, Wildcards (`?`), Type Erasure, interview answers, runnable Java code, console outputs, and point-wise explanations.

---

## 1. What is a Generic Class? (Simple Definition)

### Simple Definition
A **generic class** in Java is a **single reusable class** that can work with **any type of object** (like `String`, `Integer`, or a custom `Student` class) safely. Instead of writing separate classes for each data type, you use a **type placeholder** like `<T>` when writing the class, and choose the real data type when creating an object.

### Key Points (Why We Use It)
* **Stops code repetition:** Instead of creating `IntBox`, `StringBox`, and `DoubleBox` separately, you write one `Box<T>` class and reuse it for everything.
* **Catches errors early (Type Safety):** If you create a `Box<String>`, Java stops you immediately while writing code (at **compile time**) if you accidentally try to put a number inside it.
* **No manual type casting:** Without generics, using `Object` forced you to manually convert data back (like `(String) box.get()`), which could crash your program at runtime (`ClassCastException`). Generics handle this automatically.
* **Only works with objects (No primitives):** You cannot write `Box<int>`. You must use **Wrapper Classes** like `Box<Integer>`, `Box<Double>`, or `Box<Boolean>`.

### Common Placeholder Letters (Naming Rules)
* **`T`** — **T**ype (used for any general class)
* **`E`** — **E**lement (used in lists and collections, like `ArrayList<E>`)
* **`K`** — **K**ey (used in maps, like `HashMap<K, V>`)
* **`V`** — **V**alue (used in maps, like `HashMap<K, V>`)
* **`N`** — **N**umber (used for numeric types)

### How to Explain in an Interview
> *"A generic class in Java lets us write one reusable class that works with different object types while guaranteeing compile-time type safety. By using a type placeholder like `<T>`, we avoid code duplication, eliminate manual type casting, and prevent runtime `ClassCastException` errors. Since generics only work with objects, we use wrapper classes instead of primitive types."*

### Simple Java Code Example
```java
// 1. Generic Class using placeholder <T>
class Box<T> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

public class GenericBoxDemo {
    public static void main(String[] args) {
        // Creating a Box specifically for String
        Box<String> textBox = new Box<>();
        textBox.setItem("Learn Java");
        String word = textBox.getItem(); // No manual (String) cast needed!
        System.out.println("Text Box holds: " + word);

        // Creating a Box specifically for Integer (Wrapper class)
        Box<Integer> numberBox = new Box<>();
        numberBox.setItem(500);
        int num = numberBox.getItem();
        System.out.println("Number Box holds: " + num);

        // textBox.setItem(123); // COMPILE-TIME ERROR: Cannot put Integer in String Box
    }
}
```

### Output
```text
Text Box holds: Learn Java
Number Box holds: 500
```

### Code Explanation (Point-Wise)
* **`class Box<T>`:** Defines `Box` as a generic class. `T` acts as a blank space that gets filled in later.
* **`Box<String> textBox = new Box<>();`:** Replaces `T` with `String`. The empty `<>` on the right is called the **diamond operator**—Java automatically knows it means `<String>`.
* **`String word = textBox.getItem();`:** Because Java knows `textBox` only holds `String`, it gives back a `String` directly without needing manual casting.
* **`Box<Integer> numberBox = new Box<>();`:** Uses `Integer` (the wrapper class) because generic classes do not allow primitive `int`.
* **`textBox.setItem(123);`:** If uncommented, Java refuses to compile the code, catching the mistake before the program ever runs.

---

## 2. Multiple Type Parameters (`<K, V>`)

### Key Points
* **More than one placeholder:** A generic class is not limited to just `<T>`. You can pass two or more types separated by a comma, such as `class Pair<K, V>`.
* **Real-world use:** Java's built-in `HashMap<K, V>` uses this exact idea to store a Key of one type and a Value of another type.

### Simple Java Code Example
```java
class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void display() {
        System.out.println("Key: " + key + " | Value: " + value);
    }
}

public class MultipleGenericDemo {
    public static void main(String[] args) {
        Pair<Integer, String> student = new Pair<>(101, "Aarav");
        Pair<String, Double> product = new Pair<>("Laptop", 55000.50);

        student.display();
        product.display();
    }
}
```

### Output
```text
Key: 101 | Value: Aarav
Key: Laptop | Value: 55000.5
```

### Code Explanation (Point-Wise)
* **`class Pair<K, V>`:** Allows two different types (`K` and `V`) to be stored inside the same object.
* **`Pair<Integer, String>`:** Here, `K` becomes `Integer` (roll number) and `V` becomes `String` (student name).
* **`Pair<String, Double>`:** Reuses the exact same `Pair` class, but now `K` is `String` and `V` is `Double`.

---

## 3. Bounded Type Parameters (`<T extends ...>`)

### Key Points
* **What it means:** Sometimes `<T>` is *too* open—you want to restrict what types are allowed inside your generic class.
* **How to lock it:** Use the `extends` keyword: `class Calculator<T extends Number>`.
* **What it allows:** `T` can now ONLY be `Number` or its child classes (`Integer`, `Double`, `Float`, `Long`). Trying to create `Calculator<String>` causes a compile-time error.
* **Extra benefit:** Because Java knows `T` is definitely a `Number`, you can safely call `Number` methods (like `.doubleValue()`) inside your generic class.

### How to Explain in an Interview
> *"Bounded type parameters let us restrict the types that can be passed to a generic class using the `extends` keyword. For example, `<T extends Number>` ensures only numeric wrapper classes like `Integer` or `Double` are accepted, blocking types like `String` and allowing us to safely call methods from the `Number` class."*

### Simple Java Code Example
```java
// T is restricted to Number and its subclasses (Integer, Double, etc.)
class MathBox<T extends Number> {
    private T number;

    public MathBox(T number) {
        this.number = number;
    }

    public double square() {
        // Safe to call doubleValue() because T is guaranteed to be a Number
        double val = number.doubleValue();
        return val * val;
    }
}

public class BoundedTypeDemo {
    public static void main(String[] args) {
        MathBox<Integer> intMath = new MathBox<>(5);
        System.out.println("Square of 5: " + intMath.square());

        MathBox<Double> doubleMath = new MathBox<>(2.5);
        System.out.println("Square of 2.5: " + doubleMath.square());

        // MathBox<String> strMath = new MathBox<>("Hello"); // COMPILE-TIME ERROR!
    }
}
```

### Output
```text
Square of 5: 25.0
Square of 2.5: 6.25
```

### Code Explanation (Point-Wise)
* **`<T extends Number>`:** Sets an upper limit on `T`. Only `Number` or classes that inherit from `Number` are allowed.
* **`number.doubleValue()`:** Without `extends Number`, Java wouldn't know if `T` has a `doubleValue()` method. With the bound, Java guarantees it exists.
* **`MathBox<String>`:** Blocked immediately by the compiler because `String` does not extend `Number`.

---

## 4. Wildcards in Generics (`?`)

### What is a Wildcard (`?`)?
* The question mark **`?`** in generics is called a **wildcard**. It means **"any unknown type."**
* We use wildcards inside **method parameters** when we want a method to accept generic objects of different types (for example, printing any `List<?>` whether it is `List<Integer>` or `List<String>`).
* **Important rule:** Even though `Integer` is a child of `Number`, `List<Integer>` is **NOT** a child of `List<Number>`. Wildcards solve this problem.

### The 3 Types of Wildcards
1. **Unbounded Wildcard (`<?>`) — "Any type allowed"**
   * Accepts a generic container of *any* type (e.g., `List<?>` accepts `List<String>`, `List<Integer>`, etc.).
   * Best when you only want to **read** items as `Object` or print them.
2. **Upper Bounded Wildcard (`<? extends Type>`) — "This type or its children"**
   * Example: `List<? extends Number>` accepts `List<Integer>`, `List<Double>`, or `List<Number>`.
   * Best for **reading** data safely (Producer).
3. **Lower Bounded Wildcard (`<? super Type>`) — "This type or its parents"**
   * Example: `List<? super Integer>` accepts `List<Integer>`, `List<Number>`, or `List<Object>`.
   * Best for **adding/writing** data safely (Consumer).

### How to Explain in an Interview
> *"A wildcard (`?`) represents an unknown type in Java generics, mostly used in method parameters to make methods more flexible. Because `List<Integer>` is not a subtype of `List<Number>`, we use `List<? extends Number>` to read from any numeric list, `List<? super Integer>` to safely add integers to a list, and `List<?>` when the type doesn't matter at all."*

### Simple Java Code Example
```java
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class WildcardDemo {

    // 1. Unbounded Wildcard (?): Accepts a list of ANY type
    public static void printAnyList(List<?> list) {
        System.out.println("Any List: " + list);
    }

    // 2. Upper Bounded Wildcard (? extends Number): Accepts Number or its children
    public static double sumNumbers(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    // 3. Lower Bounded Wildcard (? super Integer): Accepts Integer or its parents
    public static void addIntegers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "Python");
        List<Integer> ints = Arrays.asList(10, 20, 30);
        List<Double> doubles = Arrays.asList(1.5, 2.5);

        // Testing Unbounded (?)
        printAnyList(names);
        printAnyList(ints);

        // Testing Upper Bounded (? extends Number)
        System.out.println("Sum of ints: " + sumNumbers(ints));
        System.out.println("Sum of doubles: " + sumNumbers(doubles));

        // Testing Lower Bounded (? super Integer)
        List<Number> numberList = new ArrayList<>();
        addIntegers(numberList);
        System.out.println("After adding integers to Number list: " + numberList);
    }
}
```

### Output
```text
Any List: [Java, Python]
Any List: [10, 20, 30]
Sum of ints: 60.0
Sum of doubles: 4.0
After adding integers to Number list: [10, 20]
```

### Code Explanation (Point-Wise)
* **`printAnyList(List<?> list)`:** Works on both `names` (`List<String>`) and `ints` (`List<Integer>`) because `?` accepts any type.
* **`sumNumbers(List<? extends Number> numbers)`:** Accepts both `List<Integer>` and `List<Double>`. Without `? extends`, passing `List<Integer>` to a method expecting `List<Number>` would fail to compile.
* **`addIntegers(List<? super Integer> list)`:** Safely adds `10` and `20` into a `List<Number>` (because `Number` is a parent class of `Integer`).

---

## 5. How Generics Work Behind the Scenes (Type Erasure)

### Key Points
* **Compile-time check only:** Generics exist only while Java compiles your `.java` file.
* **Type Erasure:** After verifying that all types match properly, the Java compiler **erases** `<T>` and replaces it with `Object` (or the bound type like `Number` if you used `<T extends Number>`).
* **Automatic casting added:** The compiler silently inserts type casts into the compiled `.class` file so you don't have to write them yourself.
* **Why Java does this:** So modern generic code can still run smoothly on older versions of the Java Virtual Machine (JVM).

### Quick Summary Table

| Feature | Syntax Example | Purpose |
| :--- | :--- | :--- |
| **Generic Class** | `class Box<T>` | Reusable class for any single object type |
| **Multiple Types** | `class Pair<K, V>` | Reusable class holding two different object types |
| **Bounded Type** | `class Calc<T extends Number>` | Restricts `T` to `Number` and its subclasses |
| **Unbounded Wildcard** | `void print(List<?> list)` | Accepts a list of any unknown type |
| **Upper Bounded Wildcard** | `void sum(List<? extends Number> l)` | Accepts `Number` or child lists (best for reading) |
| **Lower Bounded Wildcard** | `void add(List<? super Integer> l)` | Accepts `Integer` or parent lists (best for writing) |
