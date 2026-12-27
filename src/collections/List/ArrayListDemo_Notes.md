# Java `ArrayListDemo` Complete Study Guide

<a id="index"></a>
## Index

1. [Full Original Code (`ArrayListDemo.java`)](#full-code)
2. [Creating `ArrayList` and Adding Elements](#setup-and-add)
3. [Splitting Odd and Even Numbers (`for` Loop)](#for-loop)
4. [`while` Loop and `do-while` Loop](#while-and-do-while)
5. [Why the Commented `for (int j : arr)` Bug Happened](#enhanced-for-bug)
6. [`arr.forEach(...)` Lambda Method](#foreach-method)
7. [`Iterator` and `ListIterator` (Forward & Backward)](#iterator-listiterator)
8. [Stream API (`filter`, `map`, `toList`, `Collectors.toList`)](#stream-api)
9. [`Stack` Class (LIFO Basics)](#stack-class)
10. [Valid Parentheses (`isValidParenthesis1`)](#valid-parentheses)
11. [Exact Console Output](#console-output)

---

<a id="full-code"></a>
## 1. Full Original Code (`ArrayListDemo.java`)

```java
package collections;
import java.util.*;
import java.util.stream.Collectors;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(203);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(35);

        System.out.println(arr);

        // creating two ArrayList object for adding odd numbers and even numbers
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        // for loop
        System.out.println("***************for loop**************");
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) % 2 == 0) {
                even.add(arr.get(i));
            } else {
                odd.add(arr.get(i));
            }
        }

        System.out.println("Odd: " + odd);
        System.out.println("Even" + even);

        // while loop
        System.out.println("*************** while loop **************");
        int p = 0;
        while (p < arr.size()) {
            System.out.println(arr.get(p));
            p++;
        }

        // do while
        int x = 0;
        System.out.println("*************** do loop **************");
        do {
            System.out.println(arr.get(x));
            x++;
        } while (x < arr.size());

//      for in
        System.out.println("*************** for in loop **************");
//        for( int j : arr){
//            System.out.println(arr.get(j));
//        }

        // for each
        System.out.println("*************** for each loop **************");
        arr.forEach(num -> System.out.println(num));

        // Iterator
        System.out.println("*************** iterator **************");
        Iterator<Integer> itr = arr.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ListIterator
        System.out.println("*************** ListIterator loop **************");
        ListIterator<Integer> list = arr.listIterator();
        while(list.hasNext()){
            System.out.println(list.next());
        }

        System.out.println('\n');

        while(list.hasPrevious()){
            System.out.println(list.previous());
        }

        // Stream API class
        System.out.println("*************** Stream API **************");

        // even Numbers
        List<Integer> evenNums = arr.stream().filter(i -> i % 2 == 0).toList();
        System.out.println(evenNums);

        // odd numbers
        List<Integer> oddNums = arr.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
        System.out.println(oddNums);

        // multiply each even number by 2
        List<Integer> doubleEvenNums = arr.stream().filter(i -> i % 2 == 0).map(i -> i * 2).collect(Collectors.toList());
        System.out.println(doubleEvenNums);

        // multiply each odd number by 3
        List<Integer> tripleOddNums = arr.stream().filter(i -> i % 2 != 0).map(i -> i * 3).collect(Collectors.toList());
        System.out.println(tripleOddNums);


        System.out.println("*************** isValidParenthesis method **************");
        System.out.println(isValidParenthesis1("{[]}"));
        System.out.println(isValidParenthesis1("{[]}()"));
        System.out.println(isValidParenthesis1("(){[]}"));
        System.out.println(isValidParenthesis1("{[]}"));

        // Stack
        System.out.println("*************** Stack Class **************");
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(13);
        stack.push(16);
        stack.push(11);
        stack.push(199);
        System.out.println(stack);

    }


    // valid parenthesis leetcode problem
    static boolean isValidParenthesis1(String str) {
        if(str == null) return false;
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '{' || ch == '[' || ch == '(') stack.push(ch);
            else {
                if(stack.isEmpty()) return false;
                char top = stack.pop();
                if ( ch == '}' && top != '{' || ch == ')' && top != '(' || ch == ']' && top != '[' ) return false;
            }
        };
        return stack.isEmpty();
    };
}
```

[Back to Index](#index)

---

<a id="setup-and-add"></a>
## 2. Creating `ArrayList` and Adding Elements

```java
ArrayList<Integer> arr = new ArrayList<>();
arr.add(10);
arr.add(203);
arr.add(30);
arr.add(40);
arr.add(50);
arr.add(35);
```

**Explanation (in simple words):**
- `arr` stores 6 `Integer` values in insertion order: `[10, 203, 30, 40, 50, 35]`.
- Valid index numbers are `0` to `5` (`arr.size()` is `6`).

[Back to Index](#index)

---

<a id="for-loop"></a>
## 3. Splitting Odd and Even Numbers (`for` Loop)

```java
for (int i = 0; i < arr.size(); i++) {
    if (arr.get(i) % 2 == 0) {
        even.add(arr.get(i));
    } else {
        odd.add(arr.get(i));
    }
}
```

**Explanation (in simple words):**
- `arr.get(i) % 2 == 0` checks if the remainder after dividing by `2` is `0`.
- Even numbers go into `even`: `[10, 30, 40, 50]`.
- Odd numbers go into `odd`: `[203, 35]`.
- Small formatting note: `"Even" + even` has no space or colon, so it prints `Even[10, 30, 40, 50]`. Changing it to `"Even: " + even` makes it match `"Odd: " + odd`.

[Back to Index](#index)

---

<a id="while-and-do-while"></a>
## 4. `while` Loop and `do-while` Loop

```java
int p = 0;
while (p < arr.size()) {
    System.out.println(arr.get(p));
    p++;
}

int x = 0;
do {
    System.out.println(arr.get(x));
    x++;
} while (x < arr.size());
```

**Explanation (in simple words):**
- `while` checks `p < arr.size()` before running the loop body.
- `do-while` runs once first and checks `x < arr.size()` at the end. It works here because `arr` has 6 items, but if `arr` were empty, `arr.get(0)` would throw `IndexOutOfBoundsException` unless wrapped in `if (!arr.isEmpty())`.

[Back to Index](#index)

---

<a id="enhanced-for-bug"></a>
## 5. Why the Commented `for (int j : arr)` Bug Happened

```java
// for( int j : arr){
//     System.out.println(arr.get(j));
// }
```

**Explanation (in simple words):**
- In Java, `for (int j : arr)` is an **enhanced `for` (`for-each`) loop**, not a `for-in` loop.
- `j` holds the **value itself** (`10`, `203`, `30`...), not the index (`0`, `1`, `2`...).
- Calling `arr.get(10)` tries to fetch index `10` from a 6-item list, which throws `IndexOutOfBoundsException`.
- Fixed version:

```java
for (int j : arr) {
    System.out.println(j);
}
```

[Back to Index](#index)

---

<a id="foreach-method"></a>
## 6. `arr.forEach(...)` Lambda Method

```java
arr.forEach(num -> System.out.println(num));
```

**Explanation (in simple words):**
- `forEach` belongs to the `Iterable` interface and accepts a lambda (`Consumer<Integer>`).
- For every element `num` in `arr`, it runs `System.out.println(num)`. You can also write the method reference `arr.forEach(System.out::println);`.

[Back to Index](#index)

---

<a id="iterator-listiterator"></a>
## 7. `Iterator` and `ListIterator` (Forward & Backward)

```java
Iterator<Integer> itr = arr.iterator();
while (itr.hasNext()) {
    System.out.println(itr.next());
}

ListIterator<Integer> list = arr.listIterator();
while (list.hasNext()) {
    System.out.println(list.next());
}

System.out.println('\n');

while (list.hasPrevious()) {
    System.out.println(list.previous());
}
```

**Explanation (in simple words):**
- `Iterator` moves forward only (`hasNext()` and `next()`).
- `ListIterator` moves forward in the first loop until its cursor reaches the very end of `arr`. Because the cursor is now sitting at the end, the second loop (`while (list.hasPrevious())`) walks all the way back from `35` to `10`.
- Note on `System.out.println('\n');`: `println` already adds one newline, so printing `'\n'` adds a second blank line.

[Back to Index](#index)

---

<a id="stream-api"></a>
## 8. Stream API (`filter`, `map`, `toList`, `Collectors.toList`)

```java
List<Integer> evenNums = arr.stream().filter(i -> i % 2 == 0).toList();
List<Integer> oddNums = arr.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
List<Integer> doubleEvenNums = arr.stream().filter(i -> i % 2 == 0).map(i -> i * 2).collect(Collectors.toList());
List<Integer> tripleOddNums = arr.stream().filter(i -> i % 2 != 0).map(i -> i * 3).collect(Collectors.toList());
```

**Explanation (in simple words):**
- Note: `Stream` is an **interface** in `java.util.stream` (not a class).
- `filter(...)` keeps only items matching the condition (`Predicate`).
- `map(...)` transforms each kept item (`Function`), like multiplying evens by `2` (`[20, 60, 80, 100]`) and odds by `3` (`[609, 105]`).
- `.toList()` (Java 16+) returns an **unmodifiable** `List`, while `.collect(Collectors.toList())` returns a mutable `List` (typically `ArrayList`).

[Back to Index](#index)

---

<a id="stack-class"></a>
## 9. `Stack` Class (LIFO Basics)

```java
Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(13);
stack.push(16);
stack.push(11);
stack.push(199);
System.out.println(stack);
```

**Explanation (in simple words):**
- `Stack` follows **LIFO (Last In, First Out)**—like a stack of plates where the last plate kept on top (`199`) is the first one removed by `pop()`.
- Printing `stack` shows items from bottom to top: `[10, 13, 16, 11, 199]`.

[Back to Index](#index)

---

<a id="valid-parentheses"></a>
## 10. Valid Parentheses (`isValidParenthesis1`)

```java
static boolean isValidParenthesis1(String str) {
    if (str == null) return false;
    Stack<Character> stack = new Stack<>();

    for (char ch : str.toCharArray()) {
        if (ch == '{' || ch == '[' || ch == '(') stack.push(ch);
        else {
            if (stack.isEmpty()) return false;
            char top = stack.pop();
            if (ch == '}' && top != '{' || ch == ')' && top != '(' || ch == ']' && top != '[') return false;
        }
    }
    return stack.isEmpty();
}
```

**Explanation (in simple words):**
- Every opening bracket (`{`, `[`, `(`) gets pushed onto `stack`.
- When a closing bracket arrives:
  1. If `stack.isEmpty()` is `true`, there is no matching opening bracket, so return `false`.
  2. Pop the latest opening bracket (`top`) and confirm it matches `ch`.
- At the end, `return stack.isEmpty()` makes sure no unclosed opening brackets are left behind (for example, `"{["` returns `false`).
- Note: The semicolons after the closing braces (`};`) compile in Java as empty statements, though standard style leaves them out.

[Back to Index](#index)

---

<a id="console-output"></a>
## 11. Exact Console Output

```text
[10, 203, 30, 40, 50, 35]
***************for loop**************
Odd: [203, 35]
Even[10, 30, 40, 50]
*************** while loop **************
10
203
30
40
50
35
*************** do loop **************
10
203
30
40
50
35
*************** for in loop **************
*************** for each loop **************
10
203
30
40
50
35
*************** iterator **************
10
203
30
40
50
35
*************** ListIterator loop **************
10
203
30
40
50
35


35
50
40
30
203
10
*************** Stream API **************
[10, 30, 40, 50]
[203, 35]
[20, 60, 80, 100]
[609, 105]
*************** isValidParenthesis method **************
true
true
true
true
*************** Stack Class **************
[10, 13, 16, 11, 199]
```

[Back to Index](#index)
