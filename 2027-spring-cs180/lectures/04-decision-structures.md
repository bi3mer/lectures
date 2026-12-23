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

# Decision Structures

Colan Biemer

---

# How Does a Program Choose?

---

## `boolean`

A `boolean` holds `true` or `false`. A comparison gives a `boolean`.

```java
int score = 85;
boolean passed = score >= 60;
System.out.println(passed);
System.out.println(score > 90);
```

<p class="caption">Console</p>

```text
true
false
```

---

## Relational Operators

<div class="small-table">
<center>

| Operator | Meaning                  | Example  | Result  |
| -------- | ------------------------ | -------- | ------- |
| `>`      | greater than             | `7 > 3`  | `true`  |
| `<`      | less than                | `7 < 3`  | `false` |
| `>=`     | greater than or equal to | `7 >= 7` | `true`  |
| `<=`     | less than or equal to    | `7 <= 3` | `false` |
| `==`     | equal to                 | `7 == 7` | `true`  |
| `!=`     | not equal to             | `7 != 7` | `false` |

</center>
</div>

`==` compares. A single `=` [stores a value](03-java-fundamentals.html#4).

---

## Predict: Comparisons

```java
int a = 7;
System.out.println(a >= 7);
System.out.println(a != 7);
System.out.println(a / 2 == 3.5);
```

What does it print?

<div class="choices">

**A.** `true` `false` `true`

**B.** `true` `false` `false`

**C.** `false` `false` `true`

**D.** `true` `true` `false`

</div>

---

## Answer: Comparisons

<p class="caption">Console</p>

```text
true
false
false
```

**B.** `a / 2` is [integer division](03-java-fundamentals.html#22), so it is 3, not 3.5.

---

## `if`

An **`if` statement** runs its block only when its condition is `true`.

```java
int score = 95;
if (score >= 90) {
  System.out.println("Great job");
}
System.out.println("Done");
```

<p class="caption">Console</p>

```text
Great job
Done
```

With `score = 70`, it prints only `Done`.

---

## `if` and `else`

An `else` block runs when the condition is `false`. Exactly one of the two blocks runs.

```java
int score = 45;
if (score >= 60) {
  System.out.println("Pass");
} else {
  System.out.println("Fail");
}
```

<p class="caption">Console</p>

```text
Fail
```

---

## Braces Every Time

Without braces, only the first statement belongs to the `if`, whatever the indentation says.

<!-- no-format -->

```java
int score = 45;
if (score >= 60)
  System.out.println("Pass");
  System.out.println("Well done");
```

<p class="caption">Console</p>

```text
Well done
```

The [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html#s4.1.1-braces-always-used) requires braces on every `if` and `else`, even for one line.

---

## Predict: The Semicolon

<!-- no-format -->

```java
int temp = 50;
if (temp > 100); {
  System.out.println("Too hot");
}
```

What does it print?

<div class="choices">

**A.** Nothing

**B.** `Too hot`

**C.** An error

**D.** `50`

</div>

---

## Answer: The Semicolon

<p class="caption">Console</p>

```text
Too hot
```

**B.** The `;` ends the `if` with an empty statement. The block after it is not part of the `if`, so it always runs.

---

## Variables Inside a Block

A variable declared inside a block is gone after its `}`, the same [scope](03-java-fundamentals.html#12) rule as before.

<!-- no-run -->

```java
int score = 95;
if (score >= 90) {
  String grade = "A";
}
System.out.println(grade); // error: cannot find symbol
```

Declare it before the `if` to use it after:

```java
int score = 95;
String grade = "B";
if (score >= 90) {
  grade = "A";
}
System.out.println(grade);
```

<p class="caption">Console</p>

```text
A
```

---

## Problem: Even or Odd

Print whether `n` is even or odd.

```java
int n = 7;
// fill in here
```

<p class="caption">Console</p>

```text
7 is odd
```

---

## Solution: Even or Odd

```java
int n = 7;
if (n % 2 == 0) {
  System.out.println(n + " is even");
} else {
  System.out.println(n + " is odd");
}
```

<p class="caption">Console</p>

```text
7 is odd
```

An even number leaves a [remainder](03-java-fundamentals.html#23) of 0.

---

## Problem: Largest of Two

Write [Largest of Two](01-algorithms-and-patterns.html#19) in Java.

```java
int a = 12;
int b = 30;
// fill in here
```

<p class="caption">Console</p>

```text
30
```

---

## Solution: Largest of Two

```java
int a = 12;
int b = 30;
if (a > b) {
  System.out.println(a);
} else {
  System.out.println(b);
}
```

<p class="caption">Console</p>

```text
30
```

[`Math.max(a, b)`](03-java-fundamentals.html#30) does the same thing in one call.

---

# What If There Are More Than Two Choices?

---

## `else if`

An `else if` chain checks each condition in order and runs the first block whose condition is `true`.

```java
int score = 85;
if (score >= 90) {
  System.out.println("A");
} else if (score >= 80) {
  System.out.println("B");
} else if (score >= 70) {
  System.out.println("C");
} else {
  System.out.println("F");
}
```

<p class="caption">Console</p>

```text
B
```

85 is also at least 70, but the chain stops at the first match.

---

## Predict: Order

```java
int score = 95;
if (score >= 70) {
  System.out.println("C");
} else if (score >= 80) {
  System.out.println("B");
} else if (score >= 90) {
  System.out.println("A");
}
```

What does it print?

<div class="choices">

**A.** `A`

**B.** `B`

**C.** `C`

**D.** `C` `B` `A`

</div>

---

## Answer: Order

<p class="caption">Console</p>

```text
C
```

**C.** 95 is at least 70, so the first block runs and the rest are skipped. Check the highest cutoff first.

---

## Nested `if`

An `if` inside another `if` makes a second choice only after the first one.

```java
boolean member = true;
int age = 70;
if (member) {
  if (age >= 65) {
    System.out.println("Senior member: 20% off");
  } else {
    System.out.println("Member: 10% off");
  }
} else {
  System.out.println("No discount");
}
```

<p class="caption">Console</p>

```text
Senior member: 20% off
```

---

## Predict: Nested

```java
int x = 5;
if (x > 3) {
  if (x > 10) {
    System.out.println("big");
  } else {
    System.out.println("medium");
  }
}
System.out.println("end");
```

What does it print?

<div class="choices">

**A.** `big` `end`

**B.** `medium` `end`

**C.** `end`

**D.** `medium`

</div>

---

## Answer: Nested

<p class="caption">Console</p>

```text
medium
end
```

**B.** 5 passes the outer test and fails the inner one. `end` is outside both, so it always prints.

---

## The Guard in Java

```java
int total = 0;
int count = 0;
if (count > 0) {
  System.out.println("Average: " + (double) total / count);
} else {
  System.out.println("No data");
}
```

<p class="caption">Console</p>

```text
No data
```

The [guard](01-algorithms-and-patterns.html#37) is an `if` around the step that can fail.

---

## Best So Far in Java

```java
int a = 72;
int b = 95;
int c = 88;
int best = a;
if (b > best) {
  best = b;
}
if (c > best) {
  best = c;
}
System.out.println(best);
```

<p class="caption">Console</p>

```text
95
```

[Best so far](01-algorithms-and-patterns.html#31), Sajaniemi's most-wanted holder, starts at the first value and checks each next one against it. With a loop, this works for any number of values.

---

## Comparing Doubles in an `if`

```java
double sum = 0.1 + 0.2;
if (Math.abs(sum - 0.3) < 0.000001) {
  System.out.println("Close enough");
} else {
  System.out.println("Different");
}
```

<p class="caption">Console</p>

```text
Close enough
```

`sum == 0.3` would be `false`, because [0.1 + 0.2 is not exactly 0.3](03-java-fundamentals.html#50).

---

## Problem: Shipping

Orders under $25 ship for $5.99, orders from $25 up to $50 ship for $2.99, and orders of $50 or more ship free.

```java
double total = 30;
// fill in here
```

<p class="caption">Console</p>

```text
Shipping: $2.99
```

---

## Solution: Shipping

```java
double total = 30;
double shipping;
if (total >= 50) {
  shipping = 0;
} else if (total >= 25) {
  shipping = 2.99;
} else {
  shipping = 5.99;
}
System.out.printf("Shipping: $%.2f%n", shipping);
```

<p class="caption">Console</p>

```text
Shipping: $2.99
```

---

## Problem: Water

Print whether water at `temp` degrees Celsius is ice (below 0), steam (100 or more), or water.

```java
double temp = 104.5;
// fill in here
```

<p class="caption">Console</p>

```text
steam
```

---

## Solution: Water

```java
double temp = 104.5;
if (temp < 0) {
  System.out.println("ice");
} else if (temp >= 100) {
  System.out.println("steam");
} else {
  System.out.println("water");
}
```

<p class="caption">Console</p>

```text
steam
```

---

## Problem: Largest of Three

Print the largest of three scores, using best so far.

```java
int a = 81;
int b = 64;
int c = 97;
// fill in here
```

<p class="caption">Console</p>

```text
97
```

---

## Solution: Largest of Three

```java
int a = 81;
int b = 64;
int c = 97;
int best = a;
if (b > best) {
  best = b;
}
if (c > best) {
  best = c;
}
System.out.println(best);
```

<p class="caption">Console</p>

```text
97
```

The two `if`s are separate on purpose: both checks must run, so no `else`.

---

# Where Did True and False Come From?

---

## 1854: The Laws of Thought

![bg right:35%](../images/george-boole.png)

In 1849, George Boole became the first professor of mathematics at Queen's College, Cork [[1]](#98).

In 1854, he published _The Laws of Thought_, which contains **Boolean algebra**: math on values that are only true or false [[1]](#98).

<span class="credit">Portrait: George Boole, from _The Illustrated London News_, 1865, [Commons](https://commons.wikimedia.org/wiki/File:Portrait_of_George_Boole.png), public domain</span>

---

## 1937: Logic in Circuits

![bg right:35%](../images/claude-shannon.jpg)

In 1937, Claude Shannon, a master's student at MIT, showed that Boolean algebra could simplify the relay circuits in telephone exchanges. The thesis was published in 1938 [[2]](#98).

Herman Goldstine called it "surely ... one of the most important master's theses ever written" [[2]](#98).

The thesis "became the foundation of practical digital circuit design" [[2]](#98): the circuits every `if` runs on.

<span class="credit">Photo: Claude Shannon around 1956, Bell Telephone Laboratories, via [Tekniska museet](<https://commons.wikimedia.org/wiki/File:C.E._Shannon._Tekniska_museet_43069_(2x3_crop).jpg>), CC BY 2.0</span>

---

## AND, OR, NOT

Boole's three operators, in Java:

<div class="small-table">
<center>

| Java   | Name | `true` when                   |
| ------ | ---- | ----------------------------- |
| `&&`   | AND  | both sides are `true`         |
| `\|\|` | OR   | at least one side is `true`   |
| `!`    | NOT  | the value after it is `false` |

</center>
</div>

---

## Truth Tables

<div class="small-table">
<center>

| `a`     | `b`     | `a && b` | `a \|\| b` | `!a`    |
| ------- | ------- | -------- | ---------- | ------- |
| `true`  | `true`  | `true`   | `true`     | `false` |
| `true`  | `false` | `false`  | `true`     | `false` |
| `false` | `true`  | `false`  | `true`     | `true`  |
| `false` | `false` | `false`  | `false`    | `true`  |

</center>
</div>

A **truth table** lists the result for every combination of inputs.

---

## `&&` and `||`

```java
int age = 20;
boolean member = false;
System.out.println(age >= 18 && member);
System.out.println(age >= 18 || member);
System.out.println(!member);
```

<p class="caption">Console</p>

```text
false
true
true
```

---

## Predict: Logic

```java
boolean a = true;
boolean b = false;
System.out.println(a && !b);
System.out.println(!(a || b));
```

What does it print?

<div class="choices">

**A.** `true` `true`

**B.** `true` `false`

**C.** `false` `false`

**D.** `false` `true`

</div>

---

## Answer: Logic

<p class="caption">Console</p>

```text
true
false
```

**B.** `!b` is `true`, so `a && !b` is `true`. `a || b` is `true`, and `!` flips it to `false`.

---

## Checking a Range

A range needs two comparisons joined by `&&`.

```java
int score = 85;
if (score >= 80 && score < 90) {
  System.out.println("B");
}
```

<p class="caption">Console</p>

```text
B
```

Math's `80 <= score < 90` does not work in Java: `80 <= score` is a `boolean`, and a `boolean` cannot be compared to 90.

<p class="caption">Console, compiling <code>if (80 &lt;= score &lt; 90)</code></p>

```text
Main.java:4: error: bad operand types for binary operator '<'
```

---

## Outside a Range

Outside a range needs `||`: the value is too low or too high.

```java
int temp = 104;
if (temp < 0 || temp > 100) {
  System.out.println("Out of range");
}
```

<p class="caption">Console</p>

```text
Out of range
```

No number is both below 0 and above 100, so `&&` here would never be `true`.

---

## Precedence

<div class="small-table">
<center>

| First to last | Operators         |
| ------------- | ----------------- |
| 1             | `!`               |
| 2             | `*` `/` `%`       |
| 3             | `+` `-`           |
| 4             | `<` `>` `<=` `>=` |
| 5             | `==` `!=`         |
| 6             | `&&`              |
| 7             | `\|\|`            |

</center>
</div>

`&&` comes before `||`, so `a || b && c` means `a || (b && c)`. Parentheses make it clear either way.

---

## Short-Circuit

Java stops reading `&&` once the left side is `false`, and `||` once the left side is `true`.

```java
int total = 300;
int count = 0;
if (count > 0 && total / count > 50) {
  System.out.println("High average");
} else {
  System.out.println("No average");
}
```

<p class="caption">Console</p>

```text
No average
```

`count > 0` is `false`, so `total / count` never runs. The left side is a [guard](01-algorithms-and-patterns.html#37).

---

## Predict: Short-Circuit

```java
int total = 300;
int count = 0;
if (total / count > 50 && count > 0) {
  System.out.println("High average");
} else {
  System.out.println("No average");
}
```

What happens?

<div class="choices">

**A.** `High average`

**B.** `No average`

**C.** A runtime error

**D.** A syntax error

</div>

---

## Answer: Short-Circuit

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Main.main(Main.java:5)
```

**C.** The division now runs first. The guard has to come on the left.

---

## `boolean` Variables

A `boolean` variable names a condition, so the `if` reads like a sentence.

```java
int age = 19;
boolean hasTicket = true;
boolean canEnter = age >= 18 && hasTicket;
if (canEnter) {
  System.out.println("Welcome");
}
```

<p class="caption">Console</p>

```text
Welcome
```

`if (canEnter == true)` works, but `if (canEnter)` says the same thing. A `boolean` set to `true` once and never back is a [found it](01-algorithms-and-patterns.html#33) flag.

---

## Problem: Leap Year

A year is a leap year if it divides by 4, except years that divide by 100, unless they also divide by 400.

```java
int year = 1900;
// fill in here
```

<p class="caption">Console</p>

```text
1900 is a leap year: false
```

---

## Solution: Leap Year

```java
int year = 1900;
boolean leap = year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
System.out.println(year + " is a leap year: " + leap);
```

<p class="caption">Console</p>

```text
1900 is a leap year: false
```

The parentheses matter: `&&` comes before `||`. Try 2024 (`true`) and 2000 (`true`).

---

## Problem: Valid Score

Print the score if it is from 0 to 100, and `Invalid score` if not.

```java
int score = 104;
// fill in here
```

<p class="caption">Console</p>

```text
Invalid score
```

---

## Solution: Valid Score

```java
int score = 104;
if (score < 0 || score > 100) {
  System.out.println("Invalid score");
} else {
  System.out.println("Score: " + score);
}
```

<p class="caption">Console</p>

```text
Invalid score
```

---

## The Conditional Operator

`condition ? a : b` is `a` when the condition is `true`, and `b` when it is `false`.

```java
int score = 72;
String result = score >= 60 ? "pass" : "fail";
System.out.println(result);
```

<p class="caption">Console</p>

```text
pass
```

It picks a value. An `if` runs statements.

---

## Predict: Conditional

```java
int a = 5;
int b = 9;
int max = a > b ? a : b;
System.out.println(max + (max % 2 == 0 ? " even" : " odd"));
```

What does it print?

<div class="choices">

**A.** `5 odd`

**B.** `9 even`

**C.** `9 odd`

**D.** `9`

</div>

---

## Answer: Conditional

<p class="caption">Console</p>

```text
9 odd
```

**C.** `5 > 9` is `false`, so `max` is 9. 9 is odd.

---

## When to Use It

```java
int score = 85;
String grade = score >= 90 ? "A" : score >= 80 ? "B" : score >= 70 ? "C" : "F";
System.out.println(grade);
```

<p class="caption">Console</p>

```text
B
```

It works, but it is hard to read. Use `? :` for one simple choice, and an [`else if` chain](#18) for more.

---

# How Do You Compare Text?

---

## Predict: `==` on Strings

```java
String a = "Ada";
String part = "a";
String b = "Ad" + part;
System.out.println(b);
System.out.println(a == b);
System.out.println(a.equals(b));
```

What does it print?

<div class="choices">

**A.** `Ada` `true` `true`

**B.** `Ada` `false` `true`

**C.** `Ada` `true` `false`

**D.** `Ada` `false` `false`

</div>

---

## Answer: `==` on Strings

<p class="caption">Console</p>

```text
Ada
false
true
```

**B.** For a `String`, `==` asks whether both are the same object in memory. `b` was built while the program ran, so it is a separate object holding the same letters. [`equals`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#equals(java.lang.Object)>) compares the letters. Always compare strings with `equals`.

---

## Ignoring Case

```java
String answer = "YES";
System.out.println(answer.equals("yes"));
System.out.println(answer.equalsIgnoreCase("yes"));
System.out.println(answer.toLowerCase().equals("yes"));
```

<p class="caption">Console</p>

```text
false
true
true
```

People type in any case. Compare with `equalsIgnoreCase`, or lowercase the input once and compare to lowercase text.

---

## Problem: Yes or No

Print `OK` if the answer is yes in any case, `Canceled` if it is no in any case, and `Please type yes or no` otherwise.

```java
String answer = "No";
// fill in here
```

<p class="caption">Console</p>

```text
Canceled
```

---

## Solution: Yes or No

```java
String answer = "No";
if (answer.equalsIgnoreCase("yes")) {
  System.out.println("OK");
} else if (answer.equalsIgnoreCase("no")) {
  System.out.println("Canceled");
} else {
  System.out.println("Please type yes or no");
}
```

<p class="caption">Console</p>

```text
Canceled
```

---

## 1963: ASCII

To compare text, a computer compares numbers. Which number stands for which character?

In May 1961, IBM engineer Bob Bemer sent a proposal to the X3.2 subcommittee of the American Standards Association. The first edition of **ASCII** was published in 1963 [[3]](#98).

ASCII put the letter A at 65 [[3]](#98). Those numbers are the [`char` codes](03-java-fundamentals.html#60) from deck 03.

---

## Character Codes

<div class="small-table">
<center>

| Characters     | Codes     |
| -------------- | --------- |
| `'0'` to `'9'` | 48 to 57  |
| `'A'` to `'Z'` | 65 to 90  |
| `'a'` to `'z'` | 97 to 122 |

</center>
</div>

```java
System.out.println('A' < 'a');
System.out.println((int) 'Z');
System.out.println('Z' < 'a');
```

<p class="caption">Console</p>

```text
true
90
true
```

Every uppercase letter comes before every lowercase letter.

---

## 1991: Unicode

ASCII had 128 codes: enough for English, and no other alphabet. The Unicode Consortium was incorporated on January 3, 1991, and published the first volume of _The Unicode Standard_ that October [[4]](#98).

Unicode is "designed to support the use of text in all of the world's writing systems that can be digitized" [[4]](#98). Its first 128 codes are the same as ASCII [[3]](#98), and Java's `char` uses it.

---

## `compareTo`

[`a.compareTo(b)`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#compareTo(java.lang.String)>) compares strings character by character, by their codes. It returns a negative number if `a` comes first, 0 if they are equal, and a positive number if `b` comes first.

```java
System.out.println("apple".compareTo("banana") < 0);
System.out.println("Ada".compareTo("Ada"));
System.out.println("Grace".compareTo("Alan") > 0);
```

<p class="caption">Console</p>

```text
true
0
true
```

Check whether the result is below or above 0. The exact number is the gap between the first characters that differ.

---

## Predict: `compareTo`

```java
int result = "Zebra".compareTo("apple");
System.out.println(result < 0);
```

What does it print?

<div class="choices">

**A.** `true`

**B.** `false`

**C.** `0`

**D.** An error

</div>

---

## Answer: `compareTo`

<p class="caption">Console</p>

```text
true
```

**A.** `'Z'` is 90 and `'a'` is 97, so "Zebra" comes first. Use `compareToIgnoreCase` to put them in dictionary order.

---

## Problem: First in Line

Print whichever name comes first in dictionary order, ignoring case.

```java
String first = "grace";
String second = "Ada";
// fill in here
```

<p class="caption">Console</p>

```text
Ada
```

---

## Solution: First in Line

```java
String first = "grace";
String second = "Ada";
if (first.compareToIgnoreCase(second) <= 0) {
  System.out.println(first);
} else {
  System.out.println(second);
}
```

<p class="caption">Console</p>

```text
Ada
```

---

## Comparing `char`

A `char` is a primitive, so `==` compares it correctly.

```java
String grade = "B+";
char letter = grade.charAt(0);
if (letter == 'A' || letter == 'B') {
  System.out.println("Honors");
}
```

<p class="caption">Console</p>

```text
Honors
```

`==` compares the values of primitives: `char`, `int`, `double`, and `boolean`. `String` is a class, so it needs `equals`.

---

# What If There Are Many Choices?

---

## A Long `else if`

```java
int day = 6;
if (day == 1) {
  System.out.println("Monday");
} else if (day == 2) {
  System.out.println("Tuesday");
} else if (day == 3) {
  System.out.println("Wednesday");
} else if (day == 4) {
  System.out.println("Thursday");
} else if (day == 5) {
  System.out.println("Friday");
} else {
  System.out.println("Weekend");
}
```

Every branch asks the same question: what is `day`?

---

## `switch`

A **`switch`** picks the `case` whose value matches, and runs only that case.

```java
int day = 6;
switch (day) {
  case 1 -> System.out.println("Monday");
  case 2 -> System.out.println("Tuesday");
  case 3 -> System.out.println("Wednesday");
  case 4 -> System.out.println("Thursday");
  case 5 -> System.out.println("Friday");
  case 6, 7 -> System.out.println("Weekend");
  default -> System.out.println("Not a day");
}
```

<p class="caption">Console</p>

```text
Weekend
```

`case 6, 7` matches either value. `default` runs when nothing matches; Google style requires one.

---

## Switching on Text

A `switch` works on `int`, `char`, and `String`, but not `double`.

```java
String level = "GOLD";
switch (level.toLowerCase()) {
  case "regular" -> System.out.println("5% off");
  case "gold" -> System.out.println("10% off");
  case "platinum" -> System.out.println("15% off");
  default -> System.out.println("Unknown level");
}
```

<p class="caption">Console</p>

```text
10% off
```

Lowercase the value once, so each `case` needs one spelling.

---

## Blocks in a Case

A case with more than one statement takes braces.

```java
char size = 'L';
switch (size) {
  case 'S' -> System.out.println("Small");
  case 'M' -> System.out.println("Medium");
  case 'L' -> {
    System.out.println("Large");
    System.out.println("Add $1.00");
  }
  default -> System.out.println("Unknown size");
}
```

<p class="caption">Console</p>

```text
Large
Add $1.00
```

---

## Predict: `switch`

```java
int month = 4;
switch (month) {
  case 12, 1, 2 -> System.out.println("Winter");
  case 3, 4, 5 -> System.out.println("Spring");
  case 6, 7, 8 -> System.out.println("Summer");
  default -> System.out.println("Fall");
}
```

What does it print?

<div class="choices">

**A.** `Winter`

**B.** `Spring`

**C.** `Spring` `Summer` `Fall`

**D.** `Fall`

</div>

---

## Answer: `switch`

<p class="caption">Console</p>

```text
Spring
```

**B.** An arrow case runs only its own code.

---

## Switch Expressions

A `switch` can also give back a value. Then it is a **switch expression**, and it ends with `;`.

```java
int day = 3;
String name =
    switch (day) {
      case 1 -> "Monday";
      case 2 -> "Tuesday";
      case 3 -> "Wednesday";
      case 4 -> "Thursday";
      case 5 -> "Friday";
      case 6, 7 -> "Weekend";
      default -> "Not a day";
    };
System.out.println(name);
```

<p class="caption">Console</p>

```text
Wednesday
```

A switch expression must cover every value, so it needs a `default`.

---

## `yield`

When a case needs more than one statement, put it in a block and give back the value with `yield`.

```java
int score = 77;
String grade =
    switch (score / 10) {
      case 10, 9 -> "A";
      case 8 -> "B";
      case 7 -> {
        System.out.println("Close to a B");
        yield "C";
      }
      default -> "F";
    };
System.out.println(grade);
```

<p class="caption">Console</p>

```text
Close to a B
C
```

---

## Predict: Switch Expression

```java
int sum = 7;
int points =
    switch (sum) {
      case 7 -> 10;
      case 11 -> 15;
      case 2, 3, 12 -> -5;
      default -> sum;
    };
System.out.println(points);
```

What does it print?

<div class="choices">

**A.** `7`

**B.** `10`

**C.** `-5`

**D.** `15`

</div>

---

## Answer: Switch Expression

<p class="caption">Console</p>

```text
10
```

**B.** The case for 7 gives back 10.

---

## The Old `switch`

Older code uses `:` and `break`. You will read it often.

```java
int day = 2;
switch (day) {
  case 1:
    System.out.println("Monday");
    break;
  case 2:
    System.out.println("Tuesday");
    break;
  default:
    System.out.println("Another day");
}
```

<p class="caption">Console</p>

```text
Tuesday
```

`break` ends the `switch`. Without it, the code keeps running into the next case.

---

## Predict: Missing `break`

```java
int day = 2;
switch (day) {
  case 1:
    System.out.println("Monday");
  case 2:
    System.out.println("Tuesday");
  case 3:
    System.out.println("Wednesday");
  default:
    System.out.println("Another day");
}
```

What does it print?

<div class="choices">

**A.** `Tuesday`

**B.** `Tuesday` `Wednesday`

**C.** `Tuesday` `Wednesday` `Another day`

**D.** Every day

</div>

---

## Answer: Missing `break`

<p class="caption">Console</p>

```text
Tuesday
Wednesday
Another day
```

**C.** Running into the next case is **fall-through**. It starts at the match and runs to the end. Arrow cases never fall through, so this course writes `switch` with arrows.

---

## 1990: The AT&T Crash

On January 15, 1990, AT&T's long-distance network failed. A month earlier, new software had been loaded into all 114 of its 4ESS switches, the computers that route calls [[5]](#98).

A message reached one switch while it was resetting, and "[The message] confused the software." AT&T's Larry Seese said: "The fault was in the code" [[5]](#98).

The same code ran on every switch, so the mistake was everywhere at once.

---

## Problem: Days in a Month

Print the days in a month (ignore leap years), using one `switch`.

```java
int month = 9;
// fill in here
```

<p class="caption">Console</p>

```text
30
```

---

## Solution: Days in a Month

```java
int month = 9;
int days =
    switch (month) {
      case 2 -> 28;
      case 4, 6, 9, 11 -> 30;
      default -> 31;
    };
System.out.println(days);
```

<p class="caption">Console</p>

```text
30
```

`default` is 31 here. A month of 13 would wrongly get 31, so a real program would [guard](01-algorithms-and-patterns.html#37) for 1 to 12 first.

---

## Problem: Calculator

Apply `op` to `a` and `b`. Print `Unknown operator` for any other `op`.

```java
int a = 12;
int b = 4;
char op = '/';
// fill in here
```

<p class="caption">Console</p>

```text
12 / 4 = 3
```

---

## Solution: Calculator

```java
int a = 12;
int b = 4;
char op = '/';
switch (op) {
  case '+' -> System.out.println(a + " + " + b + " = " + (a + b));
  case '-' -> System.out.println(a + " - " + b + " = " + (a - b));
  case '*' -> System.out.println(a + " * " + b + " = " + (a * b));
  case '/' -> System.out.println(a + " / " + b + " = " + (a / b));
  default -> System.out.println("Unknown operator");
}
```

<p class="caption">Console</p>

```text
12 / 4 = 3
```

What should the `/` case do if `b` is 0?

---

## Problem: Rock, Paper, Scissors

Print `Tie`, `You win`, or `You lose`.

```java
String you = "rock";
String computer = "scissors";
// fill in here
```

<p class="caption">Console</p>

```text
You win
```

Rock beats scissors, scissors beats paper, and paper beats rock.

---

## Solution: Rock, Paper, Scissors

<div class="small-code">

```java
String you = "rock";
String computer = "scissors";
if (you.equals(computer)) {
  System.out.println("Tie");
} else {
  boolean win =
      switch (you) {
        case "rock" -> computer.equals("scissors");
        case "scissors" -> computer.equals("paper");
        case "paper" -> computer.equals("rock");
        default -> false;
      };
  System.out.println(win ? "You win" : "You lose");
}
```

</div>

<p class="caption">Console</p>

```text
You win
```

---

## Problem: Safe Divide

Read two whole numbers and print the first divided by the second, with two decimals. Print `Cannot divide by 0` instead of crashing.

<p class="caption">Console, typing 7 and 0</p>

```text
First: 7
Second: 0
Cannot divide by 0
```

<p class="caption">Console, typing 7 and 2</p>

```text
First: 7
Second: 2
3.50
```

---

## Solution: Safe Divide

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("First: ");
int first = keyboard.nextInt();
System.out.print("Second: ");
int second = keyboard.nextInt();
if (second == 0) {
  System.out.println("Cannot divide by 0");
} else {
  System.out.printf("%.2f%n", (double) first / second);
}
```

Three ideas together: [`Scanner`](03-java-fundamentals.html#69), a [cast](03-java-fundamentals.html#39), and a guard.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

```java
int a = 72;
int b = 95;
int c = 0;
int best = a;
if (b > best) {
  best = b;
}
if (c > best) {
  best = c;
}
boolean anyZero = false;
if (a == 0 || b == 0 || c == 0) {
  anyZero = true;
}
int count = 3;
int total = a + b + c;
System.out.println(best + " " + anyZero + " " + total / count);
```

<p class="caption">Console</p>

```text
95 true 55
```

Which patterns does it use? What breaks if `count` is 0, and which pattern fixes it?

---

## Solution: Name the Patterns

- **Best so far:** `best` starts at `a` and keeps the larger value.
- **Found it:** `anyZero` starts `false` and turns `true` on a match.
- **Missing, a guard:** with `count` at 0, `total / count` stops the program.

<p class="caption">Editor, the guard</p>

```java
if (count > 0) {
  System.out.println(best + " " + anyZero + " " + total / count);
} else {
  System.out.println("No scores");
}
```

---

## Next Up: Loops and Files

[Loops and Files](05-loops-and-files.html)

---

## References

<div class="references">

[1] "George Boole," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/George_Boole](https://en.wikipedia.org/wiki/George_Boole) (accessed Dec. 23, 2026).

[2] "A Symbolic Analysis of Relay and Switching Circuits," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/A_Symbolic_Analysis_of_Relay_and_Switching_Circuits](https://en.wikipedia.org/wiki/A_Symbolic_Analysis_of_Relay_and_Switching_Circuits) (accessed Dec. 23, 2026).

[3] "ASCII," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/ASCII](https://en.wikipedia.org/wiki/ASCII) (accessed Dec. 23, 2026).

[4] "Unicode," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Unicode](https://en.wikipedia.org/wiki/Unicode) (accessed Dec. 23, 2026).

[5] P. G. Neumann, quoting _Telephony_, Jan. 22, 1990, p. 11, in _The Risks Digest_, vol. 9, no. 62, Feb. 26, 1990. Excerpt: "The crash of the AT&T network in 1990," _Telephone World_. [Online]. Available: [https://telephoneworld.org/landline-telephone-history/the-crash-of-the-att-network-in-1990/](https://telephoneworld.org/landline-telephone-history/the-crash-of-the-att-network-in-1990/) (accessed Dec. 23, 2026).

</div>
