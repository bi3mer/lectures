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
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# Java Fundamentals

Colan Biemer

---

# What Can a Variable Hold?

---

## Variables

A **variable** is a named place in [memory](02-computers-and-java.html#3) that holds one value.

```java
int score = 95;
System.out.println(score);
```

<p class="caption">Console</p>

```text
95
```

`int` is the variable's **type**: the kind of value it holds. `score` is its name, and `95` is its value.

---

## Declaring and Assigning

A **declaration** creates a variable. An **assignment** stores a value in it, replacing the old one.

```java
int count; // declaration
count = 3; // assignment
count = count + 1; // read count, add 1, store it back
System.out.println(count);
```

<p class="caption">Console</p>

```text
4
```

`=` means "store," not "is equal to." `count = count + 1` is the [counter](01-algorithms-and-patterns.html#29) step.

---

## Predict: Assignment

```java
int a = 5;
int b = a;
a = 9;
System.out.println(a + " " + b);
```

What does it print?

<div class="choices">

**A.** `9 9`

**B.** `9 5`

**C.** `5 9`

**D.** `5 5`

</div>

---

## Answer: Assignment

<p class="caption">Console</p>

```text
9 5
```

**B.** `int b = a` copies the 5 into `b`. Changing `a` later does not change `b`.

---

## Primitive Types

<div class="small-table">
<center>

| Type      | Holds                        | Example                 |
| --------- | ---------------------------- | ----------------------- |
| `int`     | whole numbers                | `int age = 19;`         |
| `long`    | bigger whole numbers         | `long views = 5L;`      |
| `double`  | numbers with a decimal point | `double gpa = 3.7;`     |
| `boolean` | `true` or `false`            | `boolean done = false;` |
| `char`    | one character, single quotes | `char grade = 'A';`     |

</center>
</div>

These are **primitive types**: built into Java, holding one plain value. Text uses `String`, which comes [later in this deck](#55).

---

## Naming Variables

A name can use letters, digits, `_`, and `$`. It cannot start with a digit or be a Java keyword such as `int` or `class`.

Case matters: `score` and `Score` are two different variables.

By convention, Java names use **camelCase**: start lowercase, and capitalize each word after the first, as in `totalScore` and `firstName`.

---

## Predict: Names

Which one is **not** a legal variable name?

<div class="choices">

**A.** `totalScore`

**B.** `_count`

**C.** `2ndPlace`

**D.** `firstName`

</div>

---

## Answer: Names

**C.** A name cannot start with a digit. `secondPlace` works.

<p class="caption">Console, compiling <code>int 2ndPlace = 2;</code></p>

```text
Main.java:3: error: not a statement
```

---

## Named Constants

A **named constant** is a `static final` variable, declared inside the class but above `main`. `final` means its value cannot change, and its name is all caps, with `_` between words.

```java
public class Main {
  static final int SQUARE_FEET_PER_ACRE = 43560;

  static void main(String[] args) {
    double squareFeet = 87120;
    System.out.println(squareFeet / SQUARE_FEET_PER_ACRE);
  }
}
```

<p class="caption">Console</p>

```text
2.0
```

A `final` variable inside `main` is not a constant in the [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html#s5.2.7-local-variable-names), so it keeps a camelCase name.

Jorma Sajaniemi calls this role a **fixed value**: "A data entity whose value does not change after initialization" [[1]](#93).

---

## Scope

A variable's **scope** is where it can be used: from its declaration to the `}` that closes its braces.

<!-- no-run -->

```java
static void main(String[] args) {
  int total = 10;
  {
    int bonus = 5;
    total = total + bonus;
  }
  System.out.println(bonus); // error: cannot find symbol
}
```

`total` works everywhere in `main`. `bonus` is gone after its `}`.

---

## 2014: Gangnam Style

On December 1, 2014, YouTube announced that Psy's "Gangnam Style" had passed the most views a 32-bit `int` can hold: 2,147,483,647 [[2]](#93).

> "We never thought a video would be watched in numbers greater than a 32-bit integer, but that was before we met Psy." [[2]](#93)

YouTube moved to 64-bit integers, which go up to 9,223,372,036,854,775,807 [[2]](#93). In Java, that is a `long`.

---

## Overflow

```java
int views = 2147483647;
views = views + 1;
System.out.println(views);

long bigViews = 2147483647L;
bigViews = bigViews + 1;
System.out.println(bigViews);
```

<p class="caption">Console</p>

```text
-2147483648
2147483648
```

**Overflow** is a result too big for its type. An `int` wraps around to its most negative value, with no error.

---

## `var`

`var` lets Java work out a variable's type from its first value.

```java
var count = 0; // an int
var price = 4.5; // a double
System.out.println(count + price);
```

<p class="caption">Console</p>

```text
4.5
```

The type is still fixed: `count = 2.5;` fails to compile. You may use `var`. I write the type out, so anyone reading the code sees it.

---

## Problem: Swap

Swap the values in `a` and `b`, so it prints `9 5`.

```java
int a = 5;
int b = 9;
// fill in here
System.out.println(a + " " + b);
```

<p class="caption">Console</p>

```text
9 5
```

---

## Solution: Swap

```java
int a = 5;
int b = 9;
int temp = a;
a = b;
b = temp;
System.out.println(a + " " + b);
```

<p class="caption">Console</p>

```text
9 5
```

`temp` is the [temporary](01-algorithms-and-patterns.html#35) pattern, in Java.

---

## Problem: Seconds in a Week

Declare named constants for 60 seconds a minute, 60 minutes an hour, 24 hours a day, and 7 days a week. Use them to print the seconds in a week.

<p class="caption">Console</p>

```text
604800
```

---

## Solution: Seconds in a Week

<div class="small-code">

```java
public class Main {
  static final int SECONDS_PER_MINUTE = 60;
  static final int MINUTES_PER_HOUR = 60;
  static final int HOURS_PER_DAY = 24;
  static final int DAYS_PER_WEEK = 7;

  static void main(String[] args) {
    int seconds = SECONDS_PER_MINUTE * MINUTES_PER_HOUR * HOURS_PER_DAY * DAYS_PER_WEEK;
    System.out.println(seconds);
  }
}
```

</div>

<p class="caption">Console</p>

```text
604800
```

---

# How Does Java Do Math?

---

## Arithmetic Operators

<div class="small-table">
<center>

| Operator | Meaning   | Example | Result |
| -------- | --------- | ------- | ------ |
| `+`      | add       | `7 + 2` | `9`    |
| `-`      | subtract  | `7 - 2` | `5`    |
| `*`      | multiply  | `7 * 2` | `14`   |
| `/`      | divide    | `7 / 2` | `3`    |
| `%`      | remainder | `7 % 2` | `1`    |

</center>
</div>

`7 / 2` is 3, which is the [JShell question](02-computers-and-java.html#21) from last time.

---

## Integer Division

When both sides of `/` are `int`, the result is an `int`: Java drops the decimal part.

```java
System.out.println(7 / 2);
System.out.println(7.0 / 2);
System.out.println(2 / 3);
```

<p class="caption">Console</p>

```text
3
3.5
0
```

It does not round: 2 / 3 is 0, not 1. Make one side a `double` to keep the decimal part.

---

## Remainder

`%` gives the remainder after whole-number division.

```java
int totalCents = 1234;
System.out.println(totalCents / 100); // dollars
System.out.println(totalCents % 100); // cents left over
System.out.println(17 % 2); // odd numbers leave 1
```

<p class="caption">Console</p>

```text
12
34
1
```

---

## Predict: Division

```java
System.out.println(17 / 5 + " " + 17 % 5);
```

What does it print?

<div class="choices">

**A.** `3.4 2`

**B.** `3 2`

**C.** `3 0`

**D.** `3.4 0`

</div>

---

## Answer: Division

<p class="caption">Console</p>

```text
3 2
```

**B.** 5 goes into 17 three whole times, with 2 left over.

---

## Order of Operations

`*`, `/`, and `%` happen before `+` and `-`. Operators at the same level go left to right. Parentheses go first.

```java
System.out.println(2 + 3 * 4);
System.out.println((2 + 3) * 4);
System.out.println(20 / 4 * 2);
```

<p class="caption">Console</p>

```text
14
20
10
```

---

## Predict: Precedence

```java
System.out.println(10 - 4 / 2 * 3);
```

What does it print?

<div class="choices">

**A.** `9`

**B.** `4`

**C.** `1`

**D.** `24`

</div>

---

## Answer: Precedence

<p class="caption">Console</p>

```text
4
```

**B.** `4 / 2` is 2, then `2 * 3` is 6, then `10 - 6` is 4.

---

## Compound Assignment

`total += score` is short for `total = total + score`. `-=`, `*=`, and `/=` work the same way.

```java
int total = 0;
total += 95;
total += 72;
total += 90;
System.out.println(total);
```

<p class="caption">Console</p>

```text
257
```

`+=` is how Java writes the [running total](01-algorithms-and-patterns.html#30).

---

## The `Math` Class

[`Math`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/Math.html) holds methods for common math.

```java
System.out.println(Math.pow(2, 10));
System.out.println(Math.sqrt(25));
System.out.println(Math.abs(-4.5));
System.out.println(Math.max(3, 8));
System.out.println(Math.min(3, 8));
System.out.println(Math.round(2.5));
```

<p class="caption">Console</p>

```text
1024.0
5.0
4.5
8
3
3
```

`Math.pow` and `Math.sqrt` always return a `double`.

---

## Predict: `Math`

```java
System.out.println(Math.sqrt(16) + Math.max(1, 2));
```

What does it print?

<div class="choices">

**A.** `6`

**B.** `6.0`

**C.** `42`

**D.** `4.02`

</div>

---

## Answer: `Math`

<p class="caption">Console</p>

```text
6.0
```

**B.** `Math.sqrt(16)` is the `double` 4.0. Adding the `int` 2 gives the `double` 6.0.

---

## Problem: Dollars and Cents

Print a price stored in cents as dollars and cents.

```java
int totalCents = 2507;
// fill in here
```

<p class="caption">Console</p>

```text
25 dollars and 7 cents
```

---

## Solution: Dollars and Cents

```java
int totalCents = 2507;
int dollars = totalCents / 100;
int cents = totalCents % 100;
System.out.println(dollars + " dollars and " + cents + " cents");
```

<p class="caption">Console</p>

```text
25 dollars and 7 cents
```

---

## Problem: Circle

Print the area of a circle with radius 3: pi times the radius squared. `Math.PI` holds pi.

<p class="caption">Console</p>

```text
28.274333882308138
```

---

## Solution: Circle

```java
double radius = 3;
double area = Math.PI * Math.pow(radius, 2);
System.out.println(area);
```

<p class="caption">Console</p>

```text
28.274333882308138
```

`double radius = 3` stores 3.0: Java widens an `int` into a `double` without asking.

---

# What Happens When Types Mix?

---

## Mixing `int` and `double`

When one side of an operator is a `double`, Java turns the other side into a `double` first.

```java
System.out.println(7 / 2.0);
System.out.println(3 * 1.5);
```

<p class="caption">Console</p>

```text
3.5
4.5
```

Going the other way fails, because it would lose the decimal part.

<p class="caption">Console, compiling <code>int x = 3.5;</code></p>

```text
Main.java:3: error: incompatible types: possible lossy conversion from double to int
```

---

## Casting

A **cast** converts a value to another type: put the type in parentheses before it.

```java
System.out.println((int) 3.99);

int total = 7;
int count = 2;
System.out.println(total / count);
System.out.println((double) total / count);
```

<p class="caption">Console</p>

```text
3
3
3.5
```

Casting to `int` cuts off the decimal part. It does not round.

---

## Predict: Casting

```java
System.out.println((double) (7 / 2));
System.out.println((double) 7 / 2);
```

What does it print?

<div class="choices">

**A.** `3.5` then `3.5`

**B.** `3.0` then `3.5`

**C.** `3.5` then `3.0`

**D.** `3` then `3.5`

</div>

---

## Answer: Casting

<p class="caption">Console</p>

```text
3.0
3.5
```

**B.** In the first line, `7 / 2` is already 3 before the cast. In the second, the cast happens first, so `/` divides a `double`.

---

## 1996: Ariane 5

On June 4, 1996, the first Ariane 5 rocket veered off course 37 seconds after launch and was destroyed [[3]](#93).

The cause was "a data conversion from a 64-bit floating point number to a 16-bit signed integer value" that overflowed. Ariane 5 flew faster sideways than Ariane 4, whose code it reused [[3]](#93).

The loss was more than US$370 million. An inquiry board headed by Jacques-Louis Lions found the cause [[3]](#93).

---

## The Same Cast in Java

A `short` is a 16-bit whole number, with a largest value of 32,767.

```java
double speed = 40000.5;
short stored = (short) speed;
System.out.println(stored);
```

<p class="caption">Console</p>

```text
-25536
```

A cast does what you tell it, even when the result is wrong. Java gives no error.

---

## Problem: Split the Bill

Three people split a $47 bill. Print each share with its decimal part.

```java
int bill = 47;
int people = 3;
// fill in here
```

<p class="caption">Console</p>

```text
15.666666666666666
```

---

## Solution: Split the Bill

```java
int bill = 47;
int people = 3;
double share = (double) bill / people;
System.out.println(share);
```

<p class="caption">Console</p>

```text
15.666666666666666
```

That is a lot of digits for money. [`printf`](#77) fixes that at the end of this deck.

---

## Problem: Whole Hours

A movie runs 2.75 hours. Print the whole hours, then the minutes left over.

<p class="caption">Console</p>

```text
2 hours and 45 minutes
```

---

## Solution: Whole Hours

```java
double length = 2.75;
int hours = (int) length;
int minutes = (int) ((length - hours) * 60);
System.out.println(hours + " hours and " + minutes + " minutes");
```

<p class="caption">Console</p>

```text
2 hours and 45 minutes
```

Cutting off is right here: 2.75 hours is 2 whole hours, not 3.

---

# Why Is 0.1 + 0.2 Not 0.3?

---

## Predict: 0.1 + 0.2

```java
System.out.println(0.1 + 0.2);
```

What does it print?

<div class="choices">

**A.** `0.3`

**B.** `0.30000000000000004`

**C.** `0.3000`

**D.** An error

</div>

---

## Answer: 0.1 + 0.2

<p class="caption">Console</p>

```text
0.30000000000000004
```

**B.** A `double` is stored in binary. Like 1/3 in decimal (0.333...), 0.1 has no exact binary form, so Java stores the closest value it can.

---

## 1985: IEEE 754

![bg right:35%](../images/william-kahan.jpg)

In 1985, the IEEE published IEEE 754, the first standard for floating-point arithmetic [[4]](#93). A `double` is one of its formats.

William Kahan was "the primary architect behind the IEEE 754-1985 standard" [[5]](#93). He received the 1989 Turing Award for "his fundamental contributions to numerical analysis" [[5]](#93).

<span class="credit">Photo: William Kahan in 2008, by [George M. Bergman](https://commons.wikimedia.org/wiki/File:William_Kahan_2008.jpg), CC BY-SA 4.0</span>

---

## 1991: Dhahran

On February 25, 1991, an Iraqi Scud missile hit a barracks in Dhahran, Saudi Arabia, killing 28 U.S. soldiers. The Patriot battery there failed to stop it [[6]](#93).

The battery had run for 100 hours. A time conversion was cut short in a 24-bit register, and each cut added up until the clock was off by one-third of a second: a 600-meter miss [[6]](#93).

Small errors in stored numbers add up.

---

## Comparing Doubles

```java
double sum = 0.1 + 0.2;
System.out.println(sum == 0.3);
System.out.println(Math.abs(sum - 0.3) < 0.000001);
```

<p class="caption">Console</p>

```text
false
true
```

`==` checks for exact equality, which `double` rarely gives. Check that two doubles are very close instead. The tests in your assignments compare doubles this way.

---

# How Do You Work With Text?

---

## Strings

A **string** is a sequence of characters. Java's type for it is [`String`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html), with a capital S, and its values go in double quotes.

```java
String name = "Ada";
char initial = 'A';
System.out.println(name);
System.out.println(initial);
```

<p class="caption">Console</p>

```text
Ada
A
```

`String` is a class, not a primitive type. A `char` holds one character, in single quotes.

---

## Concatenation

`+` joins strings. With a string on one side, `+` turns the other side into text.

```java
String first = "Ada";
String last = "Lovelace";
System.out.println(first + " " + last);
System.out.println("Total: " + 3 + 4);
System.out.println(3 + 4 + " total");
```

<p class="caption">Console</p>

```text
Ada Lovelace
Total: 34
7 total
```

`+` goes left to right. Once the left side is a string, every `+` after it joins text.

---

## Predict: Concatenation

```java
System.out.println(1 + 2 + "3" + 4 + 5);
```

What does it print?

<div class="choices">

**A.** `15`

**B.** `12345`

**C.** `3345`

**D.** `339`

</div>

---

## Answer: Concatenation

<p class="caption">Console</p>

```text
3345
```

**C.** `1 + 2` is the number 3. From `"3"` on, each `+` joins text.

---

## String Methods

```java
String name = "Grace Hopper";
System.out.println(name.length());
System.out.println(name.toUpperCase());
System.out.println(name.toLowerCase());
System.out.println(name.charAt(0));
System.out.println(name.charAt(6));
```

<p class="caption">Console</p>

```text
12
GRACE HOPPER
grace hopper
G
H
```

`charAt` counts from 0, and the space counts as a character. `name` itself does not change: each method returns a new value.

---

## `char` Is a Number

A `char` is stored as a number, its character code. `+` on two `char`s adds those numbers.

```java
char a = 'A';
char b = 'L';
System.out.println(a + b);
System.out.println("" + a + b);
```

<p class="caption">Console</p>

```text
141
AL
```

`'A'` is 65 and `'L'` is 76. Start with `""` to make `+` join text instead.

---

## Predict: Initials

```java
String first = "grace";
String last = "hopper";
String initials = first.toUpperCase().charAt(0) + "." + last.toUpperCase().charAt(0) + ".";
System.out.println(initials);
```

What does it print?

<div class="choices">

**A.** `G.H.`

**B.** `g.h.`

**C.** `143`

**D.** An error

</div>

---

## Answer: Initials

<p class="caption">Console</p>

```text
G.H.
```

**A.** `"."` is a string, so `+` joins text. Methods chain left to right: `toUpperCase()` first, then `charAt(0)` on its result.

---

## Escape Sequences

A backslash in a string starts an **escape sequence**, a code for a character you cannot type directly.

```java
System.out.println("Ada\tGrace");
System.out.println("Line one\nLine two");
System.out.println("She said \"hi\"");
System.out.println("C:\\Users");
```

<p class="caption">Console</p>

```text
Ada	Grace
Line one
Line two
She said "hi"
C:\Users
```

---

## Problem: Name Tag

Print the last name in uppercase, a comma, the first name as is, and how many letters the two names have in total.

```java
String first = "grace";
String last = "Hopper";
// fill in here
```

<p class="caption">Console</p>

```text
HOPPER, grace (11 letters)
```

---

## Solution: Name Tag

```java
String first = "grace";
String last = "Hopper";
int letters = first.length() + last.length();
System.out.println(last.toUpperCase() + ", " + first + " (" + letters + " letters)");
```

<p class="caption">Console</p>

```text
HOPPER, grace (11 letters)
```

---

## Problem: Last Letter

Print the last letter of `word`. The code should still work if `word` changes.

```java
String word = "Lovelace";
// fill in here
```

<p class="caption">Console</p>

```text
e
```

---

## Solution: Last Letter

```java
String word = "Lovelace";
System.out.println(word.charAt(word.length() - 1));
```

<p class="caption">Console</p>

```text
e
```

The positions run from 0 to `length() - 1`. `word.charAt(word.length())` stops the program with an error.

---

# How Does a Program Get Input?

---

## `Scanner`

A [`Scanner`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/Scanner.html) reads what the user types. It needs an `import` at the top of the file.

```java
import java.util.Scanner;

public class Main {
  static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);
    System.out.print("Age: ");
    int age = keyboard.nextInt();
    System.out.println("Next year you will be " + age + 1);
  }
}
```

<p class="caption">Console, typing 19</p>

```text
Age: 19
Next year you will be 191
```

Something is wrong with the last line. Why?

---

## Reading Numbers

The string came first, so `+ 1` joined text. Parentheses do the math first.

```java
System.out.print("Age: ");
int age = keyboard.nextInt();
System.out.println("Next year you will be " + (age + 1));
System.out.print("GPA: ");
double gpa = keyboard.nextDouble();
System.out.println("GPA: " + gpa);
```

<p class="caption">Console, typing 19 and 3.7</p>

```text
Age: 19
Next year you will be 20
GPA: 3.7
GPA: 3.7
```

---

## Reading Text

`next()` reads one word. `nextLine()` reads the rest of the line, spaces and all.

```java
System.out.print("Name: ");
String name = keyboard.nextLine();
System.out.println("Hi, " + name);
System.out.print("City: ");
String city = keyboard.next();
System.out.println("From " + city);
```

<p class="caption">Console, typing Ada Lovelace and New York</p>

```text
Name: Ada Lovelace
Hi, Ada Lovelace
City: New York
From New
```

---

## Predict: The Skipped Line

```java
System.out.print("Age: ");
int age = keyboard.nextInt();
System.out.print("Name: ");
String name = keyboard.nextLine();
System.out.println(name + " is " + age);
```

You type 19 and press Enter. What happens?

<div class="choices">

**A.** It waits for a name

**B.** It skips the name

**C.** An error

**D.** It prints `19 is 19`

</div>

---

## Answer: The Skipped Line

<p class="caption">Console, typing 19</p>

```text
Age: 19
Name:  is 19
```

**B.** `nextInt` reads the 19 but leaves the Enter behind. `nextLine` reads that leftover Enter as an empty line. Call `keyboard.nextLine();` once after `nextInt` to clear it.

---

## Problem: Tip

Read a bill and a tip percent, then print the tip and the total.

```java
Scanner keyboard = new Scanner(System.in);
// fill in here
```

<p class="caption">Console, typing 40 and 20</p>

```text
Bill: 40
Tip percent: 20
Tip: 8.0
Total: 48.0
```

---

## Solution: Tip

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("Bill: ");
double bill = keyboard.nextDouble();
System.out.print("Tip percent: ");
int percent = keyboard.nextInt();
double tip = bill * percent / 100;
System.out.println("Tip: " + tip);
System.out.println("Total: " + (bill + tip));
```

`bill * percent` is a `double`, so `/ 100` keeps the decimal part.

---

# How Do You Format Output?

---

## `printf`

[`System.out.printf`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/io/PrintStream.html#printf(java.lang.String,java.lang.Object...)>) prints a **format string**, filling each `%` code with the next value.

<div class="small-table">
<center>

| Code   | Prints                 | Example                 | Result     |
| ------ | ---------------------- | ----------------------- | ---------- |
| `%d`   | an `int`               | `printf("%d", 42)`      | `42`       |
| `%f`   | a `double`, 6 decimals | `printf("%f", 2.5)`     | `2.500000` |
| `%.2f` | a `double`, 2 decimals | `printf("%.2f", 2.567)` | `2.57`     |
| `%s`   | a `String`             | `printf("%s", "Ada")`   | `Ada`      |
| `%n`   | a new line             | `printf("Hi%n")`        | `Hi`       |

</center>
</div>

`printf` does not end the line on its own. End the format string with `%n`.

---

## Decimal Places

```java
double share = 47.0 / 3;
System.out.printf("Each pays $%.2f%n", share);
System.out.printf("%s scored %d%n", "Ada", 95);
```

<p class="caption">Console</p>

```text
Each pays $15.67
Ada scored 95
```

`%.2f` rounds to two decimal places. The values fill the `%` codes in order.

---

## Commas and Widths

```java
System.out.printf("$%,.2f%n", 60000.0);
System.out.printf("[%8.2f]%n", 3.14159);
System.out.printf("[%-8s]%n", "Ada");
```

<p class="caption">Console</p>

```text
$60,000.00
[    3.14]
[Ada     ]
```

`,` adds commas. A number after `%` is a **width**: pad to that many characters, on the left, or on the right with `-`.

---

## `String.format`

[`String.format`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#format(java.lang.String,java.lang.Object...)>) uses the same codes, but returns the string instead of printing it.

```java
double pay = 5000 * 12;
String money = String.format("$%,.2f", pay);
System.out.println("Annual pay: " + money);
```

<p class="caption">Console</p>

```text
Annual pay: $60,000.00
```

---

## Predict: `printf`

```java
System.out.printf("%s scored %.1f%n", "Grace", 92.36);
```

What does it print?

<div class="choices">

**A.** `Grace scored 92.36`

**B.** `Grace scored 92.3`

**C.** `Grace scored 92.4`

**D.** `%s scored %.1f`

</div>

---

## Answer: `printf`

<p class="caption">Console</p>

```text
Grace scored 92.4
```

**C.** `%.1f` keeps one decimal place and rounds: 92.36 becomes 92.4.

---

## A Table

Widths line up columns.

```java
System.out.printf("%-8s%6s%n", "Name", "Score");
System.out.printf("%-8s%6.1f%n", "Ada", 95.0);
System.out.printf("%-8s%6.1f%n", "Grace", 88.25);
System.out.printf("%-8s%6.1f%n", "Alan", 9.5);
```

<p class="caption">Console</p>

```text
Name     Score
Ada       95.0
Grace     88.3
Alan       9.5
```

---

## Problem: Receipt

Print the subtotal, a 6.25% tax, and the total, as money lined up on the right.

```java
public class Main {
  static final double TAX_RATE = 0.0625;

  static void main(String[] args) {
    double subtotal = 1234.5;
    // fill in here
  }
}
```

<p class="caption">Console</p>

```text
Subtotal: $  1,234.50
Tax:      $     77.16
Total:    $  1,311.66
```

---

## Solution: Receipt

<div class="small-code">

```java
public class Main {
  static final double TAX_RATE = 0.0625;

  static void main(String[] args) {
    double subtotal = 1234.5;
    double tax = subtotal * TAX_RATE;
    double total = subtotal + tax;
    System.out.printf("Subtotal: $%,10.2f%n", subtotal);
    System.out.printf("Tax:      $%,10.2f%n", tax);
    System.out.printf("Total:    $%,10.2f%n", total);
  }
}
```

</div>

<p class="caption">Console</p>

```text
Subtotal: $  1,234.50
Tax:      $     77.16
Total:    $  1,311.66
```

---

## Problem: Split the Bill Again

Redo [Split the Bill](#44) so each share prints as money.

<p class="caption">Console</p>

```text
Each of 3 pays $15.67
```

---

## Solution: Split the Bill Again

```java
int bill = 47;
int people = 3;
double share = (double) bill / people;
System.out.printf("Each of %d pays $%.2f%n", people, share);
```

<p class="caption">Console</p>

```text
Each of 3 pays $15.67
```

The variable keeps every digit. Only the printed text is rounded.

---

## Readable Code

<div class="small-code">

<!-- no-format -->

```java
// Hard to read
double x=47;int y=3;double z=x/y;System.out.printf("%.2f%n",z);
```

```java
// Easy to read
double bill = 47;
int people = 3;
double share = bill / people; // each person's part
System.out.printf("%.2f%n", share);
```

</div>

This course follows the [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html): names that say what a variable holds, one statement per line, and 2-space indents. Assignments grade readability.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
public class Main {
  static final double TIP_RATE = 0.2;

  static void main(String[] args) {
    double meal = 42.5;
    double total = 0;
    total += meal;
    total += meal * TIP_RATE;
    String first = "Grace";
    String second = "Ada";
    String temp = first;
    first = second;
    second = temp;
    System.out.printf("%s pays $%.2f, %s pays next time%n", first, total, second);
  }
}
```

</div>

<p class="caption">Console</p>

```text
Ada pays $51.00, Grace pays next time
```

Which patterns does it use, and which variable plays each role?

---

## Solution: Name the Patterns

- **Fixed value:** `TIP_RATE` never changes after it is set.
- **Running total:** `total` starts at 0 and adds the meal, then the tip. It is a [gatherer](01-algorithms-and-patterns.html#26).
- **Temporary:** `temp` holds Grace for a moment, so the [swap](#17) does not lose her.

`meal`, `first`, and `second` are plain values: not every variable is a pattern.

---

## Next Up: Decision Structures

[Decision Structures](04-decision-structures.html)

---

## References

<div class="references">

[1] J. Sajaniemi, "A list of data entity roles (v2)," Roles of Variables Home Page, Feb. 8, 2006. [Online]. Available: [http://saja.kapsi.fi/var_roles/role_list.html](http://saja.kapsi.fi/var_roles/role_list.html) (accessed Dec. 23, 2026).

[2] "Gangnam Style," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Gangnam_Style](https://en.wikipedia.org/wiki/Gangnam_Style) (accessed Dec. 23, 2026).

[3] "Ariane flight V88," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Ariane_flight_V88](https://en.wikipedia.org/wiki/Ariane_flight_V88) (accessed Dec. 23, 2026).

[4] "IEEE 754," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/IEEE_754](https://en.wikipedia.org/wiki/IEEE_754) (accessed Dec. 23, 2026).

[5] "William Kahan," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/William_Kahan](https://en.wikipedia.org/wiki/William_Kahan) (accessed Dec. 23, 2026).

[6] "MIM-104 Patriot," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/MIM-104_Patriot](https://en.wikipedia.org/wiki/MIM-104_Patriot) (accessed Dec. 23, 2026).

</div>
