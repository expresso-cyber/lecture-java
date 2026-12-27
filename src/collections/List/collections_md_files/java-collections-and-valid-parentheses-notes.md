# Java Collections & Valid Parentheses Study Guide

A clean, corrected guide covering Java `ArrayList`, `LinkedList`, `Vector`, `Stack`, iteration techniques, the Stream API, and the Valid Parentheses algorithm—explained in simple, everyday English.

---

## Part 1: Corrected Java Study Notes (Explained Simply)

### 1. What is an `ArrayList`?
* **What it does:** An `ArrayList` is a resizable list used to store a group of similar items (like a list of numbers or names). Unlike a regular Java array (`int[]`), you do not need to decide its size in advance—it automatically grows as you add more elements.
* **How it stores data:** Internally, `ArrayList` uses a standard array to store elements in **contiguous memory** (side-by-side in adjacent memory slots). Because items sit right next to each other, looking up an item by its index (`arr.get(2)`) is super fast.

### 2. Ways to Loop (Iterate) Through a List
There are several ways to visit and work with every element in a list:

1. **Standard `for` loop:** Uses an index counter (`i = 0, 1, 2...`). Best when you need to know the exact position (index) of each item.
2. **`while` loop:** Keeps looping as long as a condition is true. You manage the counter variable manually.
3. **`do-while` loop:** Runs the code block **at least once** before checking the condition. *(Warning: Always check if a list is empty before using `arr.get(0)` inside a `do-while` loop, or it will crash with an `IndexOutOfBoundsException`.)*
4. **Enhanced `for` loop (also called the *for-each* loop):** Written as `for (int num : arr)`. Note that Java does **not** have a `for-in` loop (that belongs to JavaScript and Python). In Java's enhanced `for` loop, the variable (`num`) holds the **actual value** from the list—not the index.
5. **`.forEach()` method (Java 8+):** A modern, one-line way to loop using a lambda expression: `arr.forEach(num -> System.out.println(num));`.
6. **`Iterator`:** A built-in helper object that moves forward through a list one item at a time using `.hasNext()` (checks if another item exists) and `.next()` (fetches that item). It is especially safe if you need to remove items while looping.
7. **`ListIterator`:** A more powerful version of `Iterator` made specifically for lists. It can move **forward** (`.hasNext()`, `.next()`) and **backward** (`.hasPrevious()`, `.previous()`).

### 3. Java Stream API (Introduced in Java 8)
* **Interface, not a class:** `Stream` (`java.util.stream.Stream`) is an **interface**, not a class.
* **What it does:** Think of a Stream as a conveyor belt for your data. You put your list onto the belt and attach processing stations to filter, transform, or collect the items cleanly without writing messy loops:
  * **`.filter(...)`:** Keeps only the items that match a rule (e.g., keeping only even numbers).
  * **`.map(...)`:** Transforms every item into something new (e.g., multiplying every number by 2).
  * **`.toList()` (Java 16+):** Collects the results into an **unmodifiable** `List` (you cannot add or remove items from it afterward).
  * **`.collect(Collectors.toList())` (Java 8+):** Collects the results into a standard, **modifiable** `ArrayList`.

### 4. Upcasting with `List`
* **Interface vs. Class:** `List` is an **interface** (a blueprint of rules), while `ArrayList` is a **class** that implements that interface.
* **Why we upcast:**
  ```java
  List<Integer> list = new ArrayList<>();
  ```
  Writing your variable type as the parent `List` interface instead of `ArrayList` is a best practice. It makes your code flexible—if you later decide to switch to a `LinkedList`, you only have to change `new ArrayList<>()` to `new LinkedList<>()` on that one line.

### 5. Converting a Normal Array to a `List`
* You **cannot** convert a standard array (like `Integer[]`) into a `List<Integer>` using casting (neither implicit nor explicit casting works because arrays and `List` objects are completely different types in Java).
* Instead, use built-in helper methods:
  * `Arrays.asList(array)` — creates a fixed-size list backed by the array.
  * `List.of(array)` — creates an unmodifiable list (Java 9+).
  * `new ArrayList<>(Arrays.asList(array))` — creates a brand-new, fully resizable `ArrayList`.

