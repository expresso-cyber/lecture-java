# <a id="top"></a>Java Collections, Stream API & Valid Parentheses Study Guide

A complete, easy-to-understand study guide written in simple Indian English. Every concept has a straightforward definition, a clear real-life explanation, and clean, bug-free Java code ready for interviews and exams.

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

> **Simple Definition — `ArrayList`:**  
> `ArrayList` is like a flexible, expandable box in Java where you can store a group of similar items (like numbers or names). Unlike a normal array where the size is fixed forever, an `ArrayList` automatically grows bigger when you add more items and shrinks when you remove them.

> **Simple Definition — Contiguous Memory:**  
> Contiguous memory means storing items side-by-side in continuous, back-to-back memory slots without any empty gaps in between—just like reserved seats in one single row of a cinema hall.

### Detailed Explanation
* **Why we use `ArrayList`:** In a normal Java array (`int[] arr = new int[5]`), you must fix the size at the start. If you try to add a 6th item, it throws an error. `ArrayList` solves this tension—you just keep calling `.add()`, and Java handles the size automatically.
* **How it works inside Java:** Internally, `ArrayList` actually uses a normal array. When you create an empty `ArrayList`, Java creates an array of default size **10**. Once all 10 seats are full and you add the 11th item, Java quietly creates a brand-new array that is **1.5 times bigger** (size 15), copies all 10 old items into the new array, and throws away the old array.
* **Why contiguous memory is both a blessing and a small drawback:**
  * **Super fast reading (`get(index)`) — O(1):** Because all items sit side-by-side in one single row, Java can directly calculate the exact address of index `500` and jump straight to it without checking items `0` to `499`.
  * **Slower inserting or deleting in the middle — O(n):** Suppose 100 people are sitting side-by-side in one row and a new person wants to sit at seat `0`. All 100 people must stand up and shift one seat to the right! Similarly, if someone leaves from the middle, everyone after them must shift left to close the gap.

