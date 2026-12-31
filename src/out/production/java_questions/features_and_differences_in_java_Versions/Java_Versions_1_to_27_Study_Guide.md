# Java Versions Study Guide: Major LTS Releases (8, 11, 17, 21, 25), Latest Release (27) & Complete Timeline (1.0–27)

A clean, structured study guide organized in two parts:
1. **Part 1:** Deep dive into the **Major LTS Releases (Java 8, 11, 17, 21, 25)** and **Latest Feature Release (Java 27)**—with point-wise notes, simple Java code examples, console outputs, point-wise code explanations, and ready-to-say interview answers.
2. **Part 2:** The **Complete Chronological Timeline (Java 1.0 through Java 27)** so no intermediate version is missed.

---

## Table of Contents
* **Part 1: Major LTS Versions (8, 11, 17, 21, 25) & Latest Release (27)**
  * [1. Overview: Current Java Release Landscape (2026)](#1-overview-current-java-release-landscape-2026)
  * [2. Java 8 (LTS — March 2014 | Update `8u513`)](#2-java-8-lts--march-2014--update-8u513)
  * [3. Java 11 (LTS — September 2018 | Update `11.0.33.1`)](#3-java-11-lts--september-2018--update-110331)
  * [4. Java 17 (LTS — September 2021 | Update `17.0.21.1`)](#4-java-17-lts--september-2021--update-170211)
  * [5. Java 21 (LTS — September 2023 | Update `21.0.13.1`)](#5-java-21-lts--september-2023--update-210131)
  * [6. Java 25 (Current LTS — September 16, 2025 | Update `25.0.5.1`)](#6-java-25-current-lts--september-16-2025--update-25051)
  * [7. Java 27 (Latest Feature Release — September 15, 2026 | Update `27.0.1.1`)](#7-java-27-latest-feature-release--september-15-2026--update-27011)
* **Part 2: Complete Timeline (Every Java Version from 1.0 to 27)**
  * [8. Legacy Era: Java 1.0 to Java 7 (1996–2011)](#8-legacy-era-java-10-to-java-7-19962011)
  * [9. Java 8 (LTS) → Java 11 (LTS): Versions 8, 9, 10, 11](#9-java-8-lts--java-11-lts-versions-8-9-10-11)
  * [10. Java 12 → Java 17 (LTS): Versions 12, 13, 14, 15, 16, 17](#10-java-12--java-17-lts-versions-12-13-14-15-16-17)
  * [11. Java 18 → Java 21 (LTS): Versions 18, 19, 20, 21](#11-java-18--java-21-lts-versions-18-19-20-21)
  * [12. Java 22 → Java 25 (Current LTS): Versions 22, 23, 24, 25](#12-java-22--java-25-current-lts-versions-22-23-24-25)
  * [13. Post-LTS Latest Releases: Java 26 & Java 27 (2026)](#13-post-lts-latest-releases-java-26--java-27-2026)
* **Interview Prep**
  * [14. Top Interview Questions & Answers on Java Versions](#14-top-interview-questions--answers-on-java-versions)

---

# Part 1: Major LTS Versions (8, 11, 17, 21, 25) & Latest Release (27)

## 1. Overview: Current Java Release Landscape (2026)

* **6-Month Feature Releases:** Since Java 9, Oracle ships a new Java version every 6 months (March and September) with 6 months of support.
* **2-Year LTS Releases:** Every two years, a release is designated **LTS (Long-Term Support)** with multi-year support for enterprise production systems.
* **Roll-Up Rule:** Every LTS release includes all finalized features from the intermediate 6-month versions before it.

| Version | Release Type & Date | Latest Update | Headline Focus |
| :--- | :--- | :--- | :--- |
| **Java 27** | **Latest Feature Release** (Sept 15, 2026) | `27.0.1.1` | Compact Object Headers by default, G1 GC everywhere, Post-Quantum TLS 1.3, JFR secret redaction |
| **Java 25** | **Current LTS Release** (Sept 16, 2025) | `25.0.5.1` | Compact Source Files (`void main()`), Stream Gatherers, Scoped Values, Flexible Constructors |
| **Java 21** | LTS Release (Sept 2023) | `21.0.13.1` | Virtual Threads, Pattern Matching for `switch`, Record Patterns, Sequenced Collections |
| **Java 17** | LTS Release (Sept 2021) | `17.0.21.1` | `record` classes, `sealed` classes, Text Blocks (`"""`), `switch` expressions |
| **Java 11** | LTS Release (Sept 2018) | `11.0.33.1` | `var` keyword, new `String` methods (`isBlank`, `strip`), built-in `HttpClient`, direct `.java` run |
| **Java 8** | Legacy LTS (March 2014) | `8u513` | Lambda expressions, Streams API, `Optional`, `default`/`static` interface methods, `java.time` |

---

## 2. Java 8 (LTS — March 2014 | Update `8u513`)

### Key Points
* **Lambda Expressions (`->`):** Lets you write anonymous functions concisely instead of bulky anonymous inner classes.
* **Streams API:** Processes collections (`List`, `Set`) using functional operations like `.filter()`, `.map()`, and `.collect()`.
* **`Optional<T>` Class:** A container object used to avoid `NullPointerException` cleanly.
* **Interface Enhancements:** Allowed `default` and `static` methods with bodies inside interfaces without breaking existing implementing classes.
* **New Date/Time API (`java.time`):** Introduced immutable, thread-safe `LocalDate`, `LocalTime`, and `LocalDateTime` to replace `java.util.Date`.

### How to Explain in an Interview
> *"Java 8 was the biggest turning point in Java history because it introduced functional programming via Lambda expressions and the Streams API, added `Optional` to handle nulls safely, allowed `default` and `static` methods in interfaces, and replaced `Date` with the immutable `java.time` API."*

### Simple Java 8 Code Example
```java
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Java8Demo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Tejas", "Amit", "Tanvi", "Riya");

        // 1. Streams + Lambda
        List<String> tNames = names.stream()
                                   .filter(n -> n.startsWith("T"))
                                   .map(String::toUpperCase)
                                   .collect(Collectors.toList());
        System.out.println("Filtered Names: " + tNames);

        // 2. Optional
        Optional<String> emptyOpt = Optional.ofNullable(null);
        System.out.println("Optional Value: " + emptyOpt.orElse("Default User"));

        // 3. New Date/Time API
        LocalDate date = LocalDate.of(2026, 12, 21);
        System.out.println("Date: " + date);
    }
}
```

### Output
```text
Filtered Names: [TEJAS, TANVI]
Optional Value: Default User
Date: 2026-12-21
```

### Code Explanation (Point-Wise)
* **`.filter(n -> n.startsWith("T"))`:** Uses a Lambda expression to keep only names starting with `"T"`.
* **`.map(String::toUpperCase)`:** Uses a method reference to convert each matching name to uppercase.
* **`emptyOpt.orElse("Default User")`:** Returns a safe fallback value instead of throwing `NullPointerException`.

---

## 3. Java 11 (LTS — September 2018 | Update `11.0.33.1`)

### Key Points
* **`var` Keyword (from Java 10, first LTS in 11):** Local variable type inference (`var name = "Tejas";`)—still strongly typed at compile time.
* **New `String` Methods:** Added `.isBlank()`, `.lines()`, `.strip()`, and `.repeat(n)`.
* **Collection Factory Methods (`List.of()`, `Set.of()`, `Map.of()` — from Java 9):** Creates unmodifiable collections in one line.
* **Standard `HttpClient`:** Built-in modern HTTP client supporting HTTP/2 and asynchronous calls (replacing `HttpURLConnection`).
* **Single-File Source Execution:** Run `java Hello.java` directly without manually running `javac` first.

### How to Explain in an Interview
> *"Java 11 was the next major LTS after Java 8. It brought local type inference with `var`, useful `String` utility methods like `isBlank()` and `strip()`, unmodifiable collection factories like `List.of()`, a built-in `HttpClient`, and the ability to run single `.java` files directly."*

### Simple Java 11 Code Example
```java
import java.util.List;

public class Java11Demo {
    public static void main(String[] args) {
        // Local variable type inference with 'var'
        var text = "   Java 11   ";
        var blankText = "   ";

        // New String methods
        System.out.println("Stripped: '" + text.strip() + "'");
        System.out.println("Is blank? " + blankText.isBlank());
        System.out.println("Repeated: " + "Hi! ".repeat(3));

        // Unmodifiable List.of()
        var items = List.of("Core", "Streams", "HTTP");
        System.out.println("Items: " + items);
    }
}
```

### Output
```text
Stripped: 'Java 11'
Is blank? true
Repeated: Hi! Hi! Hi! 
Items: [Core, Streams, HTTP]
```

### Code Explanation (Point-Wise)
* **`var text = "   Java 11   ";`:** Compiler automatically infers `String` as the static type of `text`.
* **`text.strip()` & `blankText.isBlank()`:** `strip()` trims Unicode whitespace cleanly, while `isBlank()` returns `true` for empty or whitespace-only strings.
* **`List.of(...)`:** Creates an unmodifiable list in one concise call.

---

## 4. Java 17 (LTS — September 2021 | Update `17.0.21.1`)

### Key Points
* **`record` Classes:** One-line immutable data classes (`record Student(int id, String name) {}`) that automatically generate constructor, getters (`id()`, `name()`), `equals()`, `hashCode()`, and `toString()`.
* **`sealed` Classes & Interfaces:** Restricts which subclasses can inherit from a parent class (`sealed class Shape permits Circle, Square`).
* **Text Blocks (`"""`):** Multi-line strings without messy `\n` and `+` concatenation (great for JSON/SQL).
* **`switch` Expressions (`->`):** `switch` can return a value directly without `break` statements.
* **Pattern Matching for `instanceof`:** Checks the type and casts the variable in one step (`if (obj instanceof String s)`).

### How to Explain in an Interview
> *"Java 17 focused heavily on reducing boilerplate and improving data modeling. Its key additions include `record` for concise immutable data classes, `sealed` classes to control inheritance hierarchies, multi-line text blocks, `switch` expressions, and pattern matching for `instanceof`."*

### Simple Java 17 Code Example
```java
// Sealed hierarchy: ONLY Circle and Square can implement Shape
sealed interface Shape permits Circle, Square {}

// Records: One-line immutable data classes
record Circle(double radius) implements Shape {}
record Square(double side) implements Shape {}

public class Java17Demo {
    static double calculateArea(Shape shape) {
        // Pattern matching for instanceof (no manual cast needed)
        if (shape instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        } else if (shape instanceof Square s) {
            return s.side() * s.side();
        }
        return 0;
    }

    public static void main(String[] args) {
        Shape s = new Square(5);

        // Text Block (multi-line string)
        String report = """
                Shape Report
                ------------
                Area: %.2f
                """.formatted(calculateArea(s));

        System.out.println(report);
    }
}
```

### Output
```text
Shape Report
------------
Area: 25.00
```

### Code Explanation (Point-Wise)
* **`sealed interface Shape permits Circle, Square`:** Blocks any unauthorized class from implementing `Shape`.
* **`record Square(double side)`:** Automatically generates `final` class, `private final double side`, constructor, `side()`, `equals()`, `hashCode()`, and `toString()`.
* **`if (shape instanceof Square s)`:** Checks type and binds variable `s` in one step without `(Square) shape`.

---

## 5. Java 21 (LTS — September 2023 | Update `21.0.13.1`)

### Key Points
* **Virtual Threads (Project Loom):** Lightweight threads managed by the JVM instead of the OS—allowing applications to handle millions of concurrent tasks without heavy thread-pool overhead.
* **Pattern Matching for `switch`:** Allows switching directly on object types and `null` (`case Integer i -> ...`, `case String s -> ...`).
* **Record Patterns:** Deconstructs a `record`'s fields directly inside `if` or `switch` (`case Student(int id, String name) -> ...`).
* **Sequenced Collections:** Added unified methods like `.getFirst()`, `.getLast()`, and `.reversed()` across `List`, `Deque`, and `LinkedHashSet`.

### How to Explain in an Interview
> *"Java 21 revolutionized concurrency with Virtual Threads, enabling massive scalability with simple blocking-style code. It also introduced Pattern Matching for `switch`, Record Patterns for clean data deconstruction, and Sequenced Collections with `getFirst()` and `getLast()`."*

### Simple Java 21 Code Example
```java
import java.util.List;

record User(int id, String name) {}

public class Java21Demo {
    static String describe(Object obj) {
        // Pattern matching for switch + Record Pattern deconstruction
        return switch (obj) {
            case null -> "Null input";
            case User(int id, String name) -> "User #" + id + ": " + name;
            case String s -> "String: " + s;
            default -> "Other object";
        };
    }

    public static void main(String[] args) throws Exception {
        // Sequenced Collections: getFirst() & getLast()
        var list = List.of("First", "Middle", "Last");
        System.out.println("First: " + list.getFirst() + ", Last: " + list.getLast());

        // Record Pattern in switch
        System.out.println(describe(new User(23, "Tejas")));

        // Virtual Thread
        Thread vt = Thread.startVirtualThread(() -> System.out.println("Running on Virtual Thread!"));
        vt.join();
    }
}
```

### Output
```text
First: First, Last: Last
User #23: Tejas
Running on Virtual Thread!
```

### Code Explanation (Point-Wise)
* **`list.getFirst()` & `list.getLast()`:** Standardized methods in `SequencedCollection` so you no longer need `list.get(list.size() - 1)`.
* **`case User(int id, String name)`:** Unpacks `id` and `name` directly out of the `User` record inside `switch`.
* **`Thread.startVirtualThread(...)`:** Launches a lightweight JVM-managed virtual thread.

---

## 6. Java 25 (Current LTS — September 16, 2025 | Update `25.0.5.1`)

### Key Points
* **Compact Source Files & Instance `main()` Methods:** No need to wrap simple programs in `public class` or write `public static void main(String[] args)`—you can simply write `void main() { IO.println("Hello"); }`.
* **Stream Gatherers (`Stream.gather()`):** Lets you build custom intermediate stream operations (such as sliding windows or fixed-size batches) beyond `map()` and `filter()`.
* **Scoped Values (`ScopedValue`):** A safer, faster, immutable replacement for `ThreadLocal` built for sharing data across thousands of Virtual Threads.
* **Flexible Constructor Bodies:** Lets you run validation or helper calculations *before* calling `super(...)` or `this(...)` in a constructor.
* **Virtual Threads Without Pinning & Generational ZGC:** Fixed `synchronized` thread-pinning issues for Virtual Threads and made Generational ZGC faster and lighter.

### How to Explain in an Interview
> *"Java 25 (`25.0.5.1`) is the current Long-Term Support release. It simplifies Java syntax with compact source files and instance `main` methods, adds custom Stream Gatherers to the Streams API, introduces Scoped Values as a safer alternative to `ThreadLocal` for virtual threads, allows validation statements before `super()` in constructors, and removes virtual thread pinning inside `synchronized` blocks."*

### Simple Java 25 Code Example (Compact Source File + Stream Gatherers)
```java
import java.util.List;
import java.util.stream.Gatherers;

// Java 25: No 'public class' or 'String[] args' needed!
void main() {
    var numbers = List.of(1, 2, 3, 4, 5, 6);

    // Group elements into fixed windows of size 2
    var pairs = numbers.stream()
                       .gather(Gatherers.windowFixed(2))
                       .toList();

    IO.println("Paired batches: " + pairs);
}
```

### Output
```text
Paired batches: [[1, 2], [3, 4], [5, 6]]
```

### Code Explanation (Point-Wise)
* **`void main()` & `IO.println(...)`:** Compact source files remove `public class` and `public static void main(String[] args)` boilerplate for concise programs.
* **`.gather(Gatherers.windowFixed(2))`:** A built-in Stream Gatherer that groups a stream into fixed batches of size 2 (`[[1, 2], [3, 4], [5, 6]]`).

---

## 7. Java 27 (Latest Feature Release — September 15, 2026 | Update `27.0.1.1`)

### Key Points
* **Compact Object Headers by Default (JEP 534):** Shrinks HotSpot object headers on 64-bit JVMs from 96–128 bits down to **64 bits**, reducing heap memory usage and improving performance automatically with zero code changes.
* **G1 as Default GC in All Environments (JEP 523):** Makes G1 the default Garbage Collector even on small single-CPU or low-memory containers (previously Java fell back to Serial GC on small machines).
* **Post-Quantum Hybrid Key Exchange for TLS 1.3 (JEP 527):** Protects HTTPS/TLS connections against future quantum computer attacks automatically (`X25519MLKEM768`).
* **JFR In-Process Data Redaction (JEP 536):** Automatically hides sensitive values like passwords, tokens, and secrets (`[REDACTED]`) inside Java Flight Recorder diagnostic logs before they leave the JVM.
* **Key Preview Features (`--enable-preview`):**
  * **Primitive Types in Patterns (JEP 532 — 5th Preview):** Allows `instanceof` and `switch` to work directly with primitives like `int`, `long`, and `double`.
  * **Lazy Constants (JEP 531 — 3rd Preview):** Lets `final`-like values initialize lazily on first `.get()` call while still getting JVM constant optimizations.
  * **Structured Concurrency (JEP 533 — 7th Preview):** Treats a group of concurrent virtual threads/subtasks as a single unit of work so if one fails, the others cancel cleanly.
  * **PEM Encodings API (JEP 538 — 3rd Preview):** Built-in API to read and write cryptographic keys/certificates in PEM format without third-party libraries.

### How to Explain in an Interview
> *"Java 27 is the latest feature release (`27.0.1.1`). Its biggest production upgrades require zero code changes: Compact Object Headers are now on by default to shrink heap usage, G1 is the default garbage collector across all machine sizes, TLS 1.3 uses post-quantum hybrid key exchange, and Java Flight Recorder automatically redacts passwords and secrets. On the language side, it continues refining primitive pattern matching, lazy constants, and structured concurrency."*

### Simple Java 27 Preview Code Example (Primitive Pattern Matching)
```java
// Run with: javac --release 27 --enable-preview PrimPatternDemo.java && java --enable-preview PrimPatternDemo
public class PrimPatternDemo {
    static void checkNumber(long value) {
        // Java 27 Preview: 'instanceof' checks if a 'long' safely fits inside an 'int'
        if (value instanceof int safeInt) {
            System.out.println("Fits in int: " + safeInt);
        } else {
            System.out.println("Too large for int: " + value);
        }
    }

    public static void main(String[] args) {
        checkNumber(42L);
        checkNumber(3_000_000_000L);
    }
}
```

### Output
```text
Fits in int: 42
Too large for int: 3000000000
```

### Code Explanation (Point-Wise)
* **`value instanceof int safeInt`:** Checks whether the `long` value fits inside the range of an `int` without data loss, and automatically binds it to `safeInt`.
* **`3_000_000_000L`:** Exceeds `Integer.MAX_VALUE` (`2,147,483,647`), so the `instanceof int` check safely evaluates to `false`.

---

# Part 2: Complete Timeline (Every Java Version from 1.0 to 27)

Because Java has released a new version every 6 months since Java 9, most non-LTS features eventually roll up into the next LTS release (for example, features from 9 and 10 became part of Java 11 LTS; 12–16 rolled into Java 17 LTS; 18–20 rolled into Java 21 LTS; and 22–24 rolled into Java 25 LTS).

## 8. Legacy Era: Java 1.0 to Java 7 (1996–2011)

* **Java 1.0 & 1.1 (1996–1997):** Core OOP, Applets, AWT, JDBC, Inner Classes, Reflection, RMI.
* **Java 1.2 / J2SE 1.2 (1998):** Collections Framework (`List`, `Set`, `Map`), `strictfp`, Swing GUI, JIT compiler.
* **Java 1.3 & 1.4 (2000–2002):** HotSpot JVM default, JNDI, `assert` keyword, Regular Expressions (`java.util.regex`), NIO (Non-blocking I/O), Exception chaining.
* **Java 5 / J2SE 5.0 (2004 — Major Milestone):** Generics (`<T>`), Enhanced `for-each` loop, Autoboxing/Unboxing, `enum`, `varargs` (`String...`), Annotations (`@Override`), `java.util.concurrent`.
* **Java 6 (2006):** JDBC 4.0, Scripting API, Compiler API, performance improvements.
* **Java 7 (2011):** Try-with-resources (`AutoCloseable`), Diamond operator (`new ArrayList<>()`), `String` in `switch`, Multi-catch (`catch (IOException | SQLException e)`), Underscores in numbers (`1_000_000`), NIO.2 (`Path`, `Files`).

---

## 9. Java 8 (LTS) → Java 11 (LTS): Versions 8, 9, 10, 11

* **Java 8 (LTS — Mar 2014):** Lambdas (`->`), Streams API, `Optional<T>`, `default`/`static` interface methods, `java.time` (`LocalDate`, `LocalDateTime`).
* **Java 9 (Sept 2017):** Module System (Project Jigsaw — `module-info.java`), JShell (interactive REPL), Immutable collection factories (`List.of()`, `Set.of()`, `Map.of()`), `private` methods in interfaces, Process API updates.
* **Java 10 (Mar 2018):** `var` keyword (local variable type inference), `List.copyOf()`, `Optional.orElseThrow()`, Container awareness in Docker.
* **Java 11 (LTS — Sept 2018):** Standard `HttpClient`, new `String` methods (`isBlank()`, `strip()`, `lines()`, `repeat()`), `var` inside lambda parameters, run single `.java` files directly (`java Hello.java`), ZGC (experimental).

---

## 10. Java 12 → Java 17 (LTS): Versions 12, 13, 14, 15, 16, 17

* **Java 12 (Mar 2019):** `switch` expressions (preview), `String.indent()`, `String.transform()`, `Files.mismatch()`, Compact Number Formatting.
* **Java 13 (Sept 2019):** Text Blocks (`"""` — preview), `yield` keyword in `switch` expressions.
* **Java 14 (Mar 2020):** `switch` expressions finalized, Helpful `NullPointerException` messages (tells you exact variable that was `null`), `record` (1st preview), Pattern Matching for `instanceof` (1st preview).
* **Java 15 (Sept 2020):** Text Blocks (`"""`) finalized, `sealed` classes (1st preview), Hidden Classes, ZGC production-ready.
* **Java 16 (Mar 2021):** `record` classes finalized, Pattern Matching for `instanceof` finalized (`if (obj instanceof String s)`), `Stream.toList()` shorthand, Unix-Domain Socket Channels.
* **Java 17 (LTS — Sept 2021):** `sealed` classes finalized (`permits`), Strongly encapsulated JDK internals, Enhanced Pseudo-Random Number Generators, Apple Silicon (M1/M2) support.

---

## 11. Java 18 → Java 21 (LTS): Versions 18, 19, 20, 21

* **Java 18 (Mar 2022):** UTF-8 as default charset across all OSs, Simple Web Server (`jwebserver` CLI tool), `@snippet` tag in JavaDoc.
* **Java 19 (Sept 2022):** Virtual Threads (1st preview), Structured Concurrency (incubator), Record Patterns (1st preview), Foreign Function & Memory API (preview).
* **Java 20 (Mar 2023):** Scoped Values (incubator), refinements to Virtual Threads, Record Patterns, and Pattern Matching for `switch`.
* **Java 21 (LTS — Sept 2023):** Virtual Threads finalized, Pattern Matching for `switch` finalized, Record Patterns finalized, Sequenced Collections (`getFirst()`, `getLast()`, `reversed()`), Generational ZGC.

---

## 12. Java 22 → Java 25 (Current LTS): Versions 22, 23, 24, 25

* **Java 22 (Mar 2024):** Unnamed Variables & Patterns (`_`) (e.g., `catch (Exception _)`), Foreign Function & Memory (FFM) API finalized (replaces JNI), Launch multi-file source programs directly (`java Main.java`).
* **Java 23 (Sept 2024):** Markdown comments in JavaDoc (`///`), ZGC generational mode made default, Primitive Types in Patterns (1st preview), Stream Gatherers (2nd preview).
* **Java 24 (Mar 2025):** Stream Gatherers (`Stream.gather()`) finalized, Class-File API finalized, Synchronize Virtual Threads without pinning finalized, Ahead-of-Time (AOT) Class Loading & Linking, Quantum-Resistant ML-KEM / ML-DSA cryptography, Security Manager permanently disabled.
* **Java 25 (Current LTS — Sept 16, 2025 | `25.0.5.1`):** Compact Source Files & Instance `main()` (`void main()`) finalized, Scoped Values finalized, Flexible Constructor Bodies (code before `super()`) finalized, Module Import Declarations (`import module java.base;`) finalized, Compact Object Headers (experimental/product option).

---

## 13. Post-LTS Latest Releases: Java 26 & Java 27 (2026)

* **Java 26 (Mar 17, 2026):**
  * **HTTP/3 support** in `HttpClient` (`HttpClient.Version.HTTP_3`).
  * **Prepare to Make `final` Mean `final` (JEP 500):** JVM warns when deep reflection mutates `final` fields.
  * **Applet API completely removed (JEP 504)** (`java.applet`, `JApplet` deleted).
  * **G1 GC throughput improved** via reduced synchronization (JEP 522) and AOT Object Caching with any GC (JEP 516).
* **Java 27 (Latest Feature Release — Sept 15, 2026 | `27.0.1.1`):**
  * **Compact Object Headers enabled by default (JEP 534)** (64-bit object headers shrink heap usage automatically).
  * **G1 as Default GC in all environments (JEP 523)** (even single-CPU / low-RAM containers).
  * **Post-Quantum Hybrid Key Exchange for TLS 1.3 (JEP 527)** (`X25519MLKEM768`).
  * **JFR In-Process Data Redaction (JEP 536)** (automatically masks passwords/tokens as `[REDACTED]`).
  * **Previews:** Lazy Constants (3rd preview), Primitive Types in Patterns (5th preview), Structured Concurrency (7th preview), PEM Encodings API (3rd preview).

---

## 14. Top Interview Questions & Answers on Java Versions

### Q1: What is the difference between an LTS release and a Feature release in Java?
* **Feature Release:** Released every **6 months** (March & September) with new features; supported for only **6 months** until the next version arrives (e.g., Java 26, Java 27).
* **LTS (Long-Term Support) Release:** Released every **2 years**; receives security patches and bug fixes for **5–8+ years** and is what companies deploy in production (**Java 8, 11, 17, 21, and 25**).

> **Interview Statement:**
> *"Java ships a feature release every six months with short-term support, and designates an LTS release every two years with multi-year support for enterprise production. Currently, Java 25 (`25.0.5.1`) is the latest LTS release and Java 27 (`27.0.1.1`) is the latest feature release."*

---

### Q2: How are Virtual Threads (Java 21/25) different from traditional Platform Threads?
* **Platform Threads:** Mapped 1-to-1 to OS threads (~1 MB stack memory each). Waiting on I/O blocks an expensive OS thread.
* **Virtual Threads:** Lightweight JVM-managed threads that unmount from their OS carrier thread during blocking I/O, enabling millions of concurrent tasks using standard synchronous code. Java 25 also eliminated thread pinning inside `synchronized` blocks.

> **Interview Statement:**
> *"Traditional platform threads wrap heavy OS threads and limit concurrency to a few thousand threads. Virtual threads are lightweight JVM-managed threads that unmount during blocking I/O, allowing millions of concurrent tasks with standard blocking code—and Java 25 removed pinning inside `synchronized` blocks."*

---

### Q3: What changed between Java 25 (LTS) and Java 27 (Latest)?
* **Java 25 (LTS):** Focused on developer productivity and concurrency APIs (Compact `void main()`, Stream Gatherers, Scoped Values, Flexible Constructor Bodies, no Virtual Thread pinning).
* **Java 26 & 27 (Feature Releases):** Focused on JVM efficiency and post-quantum security (Compact 64-bit Object Headers enabled by default, G1 default GC everywhere, Post-Quantum TLS 1.3, HTTP/3 in `HttpClient`, warning on reflective mutation of `final` fields, and JFR secret redaction).

> **Interview Statement:**
> *"Java 25 LTS focused on language simplicity and concurrency APIs like compact source files, Stream Gatherers, and Scoped Values, whereas Java 26 and 27 focused on zero-code-change JVM and security upgrades like Compact Object Headers by default, G1 everywhere, HTTP/3, Post-Quantum TLS 1.3, and JFR secret redaction."*
