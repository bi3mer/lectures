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

# Methods

Colan Biemer

---

# Why Write the Same Code Twice?

---

## Two Averages

```java
int total1 = 72 + 95 + 88;
System.out.printf("Ada: %.1f%n", total1 / 3.0);
int total2 = 64 + 70 + 91;
System.out.printf("Alan: %.1f%n", total2 / 2.0);
```

<p class="caption">Console</p>

```text
Ada: 85.0
Alan: 112.5
```

The second copy divides by 2. Copied code means every fix has to be made in every copy, and one gets missed.

---

## 1949: EDSAC

![bg right:40%](../images/edsac.jpg)

On 6 May 1949, EDSAC "ran its first programs": a table of square numbers and a list of primes [[1]](#38). Maurice Wilkes and his team built it at the University of Cambridge Mathematical Laboratory [[1]](#38).

The first program was written by Beatrice Worsley [[1]](#38). Every program had to do the same small jobs again, like printing a number.

<span class="credit">Photo: EDSAC, 1948, © [Computer Laboratory, University of Cambridge](<https://commons.wikimedia.org/wiki/File:EDSAC_(19).jpg>), CC BY 2.0</span>

---

## 1951: The Closed Subroutine

Wilkes, David Wheeler, and Stanley Gill "are generally credited with the formal invention" of the **closed sub-routine**: code written once and jumped to from anywhere, which then jumps back [[2]](#38).

The jump to one "was often called a Wheeler Jump" [[3]](#38). Wheeler earned the world's first PhD in computer science in 1951 [[3]](#38).

The idea came earlier: Alan Turing discussed subroutines in 1945, and John Mauchly and Kathleen Antonelli had conceived it working on ENIAC [[2]](#38). Java calls a subroutine a **method**.

---

# How Do You Write a Method?

---

## A `void` Method

A **method** is a named block of code that runs when it is called. A `void` method does a job and hands nothing back.

```java
static void main(String[] args) {
  printLine();
  System.out.println("Report");
  printLine();
}

static void printLine() {
  System.out.println("----------");
}
```

<p class="caption">Console</p>

```text
----------
Report
----------
```

The first line, `static void printLine()`, is the **header**; the braces hold the **body**.

---

## Predict: Who Calls Whom?

```java
static void main(String[] args) {
  System.out.println("A");
  first();
  System.out.println("D");
}

static void first() {
  System.out.println("B");
  second();
}

static void second() {
  System.out.println("C");
}
```

<div class="choices">

**A.** A B C D

**B.** A D B C

**C.** A B D C

**D.** A D

</div>

---

## Answer: Who Calls Whom?

<p class="caption">Console</p>

```text
A
B
C
D
```

**A.** A call jumps into the method, and when the method ends, Java returns to the line after the call. `first` waits while `second` runs.

---

## Parameters and Arguments

A **parameter** is a variable in the header that receives a value. An **argument** is the value the call passes in.

```java
static void main(String[] args) {
  printLine(5);
  printLine(12);
}

static void printLine(int width) {
  for (int i = 0; i < width; i++) {
    System.out.print("-");
  }
  System.out.println();
}
```

<p class="caption">Console</p>

```text
-----
------------
```

`width` is the parameter; 5 and 12 are arguments.

---

## Several Parameters

Separate parameters with commas, each with its own type. Arguments match them by position.

```java
static void main(String[] args) {
  greet("Ada", 3);
  greet("Grace", 1);
}

static void greet(String name, int visits) {
  System.out.println("Welcome back, " + name + ". Visit " + visits + ".");
}
```

<p class="caption">Console</p>

```text
Welcome back, Ada. Visit 3.
Welcome back, Grace. Visit 1.
```

---

## Predict: Wrong Order

```java
static void main(String[] args) {
  greet(3, "Ada");
}

static void greet(String name, int visits) {
  System.out.println("Welcome back, " + name + ". Visit " + visits + ".");
}
```

<div class="choices">

**A.** Welcome back, Ada. Visit 3.

**B.** Welcome back, 3. Visit Ada.

**C.** A compile error

</div>

---

## Answer: Wrong Order

<p class="caption">Console</p>

```text
Main.java:3: error: method greet in class Main cannot be applied to given types;
  greet(3, "Ada");
  ^
  required: String,int
  found:    int,String
  reason: argument mismatch; int cannot be converted to String
1 error
error: compilation failed
```

**C.** Java matches arguments by position, and 3 cannot go into a `String` parameter. Swapping two `int` arguments would compile and give a [logic error](02-computers-and-java.html#18).

---

# How Does a Method Hand Back an Answer?

---

## `return`

A **value-returning method** names the type it hands back in its header, in place of `void`. `return` ends the method and sends the value to the call.

```java
static void main(String[] args) {
  double avg = average(72, 95, 88);
  System.out.printf("%.1f%n", avg);
}

static double average(int a, int b, int c) {
  return (a + b + c) / 3.0;
}
```

<p class="caption">Console</p>

```text
85.0
```

The divisor lives in one place now: [Two Averages](#3) cannot happen again.

---

## Using the Value

A call to a value-returning method is an expression, so it goes anywhere a value of that type can.

```java
static void main(String[] args) {
  System.out.println(square(4));
  int total = square(3) + square(4);
  System.out.println(total);
  System.out.println(square(square(2)));
}

static int square(int n) {
  return n * n;
}
```

<p class="caption">Console</p>

```text
16
25
16
```

---

## Predict: The Lost Answer

```java
static void main(String[] args) {
  int n = 4;
  square(n);
  System.out.println(n);
}

static int square(int n) {
  return n * n;
}
```

<div class="choices">

**A.** 16

**B.** 4

**C.** A compile error

</div>

---

## Answer: The Lost Answer

<p class="caption">Console</p>

```text
4
```

**B.** `square(n)` returns 16, but nothing stores or prints it, so the value is thrown away. Write `n = square(n);` to keep it.

---

## Returning a `boolean`

A method that answers a yes-or-no question returns a `boolean`, and its name reads like the question.

```java
static void main(String[] args) {
  int score = 104;
  if (isValidScore(score)) {
    System.out.println("Saved");
  } else {
    System.out.println("Scores go from 0 to 100");
  }
}

static boolean isValidScore(int score) {
  return score >= 0 && score <= 100;
}
```

<p class="caption">Console</p>

```text
Scores go from 0 to 100
```

---

## `return` Ends the Method

A method can `return` early. A [guard](01-algorithms-and-patterns.html#37) at the top rejects bad input before the real work.

```java
static void main(String[] args) {
  System.out.println(average(270, 3));
  System.out.println(average(0, 0));
}

static double average(int total, int count) {
  if (count == 0) {
    return 0;
  }
  return (double) total / count;
}
```

<p class="caption">Console</p>

```text
90.0
0.0
```

---

## Problem: Retail Price

A store marks up each item by a percent of what it paid. Write `retailPrice`.

```java
static void main(String[] args) {
  System.out.printf("$%.2f%n", retailPrice(5.00, 100));
  System.out.printf("$%.2f%n", retailPrice(12.50, 40));
}

// fill in here: retailPrice(cost, markupPercent)
```

<p class="caption">Console</p>

```text
$10.00
$17.50
```

---

## Solution: Retail Price

```java
static void main(String[] args) {
  System.out.printf("$%.2f%n", retailPrice(5.00, 100));
  System.out.printf("$%.2f%n", retailPrice(12.50, 40));
}

static double retailPrice(double cost, double markupPercent) {
  return cost + cost * markupPercent / 100;
}
```

<p class="caption">Console</p>

```text
$10.00
$17.50
```

The method returns the number; `main` decides how to print it.

---

## Problem: Leap Year Method

Turn [the leap year check](04-decision-structures.html#49) into a method, then count the leap years from 1900 to 2000.

```java
static void main(String[] args) {
  // fill in here: count the leap years from 1900 to 2000
}

// fill in here: isLeapYear(year)
```

<p class="caption">Console</p>

```text
Leap years from 1900 to 2000: 25
```

---

## Solution: Leap Year Method

```java
static void main(String[] args) {
  int count = 0;
  for (int year = 1900; year <= 2000; year++) {
    if (isLeapYear(year)) {
      count++;
    }
  }
  System.out.println("Leap years from 1900 to 2000: " + count);
}

static boolean isLeapYear(int year) {
  return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
}
```

<p class="caption">Console</p>

```text
Leap years from 1900 to 2000: 25
```

1900 is not one; 2000 is. The loop reads like the sentence now.

---

# What Can a Method Change?

---

## Local Variables

A variable declared inside a method is **local**: other methods cannot see it. Parameters are local too. It is [scope](03-java-fundamentals.html#12) again, one method at a time.

```java
static void main(String[] args) {
  int total = 5;
  addTen();
  System.out.println(total);
}

static void addTen() {
  total += 10;
}
```

<p class="caption">Console</p>

```text
Main.java:9: error: cannot find symbol
  total += 10;
  ^
  symbol:   variable total
  location: class Main
1 error
error: compilation failed
```

---

## Predict: Change the Copy

```java
static void main(String[] args) {
  int x = 1;
  int y = 2;
  changeUs(x, y);
  System.out.println(x + " " + y);
}

static void changeUs(int x, int y) {
  x = 10;
  y = 20;
}
```

<div class="choices">

**A.** 1 2

**B.** 10 20

**C.** A compile error

</div>

---

## Answer: Change the Copy

<p class="caption">Console</p>

```text
1 2
```

**A.** Java passes **by value**: the parameter gets a copy of the argument. `changeUs` has its own `x` and `y`, and changing them leaves `main`'s alone. To change `x`, return the new value: `x = change(x);`.

---

## Predict: Change a `String`

```java
static void main(String[] args) {
  String name = "Shakespeare";
  rename(name);
  System.out.println(name);
}

static void rename(String name) {
  name = "Dickens";
  System.out.println(name);
}
```

<div class="choices">

**A.** Dickens, then Dickens

**B.** Dickens, then Shakespeare

**C.** Shakespeare, then Shakespeare

</div>

---

## Answer: Change a `String`

<p class="caption">Console</p>

```text
Dickens
Shakespeare
```

**B.** `rename` points its own `name` at a new `String`. `main`'s `name` still points at "Shakespeare", and a `String` cannot be changed in place.

---

## 1999: Don't Repeat Yourself

Andy Hunt and Dave Thomas wrote the **DRY** principle in _The Pragmatic Programmer_ [[4]](#38):

> Every piece of knowledge must have a single, unambiguous, authoritative representation within a system.

The divisor in [Two Averages](#3) is a piece of knowledge written twice. Put it in one method, and a fix happens once.

---

## A Pattern per Method

Each pattern from the first class fits in a method with a name that says what it finds.

```java
static void main(String[] args) {
  System.out.println(countChar("banana", 'a'));
  System.out.println(hasDigit("pass1word"));
}

static int countChar(String text, char target) {
  int count = 0;
  for (int i = 0; i < text.length(); i++) {
    if (text.charAt(i) == target) {
      count++;
    }
  }
  return count;
}

static boolean hasDigit(String text) {
  for (int i = 0; i < text.length(); i++) {
    if (Character.isDigit(text.charAt(i))) {
      return true;
    }
  }
  return false;
}
```

<p class="caption">Console</p>

```text
3
true
```

---

## Found It, Returned Early

`hasDigit` is [found it](01-algorithms-and-patterns.html#33) without the flag: `return true` stops at the first match. `return false` runs only when the loop checked every character.

`countChar` is a [counter](01-algorithms-and-patterns.html#29) that starts at 0 and returns when the loop ends. Inside a method, the pattern's starting value and its final answer sit a few lines apart.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
static void main(String[] args) {
  System.out.println(longestWord("the cat sat on the windowsill"));
}

static String longestWord(String sentence) {
  String longest = "";
  String word = "";
  for (int i = 0; i < sentence.length(); i++) {
    char c = sentence.charAt(i);
    if (c == ' ') {
      if (word.length() > longest.length()) {
        longest = word;
      }
      word = "";
    } else {
      word += c;
    }
  }
  if (word.length() > longest.length()) {
    longest = word;
  }
  return longest;
}
```

</div>

Name the role of `i`, `c`, `word`, and `longest`. Why does the check appear twice?

---

## Solution: Name the Patterns

<div class="small-table">
<center>

| Variable  | Pattern                                         |
| --------- | ----------------------------------------------- |
| `i`       | stepper                                         |
| `c`       | most-recent holder                              |
| `word`    | gatherer: it builds up one word at a time       |
| `longest` | best so far (most-wanted holder), then returned |

</center>
</div>

<p class="caption">Console</p>

```text
windowsill
```

The last word has no space after it, so the check after the loop catches it. Copying the check is the DRY problem again: a method `keepLonger(longest, word)` would hold it once.

---

## Next Up: Wrapper Classes and More String Methods

[Wrapper Classes and More String Methods](07-wrapper-classes-and-strings.html)

---

## References

<div class="references">

[1] "EDSAC," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/EDSAC](https://en.wikipedia.org/wiki/EDSAC) (accessed Dec. 23, 2026).

[2] "Function (computer programming)," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Function\_(computer_programming)](<https://en.wikipedia.org/wiki/Function_(computer_programming)>) (accessed Dec. 23, 2026).

[3] "David Wheeler (computer scientist)," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/David_Wheeler\_(computer_scientist)](<https://en.wikipedia.org/wiki/David_Wheeler_(computer_scientist)>) (accessed Dec. 23, 2026).

[4] "Don't repeat yourself," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Don%27t_repeat_yourself](https://en.wikipedia.org/wiki/Don%27t_repeat_yourself) (accessed Dec. 23, 2026).

</div>
