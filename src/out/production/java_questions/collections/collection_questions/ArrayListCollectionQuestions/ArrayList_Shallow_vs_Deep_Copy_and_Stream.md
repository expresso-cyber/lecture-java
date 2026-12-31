# Shallow Copy vs. Deep Copy & One-Line Java Stream Guide

<a id="index"></a>
## Index

1. [Overview: Shallow Copy vs. Deep Copy](#overview)
2. [Shallow Copy (Shared Objects)](#shallow-copy)
3. [Deep Copy (Independent Objects)](#deep-copy)
4. [Quick Comparison Table](#comparison)
5. [One-Line Java Stream Deep Copy](#stream-deep-copy)
6. [How Each Stream Piece Works](#stream-breakdown)
7. [Java 8 vs. Java 16+ Note](#java-versions)
8. [Full Runnable Stream Example](#runnable-example)

---

<a id="overview"></a>
## 1. Overview: Shallow Copy vs. Deep Copy

`new ArrayList<>(arr)` makes a **shallow copy**—it creates a brand-new list container, yet every slot inside both lists still points to the exact same objects in memory.

With `Integer` or `String`, you never notice a problem because those classes are immutable (you cannot change `12` into `99` in place; you can only replace the slot with a new `Integer`). With a **mutable custom class** (like a `Student` with a `name` field you can change), editing an object inside the copied list also changes it inside the original list.

[Back to Index](#index)

---

<a id="shallow-copy"></a>
## 2. Shallow Copy (Shared Objects)

Adding or removing items from `shallowCopy` only changes `shallowCopy`, **but modifying a field on an existing object mutates both lists**:

```java
import java.util.ArrayList;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    // Copy constructor for deep copying
    Student(Student other) {
        this.name = other.name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class ShallowVsDeepDemo {
    public static void main(String[] args) {
        ArrayList<Student> original = new ArrayList<>();
        original.add(new Student("Roshan"));
        original.add(new Student("Aarav"));

        // Shallow copy: new ArrayList, SAME Student objects inside
        ArrayList<Student> shallowCopy = new ArrayList<>(original);
        shallowCopy.get(0).name = "Vikram";

        System.out.println("Original after shallow edit : " + original);
        System.out.println("Shallow copy                : " + shallowCopy);
    }
}
```

### Output

```text
Original after shallow edit : [Vikram, Aarav]
Shallow copy                : [Vikram, Aarav]
```

[Back to Index](#index)

---

<a id="deep-copy"></a>
## 3. Deep Copy (Independent Objects)

To break the shared reference completely, add a **copy constructor** (`Student(Student other)`) and construct a fresh `Student` for every element when building the new list:

```java
ArrayList<Student> original = new ArrayList<>();
original.add(new Student("Roshan"));
original.add(new Student("Aarav"));

// Deep copy: new ArrayList AND brand-new Student objects inside
ArrayList<Student> deepCopy = new ArrayList<>(original.size());
for (Student s : original) {
    deepCopy.add(new Student(s));
}

deepCopy.get(0).name = "Vikram";

System.out.println("Original after deep edit    : " + original);
System.out.println("Deep copy                   : " + deepCopy);
```

### Output

```text
Original after deep edit    : [Roshan, Aarav]
Deep copy                   : [Vikram, Aarav]
```

*(If `Student` also holds its own mutable field—like an `ArrayList<String> skills`—copy that inner list inside the copy constructor too: `this.skills = new ArrayList<>(other.skills);`.)*

[Back to Index](#index)

---

<a id="comparison"></a>
## 4. Quick Comparison Table

| Method | New `ArrayList`? | New Element Objects? | Safe When Mutating Fields? |
| :--- | :--- | :--- | :--- |
| `newArr = arr` | No | No | No (even `.add()` affects both) |
| `new ArrayList<>(arr)` | Yes | No (shallow copy) | Only for immutable types (`Integer`, `String`) |
| Loop with copy constructor | Yes | Yes (deep copy) | Yes |

[Back to Index](#index)

---

<a id="stream-deep-copy"></a>
## 5. One-Line Java Stream Deep Copy

Use `Collectors.toCollection(ArrayList::new)` so the one-liner specifically returns a mutable `ArrayList<Student>` (instead of a plain `List<Student>`):

```java
import java.util.ArrayList;
import java.util.stream.Collectors;

ArrayList<Student> deepCopy = original.stream()
        .map(Student::new)
        .collect(Collectors.toCollection(ArrayList::new));
```

[Back to Index](#index)

---

<a id="stream-breakdown"></a>
## 6. How Each Stream Piece Works

1. **`original.stream()`** — Opens a stream over each `Student` reference in `original`.
2. **`.map(Student::new)`** — Method reference for `s -> new Student(s)`. It calls your `Student(Student other)` copy constructor on every item, creating a brand-new `Student` object in memory.
3. **`.collect(Collectors.toCollection(ArrayList::new))`** — Collects those new objects directly into a mutable `ArrayList<Student>`.

[Back to Index](#index)

---

<a id="java-versions"></a>
## 7. Java 8 vs. Java 16+ Note

* **Java 8+:** `Collectors.toCollection(ArrayList::new)` works on every version from Java 8 onward and guarantees the exact `ArrayList` type.
* **Java 16+ shortcut (`toList()`):** `original.stream().map(Student::new).toList()` is shorter, though it returns an **unmodifiable `List<Student>`**—calling `deepCopy.add(...)` later will throw `UnsupportedOperationException`. Keep `Collectors.toCollection(ArrayList::new)` whenever you plan to add or remove items afterward.

[Back to Index](#index)

---

<a id="runnable-example"></a>
## 8. Full Runnable Stream Example

```java
import java.util.ArrayList;
import java.util.stream.Collectors;

public class StreamDeepCopyDemo {
    public static void main(String[] args) {
        ArrayList<Student> original = new ArrayList<>();
        original.add(new Student("Roshan"));
        original.add(new Student("Aarav"));

        ArrayList<Student> deepCopy = original.stream()
                .map(Student::new)
                .collect(Collectors.toCollection(ArrayList::new));

        deepCopy.get(0).name = "Vikram";
        deepCopy.add(new Student("Neha"));

        System.out.println("Original : " + original);
        System.out.println("DeepCopy : " + deepCopy);
    }
}
```

### Output

```text
Original : [Roshan, Aarav]
DeepCopy : [Vikram, Aarav, Neha]
```

[Back to Index](#index)
