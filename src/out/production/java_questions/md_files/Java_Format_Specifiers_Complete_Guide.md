# Java Format Specifiers (`%`) — Simple Study Notes (Indian English)

<a id="index"></a>

## Index (Jump Links)

1. [Basic Structure of a `%` Placeholder](#1-basic-structure-of-a--placeholder)
2. [General Specifiers (Works for Anything, Including Collections)](#2-general-specifiers-works-for-anything-including-collections)
3. [Character and Whole Number Specifiers](#3-character-and-whole-number-specifiers)
4. [Decimal (Point) Number Specifiers](#4-decimal-point-number-specifiers)
5. [Date and Time Specifiers (`%t` and `%T`)](#5-date-and-time-specifiers-t-and-t)
6. [Special Specifiers That Need No Value (`%n` and `%%`)](#6-special-specifiers-that-need-no-value-n-and-)
7. [Extra Controls: Position, Flags, Width, and Dot Precision](#7-extra-controls-position-flags-width-and-dot-precision)
8. [Printing `List`, `Set`, `Map`, Arrays, and Own Classes](#8-printing-list-set-map-arrays-and-own-classes)
9. [Writing Our Own `logf` Method with Generic Varargs](#9-writing-our-own-logf-method-with-generic-varargs)
10. [Full Working Java Program and Output](#10-full-working-java-program-and-output)

---

<a id="1-basic-structure-of-a--placeholder"></a>

## 1. Basic Structure of a `%` Placeholder

Whenever you use `System.out.printf`, `String.format`, or `java.util.Formatter`, every `%` placeholder follows one fixed order:

```text
%[argument_index$][flags][width][.precision]conversion
```

- **Compulsory items:** Only `%` at the start and the `conversion` letter at the end are compulsory.
- **Optional items:** Everything written inside square brackets `[...]` is optional. You add them only when you want spacing, zero padding, comma formatting, or decimal rounding.
- **Capital letters:** If you write the letter in capital (`%S`, `%B`, `%H`, `%C`, `%X`, `%E`, `%G`, `%A`, `%T`), Java converts the final printed text into capital letters.

[Back to Index](#index)

---

<a id="2-general-specifiers-works-for-anything-including-collections"></a>

## 2. General Specifiers (Works for Anything, Including Collections)

These specifiers accept any value in Java — `int`, `String`, `List`, `Set`, `Map`, or your own class object.

| Specifier | Simple Meaning | What It Actually Does | Sample Output |
| :--- | :--- | :--- | :--- |
| `%s` / `%S` | String / Text | Calls `arg.toString()`. If the value is `null`, it prints `null`. If the class implements `Formattable`, it calls `formatTo()`. | `hello` / `HELLO` |
| `%b` / `%B` | Boolean | Prints `false` if value is `null`. For `boolean`/`Boolean`, prints `true` or `false`. For any other non-null object, it prints `true`. | `true` / `TRUE` |
| `%h` / `%H` | Hash code | Prints the hex version of `Integer.toHexString(arg.hashCode())`, or `null` if value is `null`. | `5e91993f` |

[Back to Index](#index)

---

<a id="3-character-and-whole-number-specifiers"></a>

## 3. Character and Whole Number Specifiers

Use these only for single characters and whole numbers (`byte`, `short`, `int`, `long`, and `BigInteger`). If you pass a `String` or decimal number by mistake, Java throws `IllegalFormatConversionException`.

| Specifier | Simple Meaning | What It Actually Does | Sample Output |
| :--- | :--- | :--- | :--- |
| `%c` / `%C` | Single character | Prints a `char`, `Character`, or valid Unicode number (`byte`, `short`, `int`). | `A` |
| `%d` | Normal whole number (base 10) | Prints counting numbers without decimal point. Does not work for `char`, `float`, or `double`. | `22` |
| `%o` | Octal number (base 8) | Converts the whole number into base 8 and prints it. | `26` (for `22`) |
| `%x` / `%X` | Hex number (base 16) | Converts the whole number into base 16 using `a-f` (`%x`) or `A-F` (`%X`). | `16` / `1A` |

[Back to Index](#index)

---

<a id="4-decimal-point-number-specifiers"></a>

## 4. Decimal (Point) Number Specifiers

Use these for `float`, `double`, and `BigDecimal`. If you do not give a precision, Java prints **6 digits** by default.

| Specifier | Simple Meaning | What It Actually Does | Sample Output |
| :--- | :--- | :--- | :--- |
| `%f` | Normal decimal number | Prints standard point number (`95.678000` by default). | `95.68` (with `%.2f`) |
| `%e` / `%E` | Scientific form | Prints number using power of 10 notation (`e` or `E`). | `9.567800e+01` |
| `%g` / `%G` | Auto short form | Automatically picks normal decimal or scientific form depending on how big or small the number is. | `95.6780` |
| `%a` / `%A` | Hex decimal form | Prints `float`/`double` with hex digits and binary power `p`. Does not work for `BigDecimal`. | `0x1.7eb645a1cac08p6` |

[Back to Index](#index)

---

<a id="5-date-and-time-specifiers-t-and-t"></a>

## 5. Date and Time Specifiers (`%t` and `%T`)

Date and time placeholders always have two letters: `%t` (or `%T` for capital letters) plus one extra letter. They work with `long` (milliseconds), `Date`, `Calendar`, and `java.time` classes (`LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`, `Instant`).

### 5.1 Time Letters

| Specifier | Simple Meaning | Sample Output |
| :--- | :--- | :--- |
| `%tH` | Hour in 24-hour clock with 2 digits (`00`-`23`) | `14` |
| `%tI` | Hour in 12-hour clock with 2 digits (`01`-`12`) | `02` |
| `%tk` | Hour in 24-hour clock without extra zero (`0`-`23`) | `14` |
| `%tl` | Hour in 12-hour clock without extra zero (`1`-`12`) | `2` |
| `%tM` | Minutes with 2 digits (`00`-`59`) | `31` |
| `%tS` | Seconds with 2 digits (`00`-`59`) | `00` |
| `%tL` | Milliseconds with 3 digits (`000`-`999`) | `000` |
| `%tN` | Nanoseconds with 9 digits (`000000000`-`999999999`) | `000000000` |
| `%tp` / `%Tp` | Small `am`/`pm` or capital `AM`/`PM` | `pm` / `PM` |
| `%tz` | Time zone number offset from GMT | `+0530` |
| `%tZ` | Short name of time zone | `IST` |
| `%ts` | Total seconds since `1970-01-01 00:00:00 UTC` | `1798707660` |
| `%tQ` | Total milliseconds since `1970-01-01 00:00:00 UTC` | `1798707660000` |

### 5.2 Date Letters

| Specifier | Simple Meaning | Sample Output |
| :--- | :--- | :--- |
| `%tB` | Full month name | `December` |
| `%tb` / `%th` | Short month name | `Dec` |
| `%tA` | Full day name | `Thursday` |
| `%ta` | Short day name | `Thu` |
| `%tY` | Full 4-digit year | `2026` |
| `%ty` | Last 2 digits of year (`00`-`99`) | `26` |
| `%tC` | Century part of year (2 digits) | `20` |
| `%tm` | Month number with 2 digits (`01`-`12`) | `12` |
| `%td` | Day of month with 2 digits (`01`-`31`) | `31` |
| `%te` | Day of month without leading zero (`1`-`31`) | `31` |
| `%tj` | Day count inside the full year (`001`-`366`) | `365` |

### 5.3 Ready-Made Combined Shortcuts

| Specifier | Same As Writing | Sample Output |
| :--- | :--- | :--- |
| `%tR` | `%tH:%tM` | `14:31` |
| `%tT` | `%tH:%tM:%tS` | `14:31:00` |
| `%tr` | `%tI:%tM:%tS %Tp` | `02:31:00 PM` |
| `%tD` | `%tm/%td/%ty` | `12/31/26` |
| `%tF` | `%tY-%tm-%td` (ISO format) | `2026-12-31` |
| `%tc` | Full date and time together | `Thu Dec 31 14:31:00 IST 2026` |

[Back to Index](#index)

---

<a id="6-special-specifiers-that-need-no-value-n-and-"></a>

## 6. Special Specifiers That Need No Value (`%n` and `%%`)

Do not pass any variable for these two — they work on their own:

| Specifier | Simple Meaning | What It Actually Does |
| :--- | :--- | :--- |
| `%n` | New line | Moves cursor to next line properly on Linux, macOS (`
`), and Windows (`
`). Always prefer `%n` instead of `
` inside `printf`. |
| `%%` | Normal `%` symbol | Prints one `%` sign on screen without treating it as a placeholder. |

[Back to Index](#index)

---

<a id="7-extra-controls-position-flags-width-and-dot-precision"></a>

## 7. Extra Controls: Position, Flags, Width, and Dot Precision

### 7.1 Picking Value Position (`1$`, `2$`, `<`)

- **`1$`, `2$`, ...:** Picks the exact argument by counting from 1. Example: `%2$s` prints the second value passed.
- **`<` symbol:** Reuses the same value used by the previous `%` placeholder. Example: `%tF %<tT` prints both date and time from one variable without passing it twice.

### 7.2 Flags

| Flag | What It Does in Simple Words | Pattern | Output |
| :--- | :--- | :--- | :--- |
| `-` | Shifts text to the left side inside the given width (default is right side). | `[%-6s]` with `"Java"` | `[Java  ]` |
| `+` | Always shows `+` or `-` sign before numbers. | `%+d` with `22` | `+22` |
| ` ` (space) | Keeps one blank space before positive numbers so they line up neatly with negative numbers. | `% d` with `22` | ` 22` |
| `0` | Fills empty left spaces with zeros (you must give width also). | `%05d` with `22` | `00022` |
| `,` | Puts comma separators in big numbers according to locale. | `%,d` with `1250000` | `1,250,000` |
| `(` | Puts negative numbers inside brackets instead of minus sign. | `%(d` with `-42` | `(42)` |
| `#` | Adds prefix or decimal point (`0x` for `%x`, `0` for `%o`, dot always shown for `%f`/`%e`). | `%#x` with `26` | `0x1a` |

### 7.3 Width and Dot Precision

- **`width` (whole number):** Tells Java the minimum spaces to reserve. If text is shorter, Java pads blank spaces (or `0` when using the `0` flag).
- **`.precision` (dot + whole number):**
  - With `%f` and `%e`: decides how many digits come after the decimal point (`%.2f` changes `95.678` to `95.68`).
  - With `%g`: decides total important digits.
  - With `%s`, `%b`, and `%h`: cuts the text after that many characters (`%.3s` changes `"Formatter"` to `"For"`).

[Back to Index](#index)

---

<a id="8-printing-list-set-map-arrays-and-own-classes"></a>

## 8. Printing `List`, `Set`, `Map`, Arrays, and Own Classes

- **`List`, `Set`, `Map`, `Queue`:** Just use `%s`. All Java collection classes already override `toString()`, so they print cleanly as `[hello, hey, hii]`, `[10, 20, 30]`, and `{age=22}`.
- **Plain arrays (`int[]`, `String[]`):** Do not pass raw arrays directly to `%s` — Java will print memory-style text like `[Ljava.lang.String;@15db9742`. First wrap them with `Arrays.toString(arr)` (or `Arrays.deepToString(arr)` for 2D arrays).
- **Your own custom class:** Override `public String toString()` inside your class so `%s` shows actual field values instead of `ClassName@hash`.

[Back to Index](#index)

---

<a id="9-writing-our-own-logf-method-with-generic-varargs"></a>

## 9. Writing Our Own `logf` Method with Generic Varargs

```java
@SafeVarargs
static <T> void logf(String str, T... val) {
    System.out.printf(str, (Object[]) val);
}
```

- **Keep `<T>` before `void`:** In Java, generic type `<T>` always comes before the return type.
- **Cast `(Object[]) val`:** This tells `printf(String format, Object... args)` to open `val` item by item instead of treating the whole array as one single object.
- **Add `@SafeVarargs`:** Removes the compiler warning on `static`, `final`, or `private` methods when we only read values from `val`.
- **Two common errors to watch out for:**
  - `MissingFormatArgumentException`: You wrote more `%` placeholders than values passed (or forgot to pass `val` inside `System.out.printf`).
  - `IllegalFormatConversionException`: Wrong placeholder for the value type (for example, writing `%d` for `String name` instead of `%s`).

[Back to Index](#index)

---

<a id="10-full-working-java-program-and-output"></a>

## 10. Full Working Java Program and Output

```java
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AllFormatSpecifiersDemo {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.of(2026, 12, 31, 14, 31, 0);
        List<String> items = List.of("hello", "hey", "hii");
        Set<Integer> nums = Set.of(10, 20);
        Map<String, Integer> scores = Map.of("age", 22);
        int[] raw = {1, 2, 3};

        logf("Padded text : [%-10s] | Cut text: [%.3s]%n", "Java", "Formatter");
        logf("Numbers     : %+06d | %,d | %#x | %#o%n", 22, 1250000, 26, 22);
        logf("Decimals    : %.2f | %.2e | %.4g%n", 95.678, 95.678, 95.678);
        logf("Collections : %s | %s | %s%n", items, nums, scores);
        logf("Raw array   : %s%n", Arrays.toString(raw));
        logf("Bool & Hash : %b | %h%n", items, items);
        logf("Date & Time : %tF %<tT (%<tA)%n", now);
        logf("Progress    : 100%%%n");
    }

    @SafeVarargs
    static <T> void logf(String str, T... val) {
        System.out.printf(str, (Object[]) val);
    }
}
```

### Console Output

```text
Padded text : [Java      ] | Cut text: [For]
Numbers     : +00022 | 1,250,000 | 0x1a | 026
Decimals    : 95.68 | 9.57e+01 | 95.68
Collections : [hello, hey, hii] | [10, 20] | {age=22}
Raw array   : [1, 2, 3]
Bool & Hash : true | 5e91993f
Date & Time : 2026-12-31 14:31:00 (Thursday)
Progress    : 100%
```

[Back to Index](#index)