### 6. `ArrayList` vs. `LinkedList` vs. `Vector`

| Feature | `ArrayList` | `LinkedList` | `Vector` |
| :--- | :--- | :--- | :--- |
| **How it stores data** | **Contiguous memory** (items sit side-by-side in an internal array). | **Non-contiguous memory** (doubly-linked nodes scattered in memory; each node holds the data plus pointers to both the **next** and **previous** nodes, with `null` at both ends). | **Contiguous memory** (uses an internal array, just like `ArrayList`). |
| **Thread Safety** | **Non-synchronized** (not thread-safe). | **Non-synchronized** (not thread-safe). | **Synchronized** (thread-safe—locks the list so only one thread can modify it at a time). |
| **Speed & Best Use** | Very fast for reading/searching by index (`get(i)`). | Faster when frequently inserting or deleting items at the start or middle of the list. | Slower than `ArrayList` because locking adds extra overhead. Considered a legacy class today. |

*(Note: `ArrayList` is **non-synchronized**, not "asynchronous". In programming, "asynchronous" means running tasks in the background without waiting, whereas "synchronized" controls whether multiple threads can safely touch the same data at the exact same time.)*

---

## Part 2: Complete, Bug-Free Java Code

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

---

## Part 3: Step-by-Step Code Explanation

### A. Why the Enhanced `for` Loop Was Fixed
* **What went wrong originally:** In `for (int j : arr)`, Java automatically pulls each element out of `arr` and puts it into `j`. On the first run, `j` is `10`. Calling `arr.get(10)` tried to fetch the 11th item in a 6-item list, causing a crash (`IndexOutOfBoundsException`).
* **The fix:** Simply print `j` (`System.out.println(num);`) because it already holds the value you want.

### B. How `ListIterator` Works in Both Directions
1. In the first `while (listItr.hasNext())` loop, the cursor starts at the beginning of the list and walks all the way to the end, printing `10, 203, 30, 40, 50, 35`.
2. Because the cursor is now sitting at the **very end** of the list, calling `while (listItr.hasPrevious())` immediately afterward walks backward from the end back to the start, printing `35, 50, 40, 30, 203, 10`.

### C. How `isValidParenthesis1` Works (Step-by-Step)
Think of a `Stack` like a **stack of dinner plates** (Last-In, First-Out): you can only put a new plate on top, and you can only take the top plate off.

1. **Null Guard (`if (str == null) return false;`):** Checks right at the start if the input string is `null` so the program never crashes when calling `str.toCharArray()`.
2. **Opening Brackets (`(`, `[`, `{`):** Every time we see an opening bracket, we **push** it onto the top of the stack. It is now waiting for its matching closing partner.
3. **Closing Brackets (`)`, `]`, `}`):**
   * First, we check `if (stack.isEmpty()) return false;`. If the stack is empty, it means we found a closing bracket with no opening bracket before it (like `")"`), so it is invalid.
   * Next, we **pop** (remove) the most recent opening bracket from the top of the stack (`char top = stack.pop();`).
   * We check if the closing bracket matches that popped opening bracket. For example, if `ch` is `'}'`, `top` **must** be `'{'`. If they don't match (like `"(]"`), we return `false`.
4. **Final Check (`return stack.isEmpty();`):** Once we finish reading every character in the string, the stack must be completely empty. If anything is still left inside (like `"((("`), it means some opening brackets were never closed, so it returns `false`.

---

## Part 4: Quick Summary of Key Fixes Made

1. **Fixed Enhanced `for` Loop Bug:** Changed `arr.get(j)` to print the element directly so it does not throw an `IndexOutOfBoundsException`.
2. **Protected `do-while` Loop:** Wrapped it in `if (!arr.isEmpty())` so it safely skips execution if the list has zero elements.
3. **Corrected Terminology in Notes:**
   * Changed *"contagious"* to **contiguous**.
   * Clarified that `List` and `Stream` are **interfaces**, not classes.
   * Clarified that Java uses an **enhanced `for` loop**, not a `for-in` loop.
   * Updated `LinkedList` notes to accurately describe its **doubly-linked** structure (storing both `next` and `previous` references).
   * Replaced *"asynchronous"* with **non-synchronized** when comparing `ArrayList` to `Vector`.
