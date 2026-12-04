# Java Loop Exercises — 10 Questions

A structured practice set for `for`, `while`, `do-while`, nested loops, digit operations, counters, and loop control.

> **How to use the copy blocks:** each exercise has a complete, copy-ready prompt inside a fenced text block. On GitHub, use the code block’s **Copy** control to copy the question. The notes below each prompt clarify requirements and testing; they are not a solution.

## Contents

- [1. Print all even numbers from 1 through 100](#q01-print-all-even-numbers-from-1-through-100)
- [2. Calculate factorial using a while loop](#q02-calculate-factorial-using-a-while-loop)
- [3. Sum numbers below 1000 divisible by 3 or 5](#q03-sum-numbers-below-1000-divisible-by-3-or-5)
- [4. Keep asking until the user enters a positive integer](#q04-keep-asking-until-the-user-enters-a-positive-integer)
- [5. Check whether a number is prime](#q05-check-whether-a-number-is-prime)
- [6. Find the first prime number greater than 100 using break](#q06-find-the-first-prime-number-greater-than-100-using-break)
- [7. Check whether an integer is a palindrome](#q07-check-whether-an-integer-is-a-palindrome)
- [8. Reverse the digits of an integer using a for loop](#q08-reverse-the-digits-of-an-integer-using-a-for-loop)
- [9. Count occurrences of the lowercase letter a in a string](#q09-count-occurrences-of-the-lowercase-letter-a-in-a-string)
- [10. Print a diamond star pattern using nested loops](#q10-print-a-diamond-star-pattern-using-nested-loops)

## General instructions

- Use Java and keep each solution in its own class with a matching filename.
- Read input from the user unless the prompt says otherwise.
- Use the control structure specified in the question; do not replace loop-focused exercises with a shortcut.
- Print understandable labels and handle the edge cases listed in the exercise.
- Unless your instructor requests solutions in this document, put your Java code in the matching `.java` files in IntelliJ IDEA.

<a id="q01-print-all-even-numbers-from-1-through-100"></a>
### 1. Print all even numbers from 1 through 100

**Concepts:** for loop and incrementing

**Task details**

Print every even integer from 1 to 100, inclusive, in ascending order. Print one value per line or use a clearly separated single line.

**Requirements and checks**

Use a for loop. A clean solution can begin at 2 and increase by 2 each iteration, or test each number for evenness.

**Sample test(s)**

```text
Expected sequence begins 2, 4, 6, 8 and ends 96, 98, 100. No odd value should appear.
```

**Copy-ready question**

```text
Write a Java program that uses a for loop to print all even numbers from 1 to 100 inclusive, in ascending order. Print the numbers clearly and ensure that 100 is included.
```

---

<a id="q02-calculate-factorial-using-a-while-loop"></a>
### 2. Calculate factorial using a while loop

**Concepts:** while loop and accumulator

**Task details**

Read a non-negative integer n and compute n! as the product of all integers from 1 through n. By definition, 0! = 1.

**Requirements and checks**

Use a while loop, a result variable initialized to 1, and a counter. Reject negative input. Be aware that factorial values grow quickly; choose a suitable data type or document the supported range.

**Sample test(s)**

```text
Input: 5 → Output: 120.
Input: 0 → Output: 1.
Input: -3 → Invalid input.
```

**Copy-ready question**

```text
Write a Java program that asks the user for a non-negative integer and calculates its factorial using a while loop. Treat 0 factorial as 1, reject negative values, and display the result. Consider the range supported by your numeric data type.
```

---

<a id="q03-sum-numbers-below-1000-divisible-by-3-or-5"></a>
### 3. Sum numbers below 1000 divisible by 3 or 5

**Concepts:** for loop, modulo, and avoiding double-counting

**Task details**

Find the sum of all positive integers less than 1000 that are divisible by 3 or 5. Include values divisible by both only once.

**Requirements and checks**

Use a loop over 1 through 999. A number qualifies if it is divisible by 3 OR divisible by 5. Do not add it twice when divisible by 15.

**Sample test(s)**

```text
Expected sum: 233168.
```

**Copy-ready question**

```text
Write a Java program that uses a loop to add every positive integer below 1000 that is divisible by 3 or 5. Add each qualifying number only once, even when it is divisible by both. Print the final sum.
```

---

<a id="q04-keep-asking-until-the-user-enters-a-positive-integer"></a>
### 4. Keep asking until the user enters a positive integer

**Concepts:** do-while loop and input validation

**Task details**

Repeatedly prompt the user for an integer until the entered value is greater than zero. After valid input is received, display the accepted number.

**Requirements and checks**

Use a do-while loop so the prompt is shown at least once. Zero and negative values must trigger another prompt.

**Sample test(s)**

```text
Input attempts: -2, 0, 9 → accepted value: 9.
```

**Copy-ready question**

```text
Write a Java program that uses a do-while loop to repeatedly ask for an integer until the user enters a positive value. Zero and negative values must be rejected. Once valid input is provided, print the accepted value.
```

---

<a id="q05-check-whether-a-number-is-prime"></a>
### 5. Check whether a number is prime

**Concepts:** looping, divisibility, and Boolean flags

**Task details**

Read an integer and determine if it is prime. A prime number is greater than 1 and has exactly two positive divisors: 1 and itself.

**Requirements and checks**

Handle numbers less than 2 as not prime. Test divisors only up to the square root (or use divisor * divisor <= n) for efficiency. Use a loop to search for a divisor.

**Sample test(s)**

```text
Input: 2 → Prime.
Input: 17 → Prime.
Input: 1 → Not prime.
Input: 21 → Not prime.
```

**Copy-ready question**

```text
Write a Java program that reads an integer and checks whether it is prime using a loop. Numbers less than 2 are not prime. Stop checking when a divisor is found or when the divisor squared exceeds the number.
```

---

<a id="q06-find-the-first-prime-number-greater-than-100-using-break"></a>
### 6. Find the first prime number greater than 100 using break

**Concepts:** nested loops and break

**Task details**

Search upward from 101 and stop when the first prime number is found. Use a for loop and a break statement to exit the search after finding the answer.

**Requirements and checks**

A candidate is prime if no integer divisor from 2 through its square root divides it evenly. The outer search should terminate once a prime is found.

**Sample test(s)**

```text
Expected result: 101.
```

**Copy-ready question**

```text
Write a Java program that searches for the first prime number greater than 100. Use a for loop for candidate numbers, test each candidate for primality, and use break to stop the search as soon as the first prime is found. Print the result.
```

---

<a id="q07-check-whether-an-integer-is-a-palindrome"></a>
### 7. Check whether an integer is a palindrome

**Concepts:** while loop, digit extraction, and reversal

**Task details**

Read an integer and determine whether its digits read the same from left to right and right to left. For this exercise, negative integers are not palindromes.

**Requirements and checks**

Use a while loop to reverse the number using remainder and integer division, then compare the reversed value with the original. Preserve the original value before modifying a working copy.

**Sample test(s)**

```text
Input: 121 → Palindrome.
Input: 123 → Not a palindrome.
Input: -121 → Not a palindrome.
```

**Copy-ready question**

```text
Write a Java program that checks whether an integer is a palindrome using a while loop. Reverse its digits arithmetically, keep the original input for comparison, and report the result. Treat negative integers as not palindromes.
```

---

<a id="q08-reverse-the-digits-of-an-integer-using-a-for-loop"></a>
### 8. Reverse the digits of an integer using a for loop

**Concepts:** for loop, modulo, and integer division

**Task details**

Read an integer and reverse the order of its digits using arithmetic operations. Example: 12345 becomes 54321.

**Requirements and checks**

Use a for loop for digit processing. Extract the last digit using % 10 and remove it using integer division by 10. Decide how to handle negative input and possible integer overflow.

**Sample test(s)**

```text
Input: 12345 → 54321.
Input: 1200 → 21 (leading zeros are not represented in an integer).
```

**Copy-ready question**

```text
Write a Java program that uses a for loop to reverse the digits of an integer entered by the user. For example, 12345 should become 54321. Use modulo and integer division rather than converting the number to a string. Explain how your solution treats negative values and leading zeros.
```

---

<a id="q09-count-occurrences-of-the-lowercase-letter-a-in-a-string"></a>
### 9. Count occurrences of the lowercase letter a in a string

**Concepts:** string traversal and counters

**Task details**

Read a line of text and count how many times the lowercase character a appears. Spaces and punctuation should not stop the scan.

**Requirements and checks**

Use a loop to visit each character and increment a counter when it equals lowercase a. For the main requirement, keep the search case-sensitive; optionally add a case-insensitive extension.

**Sample test(s)**

```text
Input: banana → Output: 3.
Input: Java and arrays → Output: 3 lowercase a characters.
```

**Copy-ready question**

```text
Write a Java program that reads a complete line of text and counts occurrences of the lowercase letter a using a loop. Count every matching character, including repeated occurrences. Keep the main solution case-sensitive and display the final count.
```

---

<a id="q10-print-a-diamond-star-pattern-using-nested-loops"></a>
### 10. Print a diamond star pattern using nested loops

**Concepts:** nested loops and spacing

**Task details**

Read a positive integer that represents the number of rows in the upper half of the diamond. Print a symmetric diamond using stars and leading spaces.

**Requirements and checks**

Use nested loops: one or more loops for spaces and another for stars. The first half should contain 1, 3, 5, ... stars; the lower half should mirror it. Validate that the row count is positive.

**Sample test(s)**

```text
For upper-half rows = 3:
  *
 ***
*****
 ***
  *
```

**Copy-ready question**

```text
Write a Java program that uses nested loops to print a centered diamond made of star characters. Ask for the number of rows in the upper half, print 1, 3, 5, and so on stars while reducing leading spaces, then mirror the pattern for the lower half. Reject a non-positive row count.
```

---

## Suggested IntelliJ naming

Use a descriptive class name such as `Q01_FindMaximumBetweenTwoNumbers` and the same package name as the folder. Each file should contain one public class. For example, a question in package 1 begins with `package if_else_ladder_questions.package1;`.
