---
marp: true
theme: lecture
paginate: true
---

<style>
.caption { font-size: 20px; color: var(--secondary); }
.small-table table { font-size: 0.8em; }
/* Answer choices for the Predict slides, all on one line. */
.choices { display: flex; gap: 48px; }
/* Longer code, so it fits on one slide. */
.small-code pre { font-size: 0.8em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# Wrapper Classes and More String Methods

Colan Biemer

---

# When Is a Number Not a Number?

---

## Predict: Text Plus One

```java
String typed = "42";
int count = 42;
System.out.println(typed + 1);
System.out.println(count + 1);
```

<div class="choices">

**A.** 43, then 43

**B.** 421, then 43

**C.** 421, then 421

</div>

---

## Answer: Text Plus One

<p class="caption">Console</p>

```text
421
43
```

**B.** `"42"` is two characters, so `+` [joins text](03-java-fundamentals.html#56). A number that arrives as text, from a file line or a form, has to be turned into a number first.

---

## Parsing

To **parse** text is to read it as a value of another type. [`Integer.parseInt`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Integer.html#parseInt(java.lang.String)>) turns a `String` into an `int`; [`Double.parseDouble`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Double.html#parseDouble(java.lang.String)>) into a `double`.

```java
String typed = "42";
String price = "3.75";
int count = Integer.parseInt(typed);
double cost = Double.parseDouble(price);
System.out.println(count + 1);
System.out.println(cost * 2);
```

<p class="caption">Console</p>

```text
43
7.5
```

---

## Predict: Parse a Decimal

```java
String typed = "9.5";
int score = Integer.parseInt(typed);
System.out.println(score);
```

<div class="choices">

**A.** 9

**B.** 10

**C.** 9.5

**D.** It stops with an error

</div>

---

## Answer: Parse a Decimal

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "9.5"
```

**D.** `parseInt` reads whole numbers only; it does not round. `Double.parseDouble("9.5")` works.

---

## 2004: Gene Names Become Dates

Excel also parses text it is given, without asking. As "first reported in 2004," it "automatically and incorrectly converts certain gene names into dates" [[1]](#58).

The human gene MARCH1 "gets converted to the date March 1 (1-Mar)," and SEPT2 becomes "September 2 (2-Sep)" [[1]](#58). The original names are gone from the cell.

---

## 2016: One in Five

A 2016 study by Ziemann, Eren, and El-Osta checked the Excel files attached to genetics papers [[2]](#58).

In the journals they picked, 19.6% of the papers with gene lists in Excel files had gene name errors [[1]](#58). The authors "placed the blame with the researchers misusing Excel" [[1]](#58).

---

## 2020: Rename the Genes

In August 2020, the HUGO Gene Nomenclature Committee published new naming guidelines. "27 genes had been renamed, including changing MARCH1 to MARCHF1 and SEPT1 to SEPTIN1" [[1]](#58).

The scientists changed the names because the program would not change. In October 2023, Microsoft added a setting that turns the conversion off [[1]](#58).

Java never parses unless you call a parse method.

---

## Wrapper Classes

Each primitive type has a **wrapper class**: a class that holds one value of that type as an object and carries methods for it.

<div class="small-table">
<center>

| Primitive | Wrapper class | A method it carries    |
| --------- | ------------- | ---------------------- |
| `int`     | `Integer`     | `Integer.parseInt`     |
| `double`  | `Double`      | `Double.parseDouble`   |
| `char`    | `Character`   | `Character.isDigit`    |
| `boolean` | `Boolean`     | `Boolean.parseBoolean` |

</center>
</div>

They are in `java.lang`, like `String` and `Math`, so they need no `import`.

---

## 2004: Java 5 Boxes for You

Java 5 ("Tiger") came out on September 30, 2004 [[3]](#58). It added "automatic conversions between primitive types (such as `int`) and primitive wrapper classes (such as `Integer`)" [[3]](#58).

**Autoboxing** turns a primitive into its wrapper object. **Unboxing** turns the object back into the primitive [[4]](#58).

```java
Integer boxed = 42;
int plain = boxed + 1;
System.out.println(boxed + " " + plain);
```

<p class="caption">Console</p>

```text
42 43
```

---

## The Limits of an `int`

`Integer.MAX_VALUE` and `Integer.MIN_VALUE` hold the largest and smallest `int`, the edge where [overflow](03-java-fundamentals.html#14) starts.

```java
System.out.println(Integer.MAX_VALUE);
System.out.println(Integer.MIN_VALUE);
System.out.println(Integer.MAX_VALUE + 1);
System.out.println(Double.MAX_VALUE);
```

<p class="caption">Console</p>

```text
2147483647
-2147483648
-2147483648
1.7976931348623157E308
```

`Integer.MAX_VALUE` makes a good start for a [best so far](01-algorithms-and-patterns.html#31) search for the smallest value.

---

## Back to Text

`Integer.toString` and `String.valueOf` turn a number into a `String`. `Integer.toBinaryString` shows the bits the [hardware](02-computers-and-java.html#3) stores.

```java
int year = 2027;
String text = Integer.toString(year);
System.out.println(text.length());
System.out.println(String.valueOf(3.5) + "!");
System.out.println(Integer.toBinaryString(10));
```

<p class="caption">Console</p>

```text
4
3.5!
1010
```

---

## Predict: Two Boxes

```java
Integer a = 127;
Integer b = 127;
Integer c = 128;
Integer d = 128;
System.out.println(a == b);
System.out.println(c == d);
```

<div class="choices">

**A.** true, true

**B.** true, false

**C.** false, false

</div>

---

## Answer: Two Boxes

<p class="caption">Console</p>

```text
true
false
```

**B.** `==` on objects asks whether they are the same object, as with [`==` on Strings](04-decision-structures.html#57). Java "will always cache values in the range -128 to 127" [[5]](#58), so 127 is reused and 128 is not. Compare wrapper values with `equals`.

---

## Problem: Add the Text

Each amount arrived as text. Print their total.

```java
String first = "12";
String second = "30";
String third = "7.5";
// fill in here
```

<p class="caption">Console</p>

```text
Total: 49.5
```

---

## Solution: Add the Text

```java
String first = "12";
String second = "30";
String third = "7.5";
double total = 0;
total += Double.parseDouble(first);
total += Double.parseDouble(second);
total += Double.parseDouble(third);
System.out.println("Total: " + total);
```

<p class="caption">Console</p>

```text
Total: 49.5
```

A [running total](01-algorithms-and-patterns.html#30) again. `parseDouble` reads "12" too, so one method covers all three.

---

## Problem: Seconds

A stopwatch app saves times as text. Print the time in seconds.

```java
String minutes = "4";
String seconds = "35";
// fill in here
```

<p class="caption">Console</p>

```text
4:35 is 275 seconds
```

---

## Solution: Seconds

```java
String minutes = "4";
String seconds = "35";
int total = Integer.parseInt(minutes) * 60 + Integer.parseInt(seconds);
System.out.println(minutes + ":" + seconds + " is " + total + " seconds");
```

<p class="caption">Console</p>

```text
4:35 is 275 seconds
```

Parse before the math; `minutes * 60` on a `String` does not compile.

---

# What Kind of Character Is This?

---

## `Character` Methods

[`Character`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Character.html) answers questions about one `char`.

<div class="small-table">
<center>

| Method                         | `true` when the character is |
| ------------------------------ | ---------------------------- |
| `Character.isDigit(c)`         | 0 through 9                  |
| `Character.isLetter(c)`        | a letter                     |
| `Character.isLetterOrDigit(c)` | a letter or a digit          |
| `Character.isUpperCase(c)`     | an uppercase letter          |
| `Character.isLowerCase(c)`     | a lowercase letter           |
| `Character.isWhitespace(c)`    | a space, tab, or new line    |

</center>
</div>

They also work for letters outside English, which comparing against `'a'` and `'z'` misses.

---

## Sorting the Characters

```java
String text = "Ada 42!";
int letters = 0;
int digits = 0;
int other = 0;
for (int i = 0; i < text.length(); i++) {
  char c = text.charAt(i);
  if (Character.isLetter(c)) {
    letters++;
  } else if (Character.isDigit(c)) {
    digits++;
  } else {
    other++;
  }
}
System.out.println(letters + " letters, " + digits + " digits, " + other + " other");
```

<p class="caption">Console</p>

```text
3 letters, 2 digits, 2 other
```

Three [counters](01-algorithms-and-patterns.html#29), one per category. The space and `!` are "other."

---

## Changing Case

`Character.toUpperCase` and `Character.toLowerCase` return the changed `char`. A character that has no case comes back as it was.

```java
char first = 'g';
System.out.println(Character.toUpperCase(first));
System.out.println(Character.toUpperCase('7'));
System.out.println(Character.toLowerCase('Q'));
```

<p class="caption">Console</p>

```text
G
7
q
```

---

## Predict: Upper Plus One

```java
System.out.println(Character.toUpperCase('a') + 1);
```

<div class="choices">

**A.** A1

**B.** B

**C.** 66

**D.** An error

</div>

---

## Answer: Upper Plus One

<p class="caption">Console</p>

```text
66
```

**C.** `'A'` is the number 65, and a [`char` is a number](03-java-fundamentals.html#60). Adding an `int` gives an `int`. `(char) ('A' + 1)` gives `B`.

---

## Problem: Strong Password

A password is strong when it has at least 8 characters, a digit, and an uppercase letter.

```java
String password = "tiger2004";
// fill in here
```

<p class="caption">Console</p>

```text
tiger2004 is strong: false
```

---

## Solution: Strong Password

```java
String password = "tiger2004";
boolean hasDigit = false;
boolean hasUpper = false;
for (int i = 0; i < password.length(); i++) {
  char c = password.charAt(i);
  if (Character.isDigit(c)) {
    hasDigit = true;
  }
  if (Character.isUpperCase(c)) {
    hasUpper = true;
  }
}
boolean strong = password.length() >= 8 && hasDigit && hasUpper;
System.out.println(password + " is strong: " + strong);
```

<p class="caption">Console</p>

```text
tiger2004 is strong: false
```

Two [found it](01-algorithms-and-patterns.html#33) flags. "Tiger2004" is strong.

---

## Problem: Just the Digits

Keep only the digits of a phone number.

```java
String phone = "(215) 555-0134";
// fill in here
```

<p class="caption">Console</p>

```text
2155550134
```

---

## Solution: Just the Digits

```java
String phone = "(215) 555-0134";
String digits = "";
for (int i = 0; i < phone.length(); i++) {
  char c = phone.charAt(i);
  if (Character.isDigit(c)) {
    digits += c;
  }
}
System.out.println(digits);
```

<p class="caption">Console</p>

```text
2155550134
```

`digits` is a gatherer that collects characters instead of adding numbers.

---

# Where Is It in the Text?

---

## `indexOf`

[`indexOf`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#indexOf(java.lang.String)>) returns the position of the first match, and `lastIndexOf` the last. Both return -1 when there is no match.

```java
String name = "Grace Hopper";
System.out.println(name.indexOf('e'));
System.out.println(name.lastIndexOf('e'));
System.out.println(name.indexOf("Hop"));
System.out.println(name.indexOf('z'));
```

<p class="caption">Console</p>

```text
4
10
6
-1
```

Positions start at 0, as with `charAt`.

---

## Yes-or-No Searches

`contains`, `startsWith`, and `endsWith` return a `boolean`, so they go straight into an `if`.

```java
String file = "report-2027.txt";
System.out.println(file.contains("2027"));
System.out.println(file.startsWith("report"));
System.out.println(file.endsWith(".csv"));
```

<p class="caption">Console</p>

```text
true
true
false
```

All of them match case exactly. Call `toLowerCase()` first to ignore case.

---

## `substring`

[`substring(start, end)`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#substring(int,int)>) returns the characters from `start` up to, but not including, `end`. `substring(start)` runs to the end.

```java
String name = "Grace Hopper";
System.out.println(name.substring(0, 5));
System.out.println(name.substring(6));
```

<p class="caption">Console</p>

```text
Grace
Hopper
```

`end - start` is the length of the piece: 5 - 0 is 5 letters.

---

## Predict: The Middle

```java
String name = "Grace Hopper";
System.out.println(name.substring(2, 5));
```

<div class="choices">

**A.** ace

**B.** race

**C.** ac

**D.** ace H

</div>

---

## Answer: The Middle

<p class="caption">Console</p>

```text
ace
```

**A.** Positions 2, 3, and 4. Position 5, the space, is where it stops.

---

## Cut at a Character

`indexOf` finds the cut, and `substring` takes the pieces on each side of it.

```java
String line = "Ada,92";
int comma = line.indexOf(',');
String name = line.substring(0, comma);
int score = Integer.parseInt(line.substring(comma + 1));
System.out.println(name + " scored " + (score + 5) + " with the curve");
```

<p class="caption">Console</p>

```text
Ada scored 97 with the curve
```

`comma + 1` skips the comma itself. This is how a line of a file becomes values.

---

## Predict: No Comma

```java
String line = "Ada 92";
int comma = line.indexOf(',');
String name = line.substring(0, comma);
System.out.println(name);
```

<div class="choices">

**A.** Ada 92

**B.** An empty line

**C.** It stops with an error

</div>

---

## Answer: No Comma

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.StringIndexOutOfBoundsException: Range [0, -1) out of bounds for length 6
```

**C.** `indexOf` returned -1, and no position is -1. A [guard](01-algorithms-and-patterns.html#37) checks first: `if (comma == -1)`.

---

## Problem: Email Domain

Print everything after the `@`.

```java
String email = "grace.hopper@navy.mil";
// fill in here
```

<p class="caption">Console</p>

```text
navy.mil
```

---

## Solution: Email Domain

```java
String email = "grace.hopper@navy.mil";
int at = email.indexOf('@');
System.out.println(email.substring(at + 1));
```

<p class="caption">Console</p>

```text
navy.mil
```

---

## Problem: File Extension

Print the extension: the part after the last dot.

```java
String file = "lecture.notes.final.pdf";
// fill in here
```

<p class="caption">Console</p>

```text
pdf
```

---

## Solution: File Extension

```java
String file = "lecture.notes.final.pdf";
int dot = file.lastIndexOf('.');
System.out.println(file.substring(dot + 1));
```

<p class="caption">Console</p>

```text
pdf
```

`indexOf` would give "notes.final.pdf".

---

# Can You Change a `String`?

---

## Predict: Shout

```java
String name = "ada";
name.toUpperCase();
System.out.println(name);
```

<div class="choices">

**A.** ADA

**B.** ada

**C.** An error

</div>

---

## Answer: Shout

<p class="caption">Console</p>

```text
ada
```

**B.** A `String` is **immutable**: no method changes it. `toUpperCase` returns a new `String`, and this code throws it away, like [the lost answer](06-methods.html#18). Write `name = name.toUpperCase();`.

---

## Methods That Return a New `String`

<div class="small-code">

```java
String messy = "  Grace   ";
System.out.println("[" + messy.strip() + "]");
System.out.println("banana".replace('a', 'o'));
System.out.println("2027-03-15".replace("-", "/"));
System.out.println("ab".repeat(3));
System.out.println("".isEmpty() + " " + "   ".isEmpty() + " " + "   ".isBlank());
```

</div>

<p class="caption">Console</p>

```text
[Grace]
bonono
2027/03/15
ababab
true false true
```

`strip` cuts spaces from both ends. `isEmpty` asks for length 0; `isBlank` also accepts only spaces.

---

## 1999: Two Digits for a Year

"Many programs represented four-digit years with only the final two digits, e.g. 1985 as 85, making the year 2000 indistinguishable from 1900" [[6]](#58).

Worldwide, an estimated $308 billion was spent fixing it [[6]](#58).

```java
String date = "12/31/99";
int year = 1900 + Integer.parseInt(date.substring(6));
System.out.println(year);
```

<p class="caption">Console</p>

```text
1999
```

What does this print for "01/01/00"?

---

## 2000: A Baby Born 100 Years Old

On January 1, 2000, the code above gives 1900. "In Denmark, the first baby born on 1 January was recorded as being 100 years old" [[6]](#58).

In Greece, about 30,000 cash registers "printed receipts with dates in 1900" [[6]](#58). Most problems that day "were generally regarded as minor" [[6]](#58).

---

## Problem: Four-Digit Year

Many fixes used a **window**: two-digit years below 50 mean 20xx, and the rest mean 19xx.

```java
String date = "01/01/00";
// fill in here
```

<p class="caption">Console</p>

```text
01/01/00 is in 2000
```

---

## Solution: Four-Digit Year

```java
String date = "01/01/00";
int twoDigits = Integer.parseInt(date.substring(6));
int year;
if (twoDigits < 50) {
  year = 2000 + twoDigits;
} else {
  year = 1900 + twoDigits;
}
System.out.println(date + " is in " + year);
```

<p class="caption">Console</p>

```text
01/01/00 is in 2000
```

`parseInt("00")` is 0. The window only moves the problem to 2050.

---

## Problem: Fix the Name

Make the first letter uppercase and the rest lowercase.

```java
String name = "aDA";
// fill in here
```

<p class="caption">Console</p>

```text
Ada
```

---

## Solution: Fix the Name

```java
String name = "aDA";
String fixed = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
System.out.println(fixed);
```

<p class="caption">Console</p>

```text
Ada
```

`substring(0, 1)` is a `String`, so it has `toUpperCase`. With `charAt(0)` use `Character.toUpperCase`.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
String name = "grace brewster murray hopper";
String initials = "";
char previous = ' ';
for (int i = 0; i < name.length(); i++) {
  char c = name.charAt(i);
  if (previous == ' ' && Character.isLetter(c)) {
    initials += Character.toUpperCase(c);
  }
  previous = c;
}
System.out.println(initials);
```

</div>

<p class="caption">Console</p>

```text
GBMH
```

Name the role of `i`, `c`, `previous`, and `initials`. Why does `previous` start as a space?

---

## Solution: Name the Patterns

<div class="small-table">
<center>

| Variable   | Pattern                                    |
| ---------- | ------------------------------------------ |
| `i`        | stepper                                    |
| `c`        | most-recent holder                         |
| `previous` | [follower](05-loops-and-files.html#39)     |
| `initials` | gatherer: it collects one letter at a time |

</center>
</div>

A letter starts a word when the character before it is a space. The first letter has nothing before it, so `previous` starts as a pretend space.

---

## Next Up: Arrays

[Arrays](08-arrays.html)

---

## References

<div class="references">

[1] "Microsoft Excel," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Microsoft_Excel](https://en.wikipedia.org/wiki/Microsoft_Excel) (accessed Dec. 23, 2026).

[2] M. Ziemann, Y. Eren, and A. El-Osta, "Gene name errors are widespread in the scientific literature," _Genome Biol._, vol. 17, Art. no. 177, 2016, doi: [10.1186/s13059-016-1044-7](https://doi.org/10.1186/s13059-016-1044-7).

[3] "Java version history," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Java_version_history](https://en.wikipedia.org/wiki/Java_version_history) (accessed Dec. 23, 2026).

[4] Oracle, "Autoboxing and Unboxing," _The Java Tutorials_. [Online]. Available: [https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html](https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html) (accessed Dec. 23, 2026).

[5] Oracle, "Class Integer," _Java SE 27 API Specification_. [Online]. Available: [https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Integer.html](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Integer.html) (accessed Dec. 23, 2026).

[6] "Year 2000 problem," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Year_2000_problem](https://en.wikipedia.org/wiki/Year_2000_problem) (accessed Dec. 23, 2026).

</div>
