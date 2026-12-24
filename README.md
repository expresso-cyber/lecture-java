# ☕ Lecture Java — Complete Core Java & OOP Study Repository

**A structured, hands-on collection of Core Java lecture notes, practice programs, Object-Oriented Programming (OOP) deep dives, Java 8+ features, and printable study guides.**

![Java Badge](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Versions](https://img.shields.io/badge/Java%20Versions-1%20to%2027-007396?style=for-the-badge&logo=java&logoColor=white)
![Core Java & OOP](https://img.shields.io/badge/Focus-Core%20Java%20%26%20OOP-2ea44f?style=for-the-badge)
![Practice Programs](https://img.shields.io/badge/Practice%20Programs-100%2B%20Files-blueviolet?style=for-the-badge)
![Status Active](https://img.shields.io/badge/Repo%20Status-Active-success?style=for-the-badge)

[About](#-about-this-repository) • [Concepts in Simple Words](#-concepts-covered-explained-in-simple-words) • [Learning Path](#-learning-path-overview) • [Structure](#-repository-structure) • [Topics](#-curriculum--topics-covered) • [Study Guides](#-study-guides--pdfs) • [How to Run](#-how-to-run) • [Contributing](#-contributing)

---

## 📌 About This Repository

Welcome to **`lecture-java`**! This repository serves as a complete, end-to-end learning hub for mastering **Core Java programming** from the ground up—progressing seamlessly from basic control flow and loops to advanced Object-Oriented Programming, Java 8 functional interfaces, generics, immutability, and modern Java version evolutions.

### ✨ Highlights

* **100+ runnable `.java` source files** organized by topic and difficulty.
* **Hands-on OOP Architecture**: Two dedicated OOP tracks (`src/oops/` and `src/second_oops/`) covering the four pillars, access modifiers across packages, abstract classes, constructors, and polymorphism.
* **Modern Java 8+ Concepts**: Dedicated demos for functional interfaces, lambda expressions, anonymous classes, `default`/`static` methods, ambiguity resolution, and upcasting.
* **Rich Documentation Library**: Curated `.md` notes and downloadable `.pdf` study guides including a *Java Versions 1 to 27 Study Guide*.
* **Extra Practice Packs**: Additional loop drills, 40+ conditional statements exercises, and array manipulation problems (including classic problems like *Two Sum*).

---

## 💡 Concepts Covered (Explained in Simple Words)

If you are new to Java or revising for interviews, here is what each part of this repository teaches in plain, everyday language:

* **Conditional Statements (`if`, `else`, `else if` Ladders):** Teaching your program how to make decisions. Just like you decide *"if it is raining, take an umbrella; else, wear sunglasses,"* these programs check numbers, grades, characters, salaries, and triangle shapes to choose the right action.
* **Loops (`for`, `while`, `do-while`) & Patterns:** Teaching the computer to repeat tasks automatically without writing the same code over and over. You will practice counting digits, checking prime numbers, reversing values, building multiplication tables, and printing shapes like diamonds and triangles.
* **Arrays:** A way to store many values of the same type together in a single, numbered list (like a row of lockers). You learn how to take input into arrays, sort them in order, separate even/odd numbers, find unique values, and solve classic logic problems like *Two Sum*.
* **Methods:** Breaking a big program into small, reusable blocks of code that each do one specific job—making your code cleaner, easier to read, and easier to fix.
* **Encapsulation (Data Hiding):** Keeping an object's important data locked safely inside (`private`) and only allowing controlled access through safe methods (getters and setters). Think of a bank account (`BankAccount.java`) where you use `deposit()` and `withdraw()` instead of letting anyone directly change the balance.
* **Inheritance:** Letting a new class reuse code from an existing class, just like a `Car` and `ElectricCar` inherit common traits from a general `Vehicle`. It saves you from rewriting the same logic.
* **Polymorphism ("Many Forms"):** Letting the same method name behave differently depending on the situation.
  * *Overloading:* Same method name with different inputs (e.g., adding 2 numbers vs. adding 3 numbers).
  * *Overriding:* A child class customizing a method it inherited from its parent (e.g., sending an `EmailNotification` vs. an `SmsNotification`).
* **Abstraction & Interfaces:** Hiding complicated internal details and showing only *what* an object does, not *how* it does it. Like pressing a brake pedal in a car—you just press it to stop without needing to know how the hydraulics work.
* **Access Modifiers (`public`, `private`, `protected`, default):** The security rules of Java that control which classes and packages are allowed to see or use your variables and methods (demonstrated across `animal`, `pet`, and `zoo` packages).
* **Abstract Classes & Constructors:** Abstract classes act as half-finished blueprints for child classes to complete. Constructors are special setup methods that run automatically whenever you create a new object.
* **Java 8 Interfaces & Functional Programming:** Modern Java features that make code shorter and more flexible:
  * **`default` & `static` methods:** Adding helper methods directly inside interfaces without breaking existing classes.
  * **Functional Interfaces & Lambda Expressions:** Writing short, one-line functions on the fly instead of creating bulky classes.
  * **Anonymous Classes:** Quick, one-time-use classes created directly where you need them.
  * **Ambiguity (Diamond Problem):** How Java cleanly decides which method to use when two interfaces have methods with the same name.
  * **Upcasting:** Treating a specific child object as its more general parent type for flexible code.
* **Generics:** Writing one flexible class or method that works safely with different data types (like `Integer`, `String`, etc.) without risking type errors at runtime.
* **Immutable Classes:** Creating objects whose data can never be changed after they are created (just like Java's `String`). This makes programs safer, more predictable, and easier to use in multi-threaded apps.
* **Wrapper Classes & Method Hiding:** Turning simple primitive values (like `int`) into full objects (like `Integer`) so they can be used with advanced Java features, plus understanding how `static` methods behave when redefined in child classes.
* **Java Version Evolution (Java 1 to 27):** A bird's-eye view of how Java has grown over the years—from early fundamentals to modern releases—so you know what changed and why.

---

## 🗺️ Learning Path Overview

```text
  [1] Conditionals & Control Flow  (if_else_questions, if_else_ladder_questions)
                  │
                  ▼
  [2] Loops & Pattern Printing     (loops_questions, xtra_loops_questions)
                  │
                  ▼
  [3] Arrays & Methods             (arrays_questions, array_class_practice, methods_questions)
                  │
                  ▼
  [4] Core OOP Fundamentals        (oops/, second_oops/ — 4 Pillars & Access Modifiers)
                  │
                  ▼
  [5] Advanced Java & Java 8+      (Interfaces, Lambdas, Generics, Immutability, Wrappers)
                  │
                  ▼
  [6] Java Evolution (1 to 27)     (features_and_differences_in_java_Versions/)
```

---

## 📂 Repository Structure

```text
lecture-java/
└── src/
    ├── Main.java                                        # Root entry point
    ├── array_class_practice/                            # Array class experiments
    ├── arrays_questions/                                # 6 array problems (Input, Sort, Prime, Unique, TwoSum)
    ├── features_and_differences_in_java_Versions/       # Java Versions 1 to 27 Study Guide
    ├── if_else_ladder_questions/                        # 31+ structured conditional problems (packages 1–4 + practice)
    ├── if_else_questions/                               # 12 foundational if-else programs + practice sheet
    ├── java8_interface/                                 # Archived Java 8 interface materials
    ├── loops_questions/                                 # 10 core loop problems + prime number notes
    ├── md_files/                                        # Central library of .md notes & .pdf study guides
    ├── methods_questions/                               # Method practice programs
    ├── oops/                                            # Primary OOP concepts, questions & advanced modules
    │   ├── abstractMethod/                              # Abstract classes & constructor chaining
    │   ├── Generic_class/                               # Generic classes complete notes
    │   ├── Immutable_class/                             # Immutable classes complete notes (v4)
    │   ├── java8_interface/                             # Lambdas, Anonymous classes, Default/Static, Ambiguity, Upcasting
    │   ├── oops_questions/                              # Practical OOP exercises (Bank, Student, Rectangle)
    │   └── wrapper_class/                               # Primitives, Wrappers & Method Hiding notes
    ├── second_oops/                                     # Clean, modular 4-pillar OOP & Access Modifier demos
    │   ├── abstraction/                                 # Shapes, Payments, Refundable interface + NOTES.md
    │   ├── accessmodifiers/                             # Cross-package visibility (animal, pet, zoo) + NOTES.md
    │   ├── encapsulation/                               # BankAccount encapsulation demo + NOTES.md
    │   ├── inheritance/                                 # Vehicle → Car → ElectricCar / Motorbike + NOTES.md
    │   └── polymorphism/                                # Overloading & Overriding (Notifications) + NOTES.md
    └── xtra_loops_questions/                            # 11 extra loop & pattern drills (packages 1–2)
```

---

## 📚 Curriculum & Topics Covered

### 1. 🔀 Conditional Statements (`if-else` & Ladders)

Build strong logical branching skills with real-world calculations and character/number checks.

* **`src/if_else_questions/`** — 12 core programs: Positive/Negative, Largest of 3, Employee Bonus, School Grading, Attendance Eligibility, Arithmetic Calculator, Circle Area/Perimeter, and more.
* **`src/if_else_ladder_questions/`** — Organized across `package1`, `package2`, `package3`, `package4`, and `package1/practice`:
  * Character classification (Alphabet, Digit, Special Char, Vowel/Consonant, Case check)
  * Geometry (Triangle validity by angles/sides, Equilateral/Isosceles/Scalene)
  * Math & Finance (Quadratic roots, Profit & Loss, Gross Salary, Electricity Bill, Currency Note Counter)
  * Accompanying guide: [`java_if_conditional_40_questions.md`](src/if_else_ladder_questions/java_if_conditional_40_questions.md)

### 2. 🔁 Loops & Pattern Printing

* **`src/loops_questions/`** — Even numbers, Factorials, Divisible sums, Sentinel input loops, Prime checks, Palindromes, Integer reversal, Character frequency, and Diamond Pattern.
* **`src/xtra_loops_questions/`** — 11 additional drills covering reverse countdowns, multiplication tables, digit counting/summing, and triangle patterns.
* Includes dedicated notes: [`prime_number_checker_notes.md`](src/loops_questions/md_files/prime_number_checker_notes.md) and [`java_loops_10_questions.md`](src/loops_questions/java_loops_10_questions.md).

### 3. 📦 Arrays & Methods

* **`src/arrays_questions/`** — User-input arrays, separating even/odd values, ascending/descending sorting, finding primes, unique elements, and **`Q06_TwoSum.java`**.
* **`src/array_class_practice/Array.java`** — Core array class practice.
* **`src/methods_questions/questions.java`** — Reusable method exercises.

### 4. 🏛️ Object-Oriented Programming (Two Complete Tracks)

#### Track A: `src/oops/` (Core Concepts + Advanced Modules)

| Sub-module | Key Files & Concepts |
| :--- | :--- |
| **Core OOP** | `fourPillars.java`, `Inheritance.java`, `InterfaceConcept.java`, `Modifier.java` |
| **Abstract Methods** | `AbstractCalc.java`, `AbstractMethod.java`, `ConstructorMethod.java` |
| **Java 8 Interfaces** | Anonymous classes, `default` & `static` methods, Functional Interfaces, Lambda Expressions, Solving the Diamond/Ambiguity Problem, Upcasting, Generic Class demo |
| **OOP Questions** | `Q01_AreaOfRectangle.java`, `Q02_StudentData.java`, `Q03_DisplayStudentData.java`, `Q06_BanksQuestion.java`, `Student.java` |
| **Deep-Dive Notes** | Generic Classes, Immutable Classes (`v4`), Primitives/Wrappers & Method Hiding |

#### Track B: `src/second_oops/` (Package-Structured Real-World Demos)

Each module includes runnable demo classes and a dedicated **`NOTES.md`**:

* **`abstraction/`** — `Shape`, `Payment`, `Refundable`, `AbstractionDemo`
* **`encapsulation/`** — `BankAccount`, `EncapsulationDemo`
* **`inheritance/`** — `Vehicle` hierarchy (`Car`, `ElectricCar`, `Motorbike`)
* **`polymorphism/`** — Method Overloading (`OverloadDemo`) & Overriding (`OverrideDemo` with `EmailNotification` / `SmsNotification`)
* **`accessmodifiers/`** — Cross-package visibility testing across `animal`, `pet`, and `zoo` packages.

---

## 📖 Study Guides & PDFs

All centralized reading materials live inside **`src/md_files/`** and topic-specific directories:

| Resource | Format | Description |
| :--- | :--- | :--- |
| `Java_Versions_1_to_27_Study_Guide.md` | Markdown | Feature evolution & differences from Java 1 to Java 27 (`src/features_and_differences_in_java_Versions/`) |
| `Java_Basics_to_Advanced_Professional_Notes.pdf` | PDF | End-to-end professional Java reference notes |
| `Core_Java_Study_Guide_Clickable_Index.pdf` | PDF | Full Core Java study guide with clickable table of contents |
| `Java_Fundamentals_Handwritten_Study_Guide.pdf` | PDF | Handwritten-style visual guide to Java fundamentals |
| `Java_OOP_Complete_Study_Guide.md` | Markdown | Complete OOP reference covering pillars, design, and rules |
| `Java8_Interfaces_and_Core_Concepts_Notes.md` | Markdown | Comprehensive Java 8 interface & functional programming guide |
| `Java_Generic_Classes_Complete_Notes.md` | Markdown | Deep dive into Java Generics (`src/oops/Generic_class/`) |
| `Java_Immutable_Class_Complete_Notes-v4.md` | Markdown | Designing thread-safe immutable classes (`src/oops/Immutable_class/`) |
| `java_strings_and_operators.md` | Markdown | Operators & String handling reference |
| `java_array_sorting_guide.md` | Markdown | Array sorting algorithms and walkthroughs |
| `java_methods_practice.md` | Markdown | Method signatures, recursion & practice guide |

---

## 🚀 How to Run

### Prerequisites

* **JDK 8+** installed (JDK 17 or 21 LTS recommended for modern features).
* Verify your installation:

```bash
java -version
javac -version
```

### 1. Clone the Repository

```bash
git clone https://github.com/expresso-cyber/lecture-java.git
cd lecture-java
```

### 2. Compile & Run a Standalone File

```bash
javac src/arrays_questions/Q06_TwoSum.java
java -cp src arrays_questions.Q06_TwoSum
```

### 3. Compile & Run a Multi-Class Package (e.g., `second_oops`)

```bash
javac src/second_oops/encapsulation/*.java
java -cp src second_oops.encapsulation.EncapsulationDemo
```

> **Tip:** Open the `lecture-java/` folder directly in **IntelliJ IDEA**, **VS Code** (with the *Extension Pack for Java*), or **Eclipse**, and mark `src/` as your **Sources Root** to run any file with one click.

---

## 🧹 Optional Repository Housekeeping Tips

To keep the repository clean as it grows, consider adding a `.gitignore` file at the root to exclude compiled bytecode and IDE files:

```gitignore
# Compiled Java class files
*.class

# OS & IDE files
.DS_Store
Thumbs.db
.idea/
.vscode/
```

---

## 🤝 Contributing

Contributions, additional practice problems, cleaner solutions, and notes are always welcome!

1. Fork this repository.
2. Create a new branch (`git checkout -b feature/add-new-topic`).
3. Commit your changes (`git commit -m "Add new Java practice questions"`).
4. Push to the branch (`git push origin feature/add-new-topic`).
5. Open a **Pull Request**.

---

## ⭐ Support

If this repository helped you learn or revise Core Java & OOP, please consider giving it a **star ⭐** on GitHub!