[↑ Back to Top](#top)

---

## <a id="2-all-ways-to-loop-iterate-through-a-list"></a>2. All Ways to Loop (Iterate) Through a List

> **Simple Definition — Iteration (Looping):**  
> Iteration simply means visiting every item in a list one by one from start to finish so you can print it, check it, or perform some calculation on it.

Here are all 7 ways to loop through an `ArrayList` in Java, and when to use each one:

1. **Standard `for` loop (`for (int i = 0; i < arr.size(); i++)`)**
   * **Simple Definition:** A classic loop that uses a number counter (`i = 0, 1, 2...`) to pick items one by one using their position (`arr.get(i)`).
   * **When to use:** Use this when you need to know the exact index number (position) of an item, or when you want to jump by 2 steps (`i += 2`) or loop in reverse.

2. **`while` loop (`while (p < arr.size())`)**
   * **Simple Definition:** A loop that checks the condition first and keeps running as long as that condition stays `true`. You create and increase the counter (`p++`) yourself.
   * **When to use:** Use this when you don't know in advance how many times the loop will run and the stopping point depends on some condition inside the loop.

3. **`do-while` loop (`do { ... } while (x < arr.size());`)**
   * **Simple Definition:** A loop that runs the code block **first** and checks the condition **at the end**. Because the check happens at the end, this loop is guaranteed to run **at least once**.
   * **Important safety tip:** Always put `if (!arr.isEmpty())` before a `do-while` loop if you are calling `arr.get(0)`. If the list is completely empty (`size == 0`), `arr.get(0)` will run before the condition is checked and crash with an `IndexOutOfBoundsException`.

4. **Enhanced `for` loop / For-Each loop (`for (int num : arr)`)**
   * **Simple Definition:** A clean, shortcut `for` loop where Java automatically picks each item out of the list one by one and gives you the **actual value** directly—no index counter needed.
   * **Important note:** Java does **not** have a `for-in` loop (that is used in JavaScript and Python). In Java, `for (int num : arr)` is called the **enhanced `for` loop** (or *for-each* loop). Here, `num` is already the value (like `10` or `203`), **not** the index—so never write `arr.get(num)`!

5. **`.forEach()` method (`arr.forEach(num -> System.out.println(num))`)**
   * **Simple Definition:** A modern one-line method (added in Java 8) where you pass a small arrow function (lambda expression) telling Java what to do with each item in the list.
   * **When to use:** Best when you want short, clean code to print items or call a single method on every element.

6. **`Iterator` (`Iterator<Integer> itr = arr.iterator()`)**
   * **Simple Definition:** `Iterator` is like a pointer or bookmark that moves forward through a list one step at a time using `.hasNext()` (asks "is there a next item?") and `.next()` (picks that next item).
   * **When to use:** Very useful when you want to **delete items safely while looping** (using `itr.remove()`). If you try to delete items using `arr.remove()` inside a normal enhanced `for` loop, Java will throw a `ConcurrentModificationException` error.

7. **`ListIterator` (`ListIterator<Integer> listItr = arr.listIterator()`)**
   * **Simple Definition:** `ListIterator` is an upgraded version of `Iterator` made specially for Lists (`ArrayList`, `LinkedList`, `Vector`). Unlike a normal `Iterator` which only goes forward, `ListIterator` can move **both forward and backward**.
   * **Key methods:**
     * Forward: `hasNext()` and `next()`
     * Backward: `hasPrevious()` and `previous()`
     * Extra powers: Can also check index numbers (`nextIndex()`, `previousIndex()`) and update items (`set(...)`).

[↑ Back to Top](#top)

---

## <a id="3-java-stream-api-deep-dive--common-methods"></a>3. Java Stream API (Deep Dive & Common Methods)

> **Simple Definition — Java Stream (`java.util.stream.Stream`):**  
> A `Stream` is like a water pipe or factory conveyor belt for your data. You send your list items through this pipe one by one to filter, modify, sort, or count them cleanly—without changing your original `ArrayList`. Note that `Stream` is an **interface**, not a class.

> **Simple Definition — Intermediate vs. Terminal Operations:**  
> * **Intermediate Operations (Lazy):** These are middle steps in the pipe (like `.filter()` or `.map()`). They just set up the rules and **wait**—nothing actually runs until you put a final step at the end.  
> * **Terminal Operations (Eager):** This is the final step at the end of the pipe (like `.toList()` or `.count()`). Calling it switches on the machine, runs all the middle steps, and gives you the final answer.

### How a Stream Pipeline Works
1. **Start the pipe:** `arr.stream()`
2. **Add middle steps (Intermediate):** `.filter(...)`, `.map(...)`, `.sorted()`
3. **Finish and get output (Terminal):** `.toList()`, `.collect(...)`, `.count()`, `.forEach(...)`

### Common Stream Methods Reference

#### A. Intermediate Operations (Middle Steps — Return a new `Stream`)

| Method | Simple Definition & What It Does | Example (`nums = [10, 203, 30, 40, 50, 35, 30]`) | Output Flowing Ahead |
| :--- | :--- | :--- | :--- |
| **`.filter(...)`** | Acts like a security guard—checks a condition (`true`/`false`) and only lets matching items pass through. | `nums.stream().filter(n -> n > 35)` | `203, 40, 50` |
| **`.map(...)`** | Changes or transforms every item into a new value (like multiplying every price by 2). | `nums.stream().map(n -> n * 2)` | `20, 406, 60, 80, 100, 70, 60` |
| **`.distinct()`** | Removes duplicate values so only unique items remain. | `nums.stream().distinct()` | `10, 203, 30, 40, 50, 35` |
| **`.sorted()`** | Arranges all items in ascending order (smallest to largest, or A to Z). | `nums.stream().sorted()` | `10, 30, 30, 35, 40, 50, 203` |
| **`.limit(long n)`** | Picks only the first `n` items and ignores everything after that. | `nums.stream().limit(3)` | `10, 203, 30` |
| **`.skip(long n)`** | Skips/ignores the first `n` items and keeps all remaining items. | `nums.stream().skip(4)` | `50, 35, 30` |
| **`.peek(...)`** | Lets you peep inside the pipe to print or check values while debugging, without changing anything. | `nums.stream().peek(System.out::println)` | All items pass unchanged |
| **`.flatMap(...)`** | Opens up nested lists (a list inside a list) and flattens everything into one single straight line. | `listOfLists.stream().flatMap(List::stream)` | Single combined stream |

#### B. Terminal Operations (Final Steps — Close the Stream & Give Result)

| Method | Simple Definition & What It Does | Example | Return Type & Output |
| :--- | :--- | :--- | :--- |
| **`.toList()`** *(Java 16+)* | Packs all remaining stream items into a **read-only (unmodifiable)** `List` (you cannot `.add()` or `.remove()` later). | `nums.stream().filter(n -> n % 2 == 0).toList()` | `List<Integer>` → `[10, 30, 40, 50, 30]` |
| **`.collect(Collectors.toList())`** | Packs all remaining stream items into a normal, **editable** `ArrayList` (you can `.add()` or `.remove()` later). | `nums.stream().filter(n -> n % 2 != 0).collect(Collectors.toList())` | `List<Integer>` → `[203, 35]` |
| **`.collect(Collectors.toSet())`** | Packs all items into a `HashSet`, which automatically removes any duplicates. | `nums.stream().collect(Collectors.toSet())` | `Set<Integer>` → `[50, 35, 203, 40, 10, 30]` |
| **`.count()`** | Counts and returns how many items are left in the stream. | `nums.stream().filter(n -> n > 30).count()` | `long` → `4` |
| **`.forEach(...)`** | Runs an action (like printing) on every remaining item in the stream. | `nums.stream().forEach(System.out::println)` | `void` (prints each number) |
| **`.findFirst()`** | Safely picks the very first item wrapped in an `Optional` box (so it doesn't crash even if the list is empty). | `nums.stream().filter(n -> n > 35).findFirst()` | `Optional<Integer>` → `Optional[203]` |
| **`.anyMatch(...)`** | Checks if **at least one** item matches your condition (`true` or `false`). | `nums.stream().anyMatch(n -> n == 203)` | `boolean` → `true` |
| **`.allMatch(...)`** | Checks if **each and every** item matches your condition (`true` or `false`). | `nums.stream().allMatch(n -> n > 0)` | `boolean` → `true` |
| **`.noneMatch(...)`** | Checks if **not even a single** item matches your condition (`true` or `false`). | `nums.stream().noneMatch(n -> n < 0)` | `boolean` → `true` |
| **`.reduce(start, ...)`** | Combines all items step-by-step into one single final answer (like adding all numbers together to get the total sum). | `nums.stream().reduce(0, (a, b) -> a + b)` | `Integer` → `398` (total sum) |

[↑ Back to Top](#top)

---

## <a id="4-upcasting-with-list--converting-arrays-to-lists"></a>4. Upcasting with `List` & Converting Arrays to Lists

> **Simple Definition — `List` Interface:**  
> `List` is an **interface** (a rulebook or blueprint), not a class. It defines common list rules like `.add()`, `.get()`, and `.size()`, while classes like `ArrayList` and `LinkedList` follow those rules and do the actual work.

> **Simple Definition — Upcasting:**  
> Upcasting means storing a child object (like `new ArrayList<>()`) inside a parent reference variable (like `List<Integer>`).

### A. Why Upcast to `List`?
* **Syntax:**
  ```java
  List<Integer> list = new ArrayList<>();
  ```
* **Why developers always do this:** Writing `List<Integer>` on the left side keeps your code flexible. Tomorrow, if you decide `LinkedList` is better for your app, you only change `new ArrayList<>()` to `new LinkedList<>()` on that one single line—and the rest of your code keeps working smoothly without any edits!

### B. Converting a Normal Array (`Integer[]`) to a `List<Integer>`
* **Why normal casting fails:** You **cannot** convert an array (`Integer[]`) into a `List<Integer>` using casting like `(List<Integer>) myArray`. Java will give a compile error because arrays and `List` objects are completely different things in Java.
* **Three proper ways to convert an array into a `List`:**
  1. **`Arrays.asList(array)`:** Gives a **fixed-size** list connected to your array. You can change existing values using `.set()`, but you **cannot** add or remove items (it throws `UnsupportedOperationException`).
  2. **`List.of(array)` (Java 9+):** Gives a **strictly locked (unmodifiable)** list. You cannot add, remove, or update anything, and `null` values are not allowed.
  3. **`new ArrayList<>(Arrays.asList(array))`:** Creates a brand-new, **fully flexible** `ArrayList` copy where you can freely `.add()` and `.remove()` items.

[↑ Back to Top](#top)

---

## <a id="5-arraylist-vs-linkedlist-vs-vector-detailed-comparison"></a>5. `ArrayList` vs. `LinkedList` vs. `Vector` (Detailed Comparison)

> **Simple Definition — `LinkedList`:**  
> `LinkedList` is a list where items are **not** stored side-by-side. Instead, each item sits inside a separate box (called a **Node**) anywhere in memory, and each box holds the address of both the **next** box and the **previous** box—just like train coaches linked together.

> **Simple Definition — `Vector`:**  
> `Vector` is an older (legacy) version of `ArrayList` that is **synchronized (thread-safe)**, meaning only one thread can use it at a time so data never gets mixed up when multiple threads run together.

> **Simple Definition — `Stack`:**  
> `Stack` is a collection that works on the **LIFO (Last-In, First-Out)** rule—just like a stack of chapatis or dinner plates where the plate kept on top at the very end is always the first plate picked up.

### Side-by-Side Comparison

| Feature | `ArrayList` | `LinkedList` | `Vector` |
| :--- | :--- | :--- | :--- |
| **How it is built inside** | Resizable normal array. | **Doubly-linked list** (each node points to both **next** and **previous** nodes, with `null` at both ends). | Resizable normal array. |
| **Memory Arrangement** | **Contiguous memory** (all items sit side-by-side in one single block). | **Non-contiguous memory** (nodes are scattered anywhere in memory and connected by address pointers). | **Contiguous memory** (same as `ArrayList`). |
| **Reading by Index (`get(i)`)** | **Super Fast — O(1)** (jumps directly to the index). | **Slow — O(n)** (has to walk node-by-node from the start or end to reach index `i`). | **Fast — O(1)** (slightly slower than `ArrayList` due to lock checks). |
| **Adding / Removing in Middle** | **Slow — O(n)** (has to shift all later items left or right). | **Fast — O(1)** once you reach the spot (only changes the `next` and `previous` links, no shifting!). | **Slow — O(n)** (has to shift items). |
| **Thread Safety** | **Non-synchronized** (not thread-safe, so no locking delay). | **Non-synchronized** (not thread-safe). | **Synchronized** (thread-safe—locks the list for one thread at a time). |
| **When to use** | Best default choice for almost all everyday list tasks. | Best when you are frequently adding/removing items from the start or middle of a list. | **Outdated (Legacy)**—avoid in new projects; use `ArrayList` instead. |

> **Important Term Clarification (`non-synchronized` vs. `asynchronous`):**  
> `ArrayList` is **non-synchronized**, NOT *asynchronous*.  
> * **Synchronized / Non-synchronized** is about **thread safety** (whether two threads are allowed to modify the list at the exact same moment).  
> * **Asynchronous** means running a task in the background without waiting for it to finish (like downloading a file while still scrolling an app).

[↑ Back to Top](#top)

---

## <a id="6-complete-bug-free-java-code"></a>6. Complete, Bug-Free Java Code

```java
package collections;

import java.util.*;
import java.util.stream.Collectors;

public class ArrayListDemo {
    public static void main(String[] args) {
        // 1. Creating and adding items to an ArrayList
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(203);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(35);

        System.out.println("Original List: " + arr);

        // Creating two separate ArrayLists to store odd and even numbers
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        // 2. Standard for loop (using index i)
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

        // 4. do-while loop (Safely guarded so it won't crash if list is empty)
        System.out.println("*************** do-while loop **************");
        if (!arr.isEmpty()) {
            int x = 0;
            do {
                System.out.println(arr.get(x));
                x++;
            } while (x < arr.size());
        }

        // 5. Enhanced for loop (for-each)
        // Fixed: 'num' holds the actual value directly, so we print 'num' (not arr.get(num))
        System.out.println("*************** Enhanced for loop **************");
        for (int num : arr) {
            System.out.println(num);
        }

        // 6. .forEach() method with Lambda (Java 8+)
        System.out.println("*************** .forEach() method **************");
        arr.forEach(num -> System.out.println(num));

        // 7. Iterator (Moves forward only)
        System.out.println("*************** Iterator **************");
        Iterator<Integer> itr = arr.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 8. ListIterator (Moves both forward and backward)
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

        // Keep only even numbers (Java 16+ unmodifiable list)
        List<Integer> evenNums = arr.stream()
                                    .filter(i -> i % 2 == 0)
                                    .toList();
        System.out.println("Even (Stream): " + evenNums);

        // Keep only odd numbers (Java 8+ modifiable list)
        List<Integer> oddNums = arr.stream()
                                   .filter(i -> i % 2 != 0)
                                   .collect(Collectors.toList());
        System.out.println("Odd (Stream): " + oddNums);

        // Keep even numbers and multiply each by 2
        List<Integer> doubleEvenNums = arr.stream()
                                          .filter(i -> i % 2 == 0)
                                          .map(i -> i * 2)
                                          .collect(Collectors.toList());
        System.out.println("Doubled Evens: " + doubleEvenNums);

        // Keep odd numbers and multiply each by 3
        List<Integer> tripleOddNums = arr.stream()
                                         .filter(i -> i % 2 != 0)
                                         .map(i -> i * 3)
                                         .collect(Collectors.toList());
        System.out.println("Tripled Odds: " + tripleOddNums);

        // More Stream examples: distinct, sorted, count, reduce, anyMatch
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
* **What went wrong earlier:** In `for (int j : arr)`, Java automatically pulls each value out of `arr` and puts it inside `j`. On the very first turn, `j` becomes `10`. Writing `arr.get(10)` asked Java for the 11th item in a list that only has 6 items (indices `0` to `5`), which crashes with an `IndexOutOfBoundsException`.
* **The simple fix:** Just print `num` (`System.out.println(num);`) because `num` already holds the number itself.

### B. How `ListIterator` Walks Forward and Backward
1. When you call `arr.listIterator()`, an invisible pointer starts right **before** the first item (`10`).
2. Every time `listItr.next()` runs, the pointer jumps over one item and prints it (`10 -> 203 -> 30 -> 40 -> 50 -> 35`).
3. Once that first `while` loop ends, the pointer is standing at the **very end** of the list.
4. Calling `while (listItr.hasPrevious())` right after moves that same pointer backward step-by-step from the end back to the start (`35 -> 50 -> 40 -> 30 -> 203 -> 10`).

### C. How `isValidParenthesis1` Works (Step-by-Step)
Think of `Stack` like a **pile of plates** (Last-In, First-Out): whichever plate you place on top last is always the first plate you pick up.

1. **Null Check (`if (str == null) return false;`):** Placed at the very top so if someone passes `null`, the method safely returns `false` instead of crashing on `str.toCharArray()`.
2. **Opening Brackets (`(`, `[`, `{`):** Whenever we see an opening bracket, `stack.push(ch)` puts it on top of the stack to wait for its matching closing partner.
3. **Closing Brackets (`)`, `]`, `}`):**
   * `if (stack.isEmpty()) return false;` checks if there is even an opening bracket waiting. If the stack is empty when a closing bracket arrives (like `")"`), it immediately returns `false`.
   * `char top = stack.pop();` removes and picks up the most recent opening bracket sitting on top of the stack.
   * Next, we check if the closing bracket matches `top` (for example, `'}'` must match `'{'`). If they don't match (like `"(]"`), it returns `false`.
4. **Final Empty Check (`return stack.isEmpty();`):** Once all characters are checked, the stack should be completely empty. If any opening brackets are still sitting inside (like `"((("`), it means they were never closed, so it returns `false`.

[↑ Back to Top](#top)

---

## <a id="8-summary-of-key-fixes-made"></a>8. Summary of Key Fixes Made

1. **Fixed Enhanced `for` Loop Bug:** Changed `arr.get(j)` to `System.out.println(num)` so it prints the value directly instead of crashing with `IndexOutOfBoundsException`.
2. **Protected `do-while` Loop:** Added `if (!arr.isEmpty())` so an empty list won't crash on `arr.get(0)`.
3. **Corrected Java Terms:**
   * Fixed spelling from *"contagious"* to **contiguous** memory.
   * Clarified that `List` and `Stream` are **interfaces**, not classes.
   * Clarified that Java has an **enhanced `for` loop**, not a `for-in` loop.
   * Updated `LinkedList` notes to clearly explain its **doubly-linked** nodes (`next` and `previous` pointers).
   * Changed *"asynchronous"* to **non-synchronized** when comparing `ArrayList` with `Vector`.
4. **Clean Formatting:** Added clear definitions, real-life analogies, and clickable navigation links across all sections.

[↑ Back to Top](#top)
