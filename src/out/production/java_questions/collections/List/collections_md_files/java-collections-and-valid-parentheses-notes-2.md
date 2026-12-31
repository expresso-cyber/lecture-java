# <a id="top"></a>Java Collections, Stream API & Valid Parentheses Study Guide

A comprehensive, plain-English study guide covering Java `ArrayList`, `LinkedList`, `Vector`, `Stack`, iteration techniques, an expanded Stream API reference with code examples, and the Valid Parentheses algorithm—complete with formal definitions and practical explanations.

---

## Table of Contents
* [1. Understanding `ArrayList` & How Memory Works](#1-understanding-arraylist--how-memory-works)
* [2. All Ways to Loop (Iterate) Through a List](#2-all-ways-to-loop-iterate-through-a-list)
* [3. Java Stream API (Deep Dive & Common Methods)](#3-java-stream-api-deep-dive--common-methods)
* [4. Upcasting with `List` & Converting Arrays to Lists](#4-upcasting-with-list--converting-arrays-to-lists)
* [5. `ArrayList` vs. `LinkedList` vs. `Vector` (Detailed Comparison)](#5-arraylist-vs-linkedlist-vs-vector-detailed-comparison)
* [6. Complete, Bug-Free Java Code](#6-complete-bug-free-java-code)
* [7. Step-by-Step Code Walkthroughs](#7-step-by-step-code-walkthroughs)
* [8. Summary of Key Fixes Made](#8-summary-of-key-fixes-made)

---

## <a id="1-understanding-arraylist--how-memory-works"></a>1. Understanding `ArrayList` & How Memory Works

> **Definition — `ArrayList`:**  
> `ArrayList` is a resizable, ordered collection class in the `java.util` package that implements the `List` interface and stores elements inside a dynamically resizing internal array.

> **Definition — Contiguous Memory:**  
> Contiguous memory is a memory allocation method where data elements are stored right next to each other in a single, unbroken block of adjacent memory addresses.

### Detailed Explanation
* **What it is:** An `ArrayList` stores a group of similar objects (for example, `ArrayList<Integer>` stores integers, and `ArrayList<String>` stores text). Unlike a standard Java array (`int[]`), you do not need to pick a fixed size when creating it—it grows and shrinks automatically as you add or remove items.
* **How it works under the hood:** Internally, an `ArrayList` uses a regular Java array. When you create an empty `ArrayList`, Java allocates a default capacity (usually 10 slots). Once those 10 slots fill up and you add an 11th item, Java automatically creates a new, larger array (roughly 1.5× the old size), copies the existing elements over, and drops the old array.
* **Why contiguous memory matters:**
  * **Fast reading — O(1):** Because items sit side-by-side in adjacent memory slots, Java can jump straight to any index (`arr.get(500)`) using simple math (`startAddress + 500 * slotSize`) without scanning earlier elements.
  * **Slower middle insertions/deletions — O(n):** If you insert or remove an item at index `0`, every single item after it has to shift one spot right or left to keep the memory block unbroken.

[↑ Back to Top](#top)

---

## <a id="2-all-ways-to-loop-iterate-through-a-list"></a>2. All Ways to Loop (Iterate) Through a List

> **Definition — Iteration:**  
> Iteration is the process of stepping through a collection of elements one by one to read, inspect, or perform an action on each item.

Choosing the right loop depends on whether you need the index, want to modify the list while looping, or just want clean, readable code:

1. **Standard `for` loop (`for (int i = 0; i < arr.size(); i++)`)**
   * **Definition:** A counter-controlled loop that initializes a numeric index, checks a condition before each step, and updates the counter after each cycle.
   * **Best used when:** You need the exact index position (for example, comparing `arr.get(i)` with `arr.get(i + 1)`) or want to loop backward using indices.

2. **`while` loop (`while (p < arr.size())`)**
   * **Definition:** An entry-controlled loop that repeatedly executes a block of code as long as a given boolean condition evaluates to `true`.
   * **Best used when:** The stopping condition depends on dynamic logic rather than a simple `0` to `size - 1` count.

3. **`do-while` loop (`do { ... } while (x < arr.size());`)**
   * **Definition:** An exit-controlled loop that executes its code block **first** and checks the boolean condition **at the end**, guaranteeing at least one execution.
   * **Important safety rule:** Always guard a `do-while` loop with `if (!arr.isEmpty())` before calling `arr.get(0)`. If the list is empty (`size == 0`), `arr.get(0)` will execute before the condition is checked and crash with an `IndexOutOfBoundsException`.

4. **Enhanced `for` loop / For-Each loop (`for (int num : arr)`)**
   * **Definition:** A simplified loop syntax in Java designed to traverse every element in an array or `Iterable` collection sequentially without managing an index variable.
   * **Terminology note:** Java does **not** have a `for-in` loop (that syntax belongs to JavaScript and Python). In Java, `num` holds the **actual value** from `arr`—never pass `num` into `arr.get(num)`!

5. **`.forEach()` method (`arr.forEach(num -> System.out.println(num))`)**
   * **Definition:** A default method on the `Iterable` interface (introduced in Java 8) that accepts a functional `Consumer` (lambda expression) and applies that action to every element in the collection.

6. **`Iterator` (`Iterator<Integer> itr = arr.iterator()`)**
   * **Definition:** A universal cursor interface in `java.util` that provides a standardized way to traverse any collection forward one element at a time and safely remove elements during traversal.
   * **Key methods:**
     * `itr.hasNext()` returns `true` if there is at least one more item ahead.
     * `itr.next()` moves the cursor forward and returns that item.
     * `itr.remove()` safely deletes the last returned item without throwing a `ConcurrentModificationException`.

7. **`ListIterator` (`ListIterator<Integer> listItr = arr.listIterator()`)**
   * **Definition:** A bidirectional sub-interface of `Iterator` exclusively for `List` implementations (`ArrayList`, `LinkedList`, `Vector`) that allows traversing both forward and backward, as well as modifying or inserting elements during iteration.
   * **Key methods:** Supports forward movement (`hasNext()`, `next()`), backward movement (`hasPrevious()`, `previous()`), index lookups (`nextIndex()`, `previousIndex()`), and replacing items (`set(E e)`).

[↑ Back to Top](#top)

---

## <a id="3-java-stream-api-deep-dive--common-methods"></a>3. Java Stream API (Deep Dive & Common Methods)

> **Definition — Java Stream (`java.util.stream.Stream`):**  
> A `Stream` is a sequence of elements supporting sequential and parallel aggregate operations. It is an **interface** (not a data structure or class) that processes data on-the-fly from a source without modifying the original collection.

> **Definition — Lazy vs. Eager Evaluation:**  
> * **Intermediate Operations (Lazy):** Operations that return a new `Stream` and do not execute any data processing until a terminal operation is invoked.  
> * **Terminal Operations (Eager):** Operations that trigger the execution of all queued intermediate operations, close the stream, and produce a final result or side effect.

### How a Stream Pipeline Works
Think of a Stream as a factory assembly line with three stages:
1. **Source:** Create the stream from a collection (`arr.stream()`).
2. **Intermediate Operations:** Attach processing stations (`.filter()`, `.map()`, `.sorted()`).
3. **Terminal Operation:** Press the start button (`.toList()`, `.collect()`, `.count()`, `.forEach()`) to run the pipeline and collect the output.

### Common Stream Methods Reference

#### A. Intermediate Operations (Return a new `Stream`)

| Method | Definition & Plain-English Purpose | Example (`nums = [10, 203, 30, 40, 50, 35, 30]`) | Result in Pipeline |
| :--- | :--- | :--- | :--- |
| **`.filter(Predicate)`** | Evaluates a boolean condition on each element and keeps only those that return `true`. | `nums.stream().filter(n -> n > 35)` | `203, 40, 50` |
| **`.map(Function)`** | Applies a transformation function to every element, mapping it to a new value or data type. | `nums.stream().map(n -> n * 2)` | `20, 406, 60, 80, 100, 70, 60` |
| **`.distinct()`** | Filters out duplicate elements by comparing them with `.equals()`. | `nums.stream().distinct()` | `10, 203, 30, 40, 50, 35` |
| **`.sorted()`** | Orders elements according to their natural order (or a custom `Comparator`). | `nums.stream().sorted()` | `10, 30, 30, 35, 40, 50, 203` |
| **`.limit(long n)`** | Truncates the stream so it contains no more than the first `n` elements. | `nums.stream().limit(3)` | `10, 203, 30` |
| **`.skip(long n)`** | Discards the first `n` elements and passes the remaining elements forward. | `nums.stream().skip(4)` | `50, 35, 30` |
| **`.peek(Consumer)`** | Performs a non-interfering action (like logging) on each element as it flows through the pipeline without altering it. | `nums.stream().peek(System.out::println)` | Passes all elements through unchanged |
| **`.flatMap(Function)`** | Transforms each element into a stream and flattens multiple nested streams into a single continuous stream. | `listOfLists.stream().flatMap(List::stream)` | Single combined stream of integers |

#### B. Terminal Operations (End the Stream & Return a Result)

| Method | Definition & Plain-English Purpose | Example | Return Type & Output |
| :--- | :--- | :--- | :--- |
| **`.toList()`** *(Java 16+)* | Accumulates stream elements into an **unmodifiable** `List`. | `nums.stream().filter(n -> n % 2 == 0).toList()` | `List<Integer>` → `[10, 30, 40, 50, 30]` |
| **`.collect(Collectors.toList())`** | Performs a mutable reduction, gathering stream elements into a standard modifiable `ArrayList`. | `nums.stream().filter(n -> n % 2 != 0).collect(Collectors.toList())` | `List<Integer>` → `[203, 35]` |
| **`.collect(Collectors.toSet())`** | Gathers stream elements into a `HashSet`, automatically eliminating duplicates. | `nums.stream().collect(Collectors.toSet())` | `Set<Integer>` → `[50, 35, 203, 40, 10, 30]` |
| **`.count()`** | Returns the total number of elements remaining in the stream. | `nums.stream().filter(n -> n > 30).count()` | `long` → `4` |
| **`.forEach(Consumer)`** | Executes a terminal action on each element of the stream. | `nums.stream().forEach(System.out::println)` | `void` (prints each number) |
| **`.findFirst()`** | Returns an `Optional` describing the first element of the stream (or empty `Optional` if stream is empty). | `nums.stream().filter(n -> n > 35).findFirst()` | `Optional<Integer>` → `Optional[203]` |
| **`.anyMatch(Predicate)`** | Short-circuiting check that returns `true` if **at least one** element satisfies the condition. | `nums.stream().anyMatch(n -> n == 203)` | `boolean` → `true` |
| **`.allMatch(Predicate)`** | Short-circuiting check that returns `true` only if **all** elements satisfy the condition. | `nums.stream().allMatch(n -> n > 0)` | `boolean` → `true` |
| **`.noneMatch(Predicate)`** | Short-circuiting check that returns `true` if **zero** elements satisfy the condition. | `nums.stream().noneMatch(n -> n < 0)` | `boolean` → `true` |
| **`.reduce(identity, BinaryOperator)`** | Repeatedly combines stream elements using an associative accumulation function to produce a single summary value. | `nums.stream().reduce(0, (a, b) -> a + b)` | `Integer` → `398` (sum of all items) |

[↑ Back to Top](#top)

---

## <a id="4-upcasting-with-list--converting-arrays-to-lists"></a>4. Upcasting with `List` & Converting Arrays to Lists

> **Definition — `List` Interface:**  
> `List` (`java.util.List`) is an ordered collection interface (also known as a sequence) that allows duplicate elements and gives precise positional control over where each element is inserted and accessed via zero-based indexing.

> **Definition — Upcasting:**  
> Upcasting is assigning an object of a specific subclass or implementing class (such as `ArrayList`) to a reference variable of its parent class or interface (such as `List`).

### A. Why Upcast to `List`?
* **Syntax:**
  ```java
  List<Integer> list = new ArrayList<>();
  ```
* **Why this is best practice:** By declaring the variable type as the `List` interface instead of `ArrayList`, your code depends only on the general `List` contract. If you later switch `new ArrayList<>()` to `new LinkedList<>()` on that single line, the rest of your program compiles and runs without changes.

### B. Converting a Normal Array (`Integer[]`) to a `List<Integer>`
* **Why casting fails:** You **cannot** convert `Integer[]` to `List<Integer>` using implicit or explicit casting (e.g., `(List<Integer>) myArray` causes a compile-time error) because arrays and `List` objects have completely separate type hierarchies in Java.
* **Three proper ways to convert an array to a `List`:**
  1. **`Arrays.asList(array)`:** Returns a **fixed-size** list backed directly by the original array. You can update values with `.set()`, but calling `.add()` or `.remove()` throws an `UnsupportedOperationException`.
  2. **`List.of(array)` (Java 9+):** Returns a strictly **unmodifiable** list (no adding, removing, or updating, and no `null` elements allowed).
  3. **`new ArrayList<>(Arrays.asList(array))`:** Creates a brand-new, **fully resizable** `ArrayList` copy where `.add()` and `.remove()` work normally.

[↑ Back to Top](#top)

---

## <a id="5-arraylist-vs-linkedlist-vs-vector-detailed-comparison"></a>5. `ArrayList` vs. `LinkedList` vs. `Vector` (Detailed Comparison)

> **Definition — `LinkedList`:**  
> `LinkedList` is a linear collection class in `java.util` implemented as a **doubly-linked list**, where each element is wrapped in a separate `Node` object holding the data along with memory references (pointers) to both the **previous** and **next** nodes.

> **Definition — `Vector`:**  
> `Vector` is a legacy resizable-array implementation of the `List` interface in `java.util` whose methods are **synchronized** (thread-safe), meaning only one thread can execute a method on a given `Vector` instance at a time.

> **Definition — `Stack`:**  
> `Stack` is a legacy subclass of `Vector` in `java.util` that represents a **Last-In, First-Out (LIFO)** collection of objects, providing operations to `push` (insert) and `pop` (remove) elements from the top of the stack.

### Side-by-Side Comparison

| Feature | `ArrayList` | `LinkedList` | `Vector` |
| :--- | :--- | :--- | :--- |
| **Internal Data Structure** | Resizable dynamic array. | **Doubly-linked list** of individual node objects. | Resizable dynamic array. |
| **Memory Layout** | **Contiguous memory** (elements sit side-by-side in adjacent memory slots). | **Non-contiguous memory** (nodes sit anywhere in memory; each node holds the value plus references to both **next** and **previous** nodes, with `null` at both ends). | **Contiguous memory** (same internal array layout as `ArrayList`). |
| **Access by Index (`get(i)`)** | **Very Fast — O(1)** (direct memory address calculation). | **Slow — O(n)** (must walk node-by-node from the start or end). | **Very Fast — O(1)** (slightly slower than `ArrayList` due to lock checks). |
| **Insert / Delete at Start or Middle** | **Slow — O(n)** (must shift subsequent elements left or right). | **Fast — O(1)** once positioned at the node (just updates `next` and `prev` pointers). | **Slow — O(n)** (must shift elements). |
| **Thread Safety** | **Non-synchronized** (not thread-safe). | **Non-synchronized** (not thread-safe). | **Synchronized** (thread-safe—methods are locked so only one thread accesses it at a time). |
| **Modern Usage** | Default choice for 90% of list use cases. | Use when implementing queues/deques (`ArrayDeque` is often even faster) or frequent head/tail edits. | **Legacy class** (avoid in new code; use `Collections.synchronizedList(...)` or `CopyOnWriteArrayList` if thread safety is needed). |

> **Terminology Clarification (`non-synchronized` vs. `asynchronous`):**  
> `ArrayList` is **non-synchronized**, not *asynchronous*.  
> * **Synchronized / Non-synchronized** describes **thread safety**—whether multiple threads are blocked from modifying the same list simultaneously.  
> * **Asynchronous** describes **execution flow**—starting a task in the background and moving on without waiting for it to finish (like `CompletableFuture` in Java).

[↑ Back to Top](#top)

---

## <a id="6-complete-bug-free-java-code"></a>6. Complete, Bug-Free Java Code

```java
package collections;

import java.util.*;
import java.util.stream.Collectors;

public class ArrayListDemo {
    public static void main(String[] args) {
        // 1. Creating and populating an ArrayList
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(203);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(35);

        System.out.println("Original List: " + arr);

        // Creating two ArrayLists to separate odd and even numbers
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        // 2. Standard for loop
        System.out.println("*************** Standard for loop **************");
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) % 2 == 0) {
                even.add(arr.get(i));
            } else {
                odd.add(arr.get(i));
            }
        }
        System.out.println("Odd: " + odd);
        System.out.println("Even: " + even);

        // 3. while loop
        System.out.println("*************** while loop **************");
        int p = 0;
        while (p < arr.size()) {
            System.out.println(arr.get(p));
            p++;
        }

        // 4. do-while loop (Safely guarded against an empty list)
        System.out.println("*************** do-while loop **************");
        if (!arr.isEmpty()) {
            int x = 0;
            do {
                System.out.println(arr.get(x));
                x++;
            } while (x < arr.size());
        }

        // 5. Enhanced for loop (for-each)
        // Fixed: 'num' is the actual value, not an index, so we print 'num' directly
        System.out.println("*************** Enhanced for loop **************");
        for (int num : arr) {
            System.out.println(num);
        }

        // 6. .forEach() method with Lambda (Java 8+)
        System.out.println("*************** .forEach() method **************");
        arr.forEach(num -> System.out.println(num));

        // 7. Iterator (Forward only)
        System.out.println("*************** Iterator **************");
        Iterator<Integer> itr = arr.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 8. ListIterator (Forward and Backward)
        System.out.println("*************** ListIterator **************");
        ListIterator<Integer> listItr = arr.listIterator();
        while (listItr.hasNext()) {
            System.out.println(listItr.next());
        }

        System.out.println("--- Iterating Backwards ---");
        while (listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }

        // 9. Stream API (Java 8+)
        System.out.println("*************** Stream API **************");

        // Filter even numbers (Java 16+ unmodifiable list)
        List<Integer> evenNums = arr.stream()
                                    .filter(i -> i % 2 == 0)
                                    .toList();
        System.out.println("Even (Stream): " + evenNums);

        // Filter odd numbers (Java 8+ mutable list)
        List<Integer> oddNums = arr.stream()
                                   .filter(i -> i % 2 != 0)
                                   .collect(Collectors.toList());
        System.out.println("Odd (Stream): " + oddNums);

        // Filter even numbers and multiply each by 2
        List<Integer> doubleEvenNums = arr.stream()
                                          .filter(i -> i % 2 == 0)
                                          .map(i -> i * 2)
                                          .collect(Collectors.toList());
        System.out.println("Doubled Evens: " + doubleEvenNums);

        // Filter odd numbers and multiply each by 3
        List<Integer> tripleOddNums = arr.stream()
                                         .filter(i -> i % 2 != 0)
                                         .map(i -> i * 3)
                                         .collect(Collectors.toList());
        System.out.println("Tripled Odds: " + tripleOddNums);

        // Additional Stream examples: sorted, distinct, count, reduce, anyMatch
        List<Integer> sortedNums = arr.stream()
                                      .distinct()
                                      .sorted()
                                      .toList();
        System.out.println("Sorted Unique: " + sortedNums);

        long countGreaterThan30 = arr.stream()
                                     .filter(i -> i > 30)
                                     .count();
        System.out.println("Count > 30: " + countGreaterThan30);

        int totalSum = arr.stream()
                          .reduce(0, (a, b) -> a + b);
        System.out.println("Total Sum: " + totalSum);

        boolean has203 = arr.stream()
                            .anyMatch(i -> i == 203);
        System.out.println("Contains 203?: " + has203);

        // 10. Testing Valid Parentheses
        System.out.println("*************** isValidParenthesis method **************");
        System.out.println(isValidParenthesis1("{[]}"));     // true
        System.out.println(isValidParenthesis1("{[]}()"));   // true
        System.out.println(isValidParenthesis1("(){[]}"));   // true
        System.out.println(isValidParenthesis1("([)]"));     // false
        System.out.println(isValidParenthesis1("((("));      // false
        System.out.println(isValidParenthesis1(null));       // false

        // 11. Stack Class (Last-In, First-Out)
        System.out.println("*************** Stack Class **************");
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(13);
        stack.push(16);
        stack.push(11);
        stack.push(199);
        System.out.println("Stack contents: " + stack);
    }

    // Valid Parentheses (LeetCode #20)
    static boolean isValidParenthesis1(String str) {
        if (str == null) return false;
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '{' || ch == '[' || ch == '(') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == '}' && top != '{') ||
                    (ch == ')' && top != '(') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
```

[↑ Back to Top](#top)

---

## <a id="7-step-by-step-code-walkthroughs"></a>7. Step-by-Step Code Walkthroughs

### A. Why the Enhanced `for` Loop Was Fixed
* **What happened originally:** In `for (int j : arr)`, Java automatically pulls each element value out of `arr` and stores it in `j`. On the first iteration, `j` equals `10`. Calling `arr.get(10)` tried to read index `10` (the 11th element) in a list that only has 6 elements (indices `0` through `5`), crashing with an `IndexOutOfBoundsException`.
* **The fix:** Print `num` directly (`System.out.println(num);`) because it already contains the element's value.

### B. How `ListIterator` Walks Forward and Backward
1. When you call `arr.listIterator()`, an invisible cursor starts just **before** index `0`.
2. Each call to `listItr.next()` moves the cursor forward over one element and returns it (`10 -> 203 -> 30 -> 40 -> 50 -> 35`).
3. Once that first `while` loop finishes, the cursor is sitting at the **very end** of the list.
4. Calling `while (listItr.hasPrevious())` right afterward moves that same cursor backward step-by-step from the end back to index `0` (`35 -> 50 -> 40 -> 30 -> 203 -> 10`).

### C. How `isValidParenthesis1` Works (Step-by-Step)
A `Stack` works like a **stack of plates** (Last-In, First-Out): the last plate placed on top is always the first one removed.

1. **Null Guard (`if (str == null) return false;`):** Runs before `str.toCharArray()` so passing `null` safely returns `false` instead of throwing a `NullPointerException`.
2. **Opening Brackets (`(`, `[`, `{`):** Whenever an opening bracket appears, `stack.push(ch)` places it on top of the stack to wait for its matching closing partner.
3. **Closing Brackets (`)`, `]`, `}`):**
   * `if (stack.isEmpty()) return false;` catches closing brackets that have no opening partner before them (such as `")"` or `"())"`), preventing an `EmptyStackException`.
   * `char top = stack.pop();` removes and grabs the most recent unclosed opening bracket from the top of the stack.
   * The `if` check verifies that the closing bracket matches `top` (for example, `'}'` must pair with `'{'`). If they mismatch (like `"(]"`), it immediately returns `false`.
4. **Final Check (`return stack.isEmpty();`):** Once we finish reading every character, the stack must be empty. If any opening brackets remain inside (like `"((("`), they were never closed, so the method returns `false`.

[↑ Back to Top](#top)

---

## <a id="8-summary-of-key-fixes-made"></a>8. Summary of Key Fixes Made

1. **Fixed Enhanced `for` Loop Bug:** Replaced `arr.get(j)` with `System.out.println(num)` to prevent an `IndexOutOfBoundsException`.
2. **Guarded `do-while` Loop:** Added `if (!arr.isEmpty())` so an empty list does not trigger `arr.get(0)` and crash.
3. **Corrected Java Terminology:**
   * Fixed spelling from *"contagious"* to **contiguous** memory.
   * Clarified that `List` and `Stream` are **interfaces**, not classes.
   * Clarified that Java uses an **enhanced `for` loop**, not a `for-in` loop.
   * Updated `LinkedList` notes to accurately describe its **doubly-linked** node structure (`next` and `previous` references).
   * Replaced *"asynchronous"* with **non-synchronized** when comparing `ArrayList` to `Vector`.
4. **Commented All Prose Notes:** Ensured all explanatory text is properly formatted in Markdown so the Java code block compiles cleanly without syntax errors.

[↑ Back to Top](#top)
