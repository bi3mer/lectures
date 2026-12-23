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

# Arrays

Colan Biemer

---

# Why Not One Variable per Score?

---

## Five Scores

```java
int score1 = 72;
int score2 = 95;
int score3 = 88;
int score4 = 64;
int score5 = 91;
int total = score1 + score2 + score3 + score4 + score5;
System.out.println(total / 5.0);
```

<p class="caption">Console</p>

```text
82.0
```

A loop cannot step through `score1` to `score5`; they are five unrelated names. A class of 200 needs 200 names.

---

## 1957: FORTRAN

![bg right:30%](../images/john-backus.jpg)

John Backus "led the team that invented and implemented FORTRAN, the first widely used high-level programming language" [[2]](#35). The team included Richard Goldberg, Sheldon F. Best, and Harlan Herrick [[1]](#35).

IBM delivered the first FORTRAN compiler, for the IBM 704, in April 1957 [[1]](#35). The first of its 32 kinds of statements was `DIMENSION` [[1]](#35), which gave one name to many numbers.

<span class="credit">Photo: John Backus in 1989, by [Pierre Lescanne](https://commons.wikimedia.org/wiki/File:John_Backus_2.jpg), CC BY-SA 4.0</span>

---

## Arrays

An **array** holds a fixed number of values of one type under one name. Each value is an **element**, reached by its **index** in square brackets.

```java
int[] scores = new int[3];
scores[0] = 72;
scores[1] = 95;
System.out.println(scores[0] + " " + scores[1] + " " + scores[2]);
System.out.println(scores.length);
```

<p class="caption">Console</p>

```text
72 95 0
3
```

`new int[3]` makes three elements, all 0. `length` is a field, so it has no parentheses, unlike a `String`'s `length()`.

---

## Listing the Values

Braces list the starting values, and Java counts them.

```java
int[] scores = {72, 95, 88, 64, 91};
String[] names = {"Ada", "Grace", "Alan"};
System.out.println(scores.length + " scores, " + names.length + " names");
System.out.println(names[2]);
System.out.println(Arrays.toString(scores));
```

<p class="caption">Console</p>

```text
5 scores, 3 names
Alan
[72, 95, 88, 64, 91]
```

[`Arrays.toString`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/Arrays.html#toString(int%5B%5D)>) needs `import java.util.Arrays;`. Printing `scores` alone shows its type and a hash code, like `[I@1b6d3586`.

---

## Predict: The Second Score

```java
int[] scores = {72, 95, 88};
System.out.println(scores[1]);
```

<div class="choices">

**A.** 72

**B.** 95

**C.** 88

</div>

---

## Answer: The Second Score

<p class="caption">Console</p>

```text
95
```

**B.** Indexes start at 0, as with [`charAt`](03-java-fundamentals.html#59). The last index is `length - 1`.

---

## 1982: Start at Zero

FORTRAN and COBOL start counting at 1 [[3]](#35). In 1982, Edsger Dijkstra wrote "Why numbering should start at zero," and argued that zero is the most natural number to start an array's subscripts [[3]](#35).

One of his reasons: counting from 0, the length of a piece equals its upper bound minus its lower bound [[3]](#35). That is [`substring`](07-wrapper-classes-and-strings.html#34) again: `end - start`. C and Java arrays start at 0 [[3]](#35).

---

## Predict: One Past the End

```java
int[] scores = {72, 95, 88};
System.out.println(scores[3]);
```

<div class="choices">

**A.** 88

**B.** 0

**C.** It stops with an error

</div>

---

## Answer: One Past the End

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
```

**C.** Java checks every index against the length. What happens in a language that does not check?

---

## 2014: Heartbleed

In April 2014, a bug in OpenSSL, the code that secures many websites, was made public [[4]](#35). It came from "a missing bounds check" [[4]](#35).

A heartbeat message carries some text and its length. OpenSSL trusted the stated length "without regard to the actual size" of the text [[4]](#35). Ask for "bird" with a length of 500, and the reply holds "bird" plus whatever came next in memory. An attacker could "read up to 64 kibibytes of the victim's memory" [[4]](#35).

About 17% of the secure web servers certified by trusted authorities, "around half a million," were open to it [[4]](#35). In Java, the same read stops with the error on the last slide.

---

# How Do You Visit Every Element?

---

## A Loop over the Indexes

A `for` loop's [stepper](05-loops-and-files.html#29) makes a good index: start at 0 and stop before `length`.

```java
String[] names = {"Ada", "Grace", "Alan"};
for (int i = 0; i < names.length; i++) {
  System.out.println(i + ": " + names[i]);
}
```

<p class="caption">Console</p>

```text
0: Ada
1: Grace
2: Alan
```

`i <= names.length` would run once too many: [off by one](05-loops-and-files.html#32).

---

## The Enhanced `for`

When you need each value and not its index, the **enhanced `for`** hands you the elements in order.

```java
int[] scores = {72, 95, 88, 64, 91};
int total = 0;
for (int score : scores) {
  total += score;
}
System.out.println("Average: " + (double) total / scores.length);
```

<p class="caption">Console</p>

```text
Average: 82.0
```

Read the colon as "in": for each `score` in `scores`. [Five Scores](#3) is now one loop at any size.

---

## Best So Far in an Array

Start the [best so far](01-algorithms-and-patterns.html#31) at the first element, and keep its index too.

```java
int[] scores = {72, 95, 88, 64, 91};
int best = scores[0];
int bestIndex = 0;
for (int i = 1; i < scores.length; i++) {
  if (scores[i] > best) {
    best = scores[i];
    bestIndex = i;
  }
}
System.out.println("Best: " + best + " at index " + bestIndex);
```

<p class="caption">Console</p>

```text
Best: 95 at index 1
```

The loop starts at 1, because index 0 is already the best so far.

---

## Problem: Count Passing

Count the scores of 60 or more.

```java
int[] scores = {72, 45, 88, 59, 91, 60};
// fill in here
```

<p class="caption">Console</p>

```text
4 of 6 passed
```

---

## Solution: Count Passing

```java
int[] scores = {72, 45, 88, 59, 91, 60};
int passing = 0;
for (int score : scores) {
  if (score >= 60) {
    passing++;
  }
}
System.out.println(passing + " of " + scores.length + " passed");
```

<p class="caption">Console</p>

```text
4 of 6 passed
```

A [counter](01-algorithms-and-patterns.html#29) with an `if`. 60 counts, so `>=`.

---

## Problem: Find a Name

Print the index of "Alan", or -1 if he is not there.

```java
String[] names = {"Ada", "Grace", "Alan", "Linus"};
String target = "Alan";
// fill in here
```

<p class="caption">Console</p>

```text
Alan is at index 2
```

---

## Solution: Find a Name

```java
String[] names = {"Ada", "Grace", "Alan", "Linus"};
String target = "Alan";
int found = -1;
for (int i = 0; i < names.length; i++) {
  if (names[i].equals(target)) {
    found = i;
    break;
  }
}
System.out.println(target + " is at index " + found);
```

<p class="caption">Console</p>

```text
Alan is at index 2
```

[Found it](01-algorithms-and-patterns.html#33) with the index as the flag: -1 means "not yet," the same answer [`indexOf`](07-wrapper-classes-and-strings.html#32) gives. This is a **linear search**.

---

# What Happens When You Pass an Array?

---

## An Array as a Parameter

A parameter can be an array, written with its brackets. The method then works for any length.

```java
static void main(String[] args) {
  int[] quiz = {8, 10, 7};
  int[] exam = {72, 95, 88, 64, 91};
  System.out.println(average(quiz) + " " + average(exam));
}

static double average(int[] values) {
  int total = 0;
  for (int value : values) {
    total += value;
  }
  return (double) total / values.length;
}
```

<p class="caption">Console</p>

```text
8.333333333333334 82.0
```

`main`'s own `String[] args` is an array parameter too.

---

## Predict: Curve the Scores

```java
static void main(String[] args) {
  int[] scores = {72, 95};
  curve(scores);
  System.out.println(scores[0] + " " + scores[1]);
}

static void curve(int[] scores) {
  for (int i = 0; i < scores.length; i++) {
    scores[i] += 5;
  }
}
```

<div class="choices">

**A.** 72 95

**B.** 77 100

**C.** A compile error

</div>

---

## Answer: Curve the Scores

<p class="caption">Console</p>

```text
77 100
```

**B.** An array variable holds a **reference**: the address of the array. The method gets a copy of the address, so both names reach the same array. [Change the copy](06-methods.html#28) copied a number, not an address.

---

## Predict: Copy or Same?

```java
int[] a = {1, 2, 3};
int[] b = a;
b[0] = 99;
System.out.println(a[0]);
```

<div class="choices">

**A.** 1

**B.** 99

**C.** A compile error

</div>

---

## Answer: Copy or Same?

<p class="caption">Console</p>

```text
99
```

**B.** `b = a` copies the address, so there is still one array. For a second array, make a new one and copy each element:

```java
int[] a = {1, 2, 3};
int[] b = new int[a.length];
for (int i = 0; i < a.length; i++) {
  b[i] = a[i];
}
b[0] = 99;
System.out.println(a[0] + " " + b[0]);
```

<p class="caption">Console</p>

```text
1 99
```

---

## Returning an Array

A method can build an array and return it.

```java
static void main(String[] args) {
  System.out.println(Arrays.toString(countdown(5)));
}

static int[] countdown(int from) {
  int[] numbers = new int[from];
  for (int i = 0; i < from; i++) {
    numbers[i] = from - i;
  }
  return numbers;
}
```

<p class="caption">Console</p>

```text
[5, 4, 3, 2, 1]
```

---

## Splitting a Line

[`split`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/lang/String.html#split(java.lang.String)>) cuts a `String` at every match and returns the pieces as an array. It does [cut at a character](07-wrapper-classes-and-strings.html#37) for every comma at once.

```java
String line = "Ada,92,88,95";
String[] parts = line.split(",");
int total = 0;
for (int i = 1; i < parts.length; i++) {
  total += Integer.parseInt(parts[i]);
}
System.out.println(parts[0] + ": " + total);
```

<p class="caption">Console</p>

```text
Ada: 275
```

---

## Problem: Reverse in Place

Reverse the array without making a second one.

```java
int[] values = {1, 2, 3, 4, 5};
// fill in here
System.out.println(Arrays.toString(values));
```

<p class="caption">Console</p>

```text
[5, 4, 3, 2, 1]
```

---

## Solution: Reverse in Place

```java
int[] values = {1, 2, 3, 4, 5};
for (int i = 0; i < values.length / 2; i++) {
  int temp = values[i];
  values[i] = values[values.length - 1 - i];
  values[values.length - 1 - i] = temp;
}
System.out.println(Arrays.toString(values));
```

<p class="caption">Console</p>

```text
[5, 4, 3, 2, 1]
```

The [swap](03-java-fundamentals.html#17) with a temporary, done for each pair. Going to `length` would swap every pair back.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
double[] temps = {41.0, 44.5, 39.2, 47.8, 45.1};
double lowest = temps[0];
int rises = 0;
double sum = 0;
for (int i = 0; i < temps.length; i++) {
  if (temps[i] < lowest) {
    lowest = temps[i];
  }
  if (i > 0 && temps[i] > temps[i - 1]) {
    rises++;
  }
  sum += temps[i];
}
System.out.printf("Low %.1f, %d rises, average %.2f%n", lowest, rises, sum / temps.length);
```

</div>

<p class="caption">Console</p>

```text
Low 39.2, 2 rises, average 43.52
```

Name the role of `i`, `lowest`, `rises`, and `sum`. What does `temps[i - 1]` replace?

---

## Solution: Name the Patterns

<div class="small-table">
<center>

| Variable | Pattern                             |
| -------- | ----------------------------------- |
| `i`      | stepper, used as the index          |
| `lowest` | best so far, for the smallest value |
| `rises`  | counter                             |
| `sum`    | running total                       |

</center>
</div>

`temps[i - 1]` replaces the [follower](05-loops-and-files.html#39): the array still holds the value before. The `i > 0` guard keeps index -1 out.

---

## Next Up: ArrayLists

[ArrayLists](09-arraylists.html)

---

## References

<div class="references">

[1] "Fortran," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Fortran](https://en.wikipedia.org/wiki/Fortran) (accessed Dec. 23, 2026).

[2] "John Backus," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/John_Backus](https://en.wikipedia.org/wiki/John_Backus) (accessed Dec. 23, 2026).

[3] "Zero-based numbering," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Zero-based_numbering](https://en.wikipedia.org/wiki/Zero-based_numbering) (accessed Dec. 23, 2026).

[4] "Heartbleed," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Heartbleed](https://en.wikipedia.org/wiki/Heartbleed) (accessed Dec. 23, 2026).

</div>
