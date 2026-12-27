# Java ArrayList, LinkedList, Vector & Iteration Notes

<a id="index"></a>
## Index

1. [ArrayList](#arraylist)
2. [Ways to Iterate, Print, and Perform Operations on an ArrayList](#ways-to-iterate)
3. [Iterator and ListIterator](#iterator-and-listiterator)
4. [Stream API](#stream-api)
5. [Upcasting in ArrayList](#upcasting-in-arraylist)
6. [Converting an Array to a List](#converting-an-array-to-a-list)
7. [LinkedList](#linkedlist)
8. [Vector](#vector)

---

<a id="arraylist"></a>
## 1. ArrayList

```java
// ArrayList: Used for creating a resizable collection of similar elements (using Generics like ArrayList<Integer>).
// Note: Works with wrapper classes (Integer, String), not primitive types (int) directly.
```

**Extra Explanation (in simple words):**
A normal Java array has a fixed size, so once you make it for 3 items, you cannot add a 4th item. `ArrayList` grows and shrinks automatically as you add or remove items. Generics (`<Integer>`) tell Java to allow only `Integer` objects inside, which avoids mixing wrong data types. Because Java Collections store objects and not raw primitives like `int`, Java uses wrapper classes such as `Integer` (and automatically converts between `int` and `Integer` through autoboxing and unboxing).

**Code Example:**
```java
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.remove(Integer.valueOf(20));
        System.out.println("ArrayList: " + list);
    }
}
```

**Console Output:**
```text
ArrayList: [10, 30]
```

[Back to Index](#index)

---

<a id="ways-to-iterate"></a>
## 2. Ways to Iterate, Print, and Perform Operations on an ArrayList

```java
// Ways to iterate, print, and perform operations on an ArrayList:
// - for loop (uses index with get(i) and size())
//   for (int i = 0; i < list.size(); i++) { System.out.println(list.get(i)); }
// - while loop
//   int i = 0; while (i < list.size()) { System.out.println(list.get(i++)); }
// - do-while loop
//   int j = 0; do { System.out.println(list.get(j++)); } while (j < list.size());
// - for-each loop (enhanced for loop; Java does not have a for-in loop)
//   for (Integer n : list) { System.out.println(n); }
```

**Extra Explanation (in simple words):**
Use a `for` loop when you want the exact index number (for example, printing position `0`, `1`, `2`). A `while` loop checks the condition first and keeps running until `i` reaches `list.size()`. A `do-while` loop runs its body once before checking the condition, so on an empty list you should guard it with `if (!list.isEmpty())` to avoid an index error. The `for-each` loop is the cleanest option when you only want to read every item one by one without tracking an index.

**Code Example:**
```java
import java.util.ArrayList;
import java.util.List;

public class LoopsDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30));

        System.out.println("--- for loop ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("--- while loop ---");
        int i = 0;
        while (i < list.size()) {
            System.out.println(list.get(i++));
        }

        System.out.println("--- do-while loop ---");
        if (!list.isEmpty()) {
            int j = 0;
            do {
                System.out.println(list.get(j++));
            } while (j < list.size());
        }

        System.out.println("--- for-each loop ---");
        for (Integer n : list) {
            System.out.println(n);
        }
    }
}
```

**Console Output:**
```text
--- for loop ---
10
20
30
--- while loop ---
10
20
30
--- do-while loop ---
10
20
30
--- for-each loop ---
10
20
30
```

[Back to Index](#index)

---

<a id="iterator-and-listiterator"></a>
## 3. Iterator and ListIterator

```java
// Iterator: Used to iterate over a List one by one in the forward direction only, using hasNext() and next() (also supports safe removal with remove()).
//   Iterator<Integer> it = list.iterator(); while (it.hasNext()) { System.out.println(it.next()); }
// ListIterator: Used to iterate over a List both forward (hasNext(), next()) and backward (hasPrevious(), previous()).
//   ListIterator<Integer> lit = list.listIterator(list.size()); while (lit.hasPrevious()) { System.out.println(lit.previous()); }
// Both Iterator and ListIterator have hasNext(), while ListIterator also has hasPrevious().
```

**Extra Explanation (in simple words):**
Think of `Iterator` as a one-way bookmark moving from the first item to the last item. Calling `list.remove(...)` directly inside a `for-each` loop throws `ConcurrentModificationException`, whereas calling `it.remove()` safely deletes the item you just read. `ListIterator` is a two-way bookmark available only for `List` types; passing `list.size()` starts the cursor at the end so you can walk backward with `hasPrevious()` and `previous()`.

**Code Example:**
```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class IteratorDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30));

        System.out.println("--- Iterator (forward + safe remove) ---");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            Integer val = it.next();
            System.out.println(val);
            if (val == 20) {
                it.remove();
            }
        }

        System.out.println("--- ListIterator (backward) ---");
        ListIterator<Integer> lit = list.listIterator(list.size());
        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }
}
```

**Console Output:**
```text
--- Iterator (forward + safe remove) ---
10
20
30
--- ListIterator (backward) ---
30
10
```

[Back to Index](#index)

---

<a id="stream-api"></a>
## 4. Stream API

```java
// Stream API (introduced in Java 8, package java.util.stream): Stream is an interface (not a class).
// Stream API processes elements one by one using methods like filter(), map(), and toList() without changing the original List.
//   List<Integer> res = list.stream().filter(n -> n > 10).toList();
```

**Extra Explanation (in simple words):**
Think of a stream like a conveyor belt in a factory. Your original list stays untouched on the shelf while items travel through steps such as `filter()` (keeps items matching a rule), `map()` (transforms each item into a new value), and `toList()` (collects the final result into a new unmodifiable list, added in Java 16).

**Code Example:**
```java
import java.util.ArrayList;
import java.util.List;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(5, 10, 20, 30));

        List<Integer> res = list.stream()
                                .filter(n -> n > 10)
                                .map(n -> n * 2)
                                .toList();

        System.out.println("Original: " + list);
        System.out.println("Result: " + res);
    }
}
```

**Console Output:**
```text
Original: [5, 10, 20, 30]
Result: [40, 60]
```

[Back to Index](#index)

---

<a id="upcasting-in-arraylist"></a>
## 5. Upcasting in ArrayList

```java
// Upcasting in ArrayList: List is an interface (not a class) implemented by ArrayList.
// List<Integer> list = new ArrayList<>();
```

**Extra Explanation (in simple words):**
When you write `List<Integer> list = new ArrayList<>();`, the variable type on the left is the general `List` interface and the object created on the right is `ArrayList`. Coding against `List` keeps your code flexible: if you later want `LinkedList`, you only swap `new ArrayList<>()` to `new LinkedList<>()` on that single line without rewriting the rest of your method.

**Code Example:**
```java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class UpcastingDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(200);
        System.out.println("ArrayList via List: " + list);

        list = new LinkedList<>(list);
        list.add(300);
        System.out.println("Switched to LinkedList: " + list);
    }
}
```

**Console Output:**
```text
ArrayList via List: [100, 200]
Switched to LinkedList: [100, 200, 300]
```

[Back to Index](#index)

---

<a id="converting-an-array-to-a-list"></a>
## 6. Converting an Array to a List

```java
// Converting an array to a List: We cannot convert Integer[] to List<Integer> using implicit or explicit typecasting.
// - Fixed-size list backed by the array:
//   List<Integer> a = Arrays.asList(arr);
// - Full resizable ArrayList (add and remove work):
//   List<Integer> b = new ArrayList<>(Arrays.asList(arr));
// - Unmodifiable list (no add, remove, set, or null):
//   List<Integer> c = List.of(arr);
```

**Extra Explanation (in simple words):**
Arrays and `List` belong to completely different type families in Java, so typecasting cannot turn one into the other. With `Arrays.asList(arr)`, you can replace an item using `set()`, and that change shows up in `arr` too, but calling `add()` or `remove()` fails at runtime. Wrapping it inside `new ArrayList<>(...)` makes an independent, resizable copy. `List.of(arr)` is best when you want fixed read-only values with no `null` elements.

**Code Example:**
```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToListDemo {
    public static void main(String[] args) {
        Integer[] arr = {10, 20, 30};

        List<Integer> a = Arrays.asList(arr);
        a.set(0, 99);
        System.out.println("Arrays.asList: " + a + " | arr[0]=" + arr[0]);

        List<Integer> b = new ArrayList<>(Arrays.asList(arr));
        b.add(40);
        b.remove(Integer.valueOf(20));
        System.out.println("Resizable ArrayList: " + b);

        List<Integer> c = List.of(arr);
        System.out.println("List.of: " + c);
    }
}
```

**Console Output:**
```text
Arrays.asList: [99, 20, 30] | arr[0]=99
Resizable ArrayList: [99, 30, 40]
List.of: [99, 20, 30]
```

[Back to Index](#index)

---

<a id="linkedlist"></a>
## 7. LinkedList

```java
// LinkedList: Methods are mostly the same as ArrayList<>, because both implement List, but internal storage is different:
// - ArrayList stores elements in contiguous memory locations (side by side in a straight sequence).
// - LinkedList stores elements in non-contiguous memory locations (scattered in memory) using a Doubly Linked List.
//   Each node stores the previous element's address, the value, and the next element's address (first previous is null, last next is null).
```

**Extra Explanation (in simple words):**
Think of `ArrayList` like chairs lined up in one row: finding chair #5 is instant, but squeezing a new chair in the front means shifting every chair after it. Think of `LinkedList` like a treasure hunt where each clue sits anywhere in memory and points both backward and forward. Adding or removing at the start or end only updates two links, while jumping straight to the middle takes longer because Java has to follow links step by step.

**Code Example:**
```java
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> linked = new LinkedList<>();
        linked.add(20);
        linked.addFirst(10);
        linked.addLast(30);
        System.out.println("LinkedList: " + linked);
        System.out.println("First: " + linked.getFirst() + ", Last: " + linked.getLast());
    }
}
```

**Console Output:**
```text
LinkedList: [10, 20, 30]
First: 10, Last: 30
```

[Back to Index](#index)

---

<a id="vector"></a>
## 8. Vector

```java
// Vector: Methods are mostly the same as ArrayList<>, but Vector is synchronized (thread-safe, one thread at a time with locking),
// while ArrayList is non-synchronized (not thread-safe, no locking overhead, not asynchronous), so ArrayList is faster in single-threaded code.
```

**Extra Explanation (in simple words):**
`Vector` locks every method call so only one thread can read or edit the list at a time, like a room where only one person enters with a key. That prevents threads from clashing, but acquiring and releasing the lock costs extra time on every call. In normal single-threaded code, `ArrayList` skips that lock and runs faster.

**Code Example:**
```java
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        List<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);

        List<Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);

        System.out.println("Vector (synchronized): " + vector);
        System.out.println("ArrayList (non-synchronized): " + arrayList);
    }
}
```

**Console Output:**
```text
Vector (synchronized): [10, 20]
ArrayList (non-synchronized): [10, 20]
```

[Back to Index](#index)
