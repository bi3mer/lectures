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

# Loops and Files

Colan Biemer

---

# Why Not Just Copy the Line?

---

## Doing It Five Times

```java
System.out.println("Lap 1");
System.out.println("Lap 2");
System.out.println("Lap 3");
System.out.println("Lap 4");
System.out.println("Lap 5");
```

<p class="caption">Console</p>

```text
Lap 1
Lap 2
Lap 3
Lap 4
Lap 5
```

Now do it 500 times, or as many times as the user asks.

---

## 1966: Three Structures

In 1966, Corrado Böhm and Giuseppe Jacopini showed that a program can compute anything computable with three structures [[1]](#92):

- **Sequence:** one step after another.
- **Selection:** choose a step, as with [`if`](04-decision-structures.html#7).
- **Iteration:** repeat steps, which is a **loop**.

---

## 1968: Go To Considered Harmful

![bg right:35%](../images/edsger-dijkstra.jpg)

Programs then repeated work by jumping back with `goto`. In March 1968, Edsger Dijkstra wrote to _Communications of the ACM_: "The go to statement as it stands is just too primitive, it is too much an invitation to make a mess of one's program" [[2]](#92).

He titled it "A Case Against the Goto Statement." Editor Niklaus Wirth changed it to "Goto Statement Considered Harmful" [[2]](#92). Java has no `goto`; it has loops.

<span class="credit">Photo: Edsger Dijkstra in 2002, by [Hamilton Richards](https://commons.wikimedia.org/wiki/File:Edsger_Wybe_Dijkstra.jpg), CC BY-SA 3.0</span>

---

# How Does a Loop Repeat?

---

## `while`

A **`while` loop** runs its block again and again, as long as its condition is `true`. Each run is one **iteration**.

```java
int lap = 1;
while (lap <= 5) {
  System.out.println("Lap " + lap);
  lap = lap + 1;
}
System.out.println("Done");
```

<p class="caption">Console</p>

```text
Lap 1
Lap 2
Lap 3
Lap 4
Lap 5
Done
```

---

## Three Parts of a Loop

```java
int lap = 1; // 1. start
while (lap <= 5) { // 2. condition, checked before each iteration
  System.out.println("Lap " + lap);
  lap = lap + 1; // 3. change, toward making the condition false
}
```

Leave out the change, and the condition never becomes `false`.

---

## Predict: `while`

```java
int n = 10;
while (n > 0) {
  System.out.print(n + " ");
  n = n - 3;
}
System.out.println();
System.out.println(n);
```

What does it print?

<div class="choices">

**A.** `10 7 4 1` then `-2`

**B.** `10 7 4 1` then `1`

**C.** `10 7 4` then `1`

**D.** `7 4 1` then `-2`

</div>

---

## Answer: `while`

<p class="caption">Console</p>

```text
10 7 4 1
-2
```

**A.** After printing 1, `n` becomes -2, and `-2 > 0` is `false`. The loop ends with `n` past its last printed value.

---

## Infinite Loops

An **infinite loop** never ends, because its condition never becomes `false`.

<!-- no-run -->

```java
int lap = 1;
while (lap <= 5) {
  System.out.println("Lap " + lap);
}
```

<p class="caption">Console</p>

```text
Lap 1
Lap 1
Lap 1
...
```

`lap` never changes. In IntelliJ, click the red square to stop it.

---

## 2008: The Zune Freeze

At about midnight Pacific time on December 31, 2008, Microsoft's Zune 30 music players froze [[3]](#92).

The clock code, a driver written by Freescale, had "an if statement inside a while loop." 2008 was a leap year, so the day count reached 366, and the loop ran until the day was over [[3]](#92).

The official fix: let the battery run down, then recharge after midday GMT on January 1, 2009 [[3]](#92).

---

## `++` and `--`

`count++` adds 1 to `count`, and `count--` subtracts 1.

```java
int x = 5;
x++;
System.out.println(x);
x--;
x--;
System.out.println(x);
```

<p class="caption">Console</p>

```text
6
4
```

Used as its own statement, `x++` is the same as `x = x + 1` and `x += 1`.

---

## Predict: `++` in an Expression

```java
int x = 5;
int y = x++;
int z = ++x;
System.out.println(x + " " + y + " " + z);
```

What does it print?

<div class="choices">

**A.** `7 5 7`

**B.** `7 6 7`

**C.** `6 5 6`

**D.** `7 5 6`

</div>

---

## Answer: `++` in an Expression

<p class="caption">Console</p>

```text
7 5 7
```

**A.** `x++` gives the old value (5), then adds 1. `++x` adds 1 first, then gives the new value (7). Keep `++` on its own line, and the difference never matters.

---

## Counter and Running Total

```java
int total = 0;
int count = 0;
int n = 1;
while (n <= 100) {
  total += n;
  count++;
  n++;
}
System.out.println(count + " numbers add up to " + total);
```

<p class="caption">Console</p>

```text
100 numbers add up to 5050
```

A [counter](01-algorithms-and-patterns.html#29) and a [running total](01-algorithms-and-patterns.html#30), now in a loop.

---

## Input Validation

A loop can ask again until the input makes sense.

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("Age: ");
int age = keyboard.nextInt();
while (age < 0 || age > 120) {
  System.out.print("Please enter 0 to 120: ");
  age = keyboard.nextInt();
}
System.out.println("Age " + age + " saved");
```

<p class="caption">Console, typing -4, 300, and 19</p>

```text
Age: -4
Please enter 0 to 120: 300
Please enter 0 to 120: 19
Age 19 saved
```

---

## The Sentinel Loop

A [sentinel](01-algorithms-and-patterns.html#36) loop reads once before the loop, and again at the end of each iteration.

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("Score (-1 to stop): ");
int score = keyboard.nextInt();
while (score != -1) {
  System.out.println("Got " + score);
  System.out.print("Score (-1 to stop): ");
  score = keyboard.nextInt();
}
```

<p class="caption">Console, typing 90, 85, and -1</p>

```text
Score (-1 to stop): 90
Got 90
Score (-1 to stop): 85
Got 85
Score (-1 to stop): -1
```

---

## Problem: Countdown

Count down from 10 to 1 with a `while` loop, then print `Liftoff`.

<p class="caption">Console</p>

```text
10 9 8 7 6 5 4 3 2 1
Liftoff
```

---

## Solution: Countdown

```java
int n = 10;
while (n >= 1) {
  System.out.print(n + " ");
  n--;
}
System.out.println();
System.out.println("Liftoff");
```

<p class="caption">Console</p>

```text
10 9 8 7 6 5 4 3 2 1
Liftoff
```

---

## Problem: Rainfall in Java

Write [Rainfall](01-algorithms-and-patterns.html#40) in Java: read amounts until 99999, then print their average, or `No data`.

<p class="caption">Console, typing 4, 2, 6, and 99999</p>

```text
Amount: 4
Amount: 2
Amount: 6
Amount: 99999
Average: 4.0
```

<p class="caption">Console, typing 99999</p>

```text
Amount: 99999
No data
```

---

## Solution: Rainfall in Java

<div class="small-code">

```java
Scanner keyboard = new Scanner(System.in);
int total = 0;
int count = 0;
System.out.print("Amount: ");
int amount = keyboard.nextInt();
while (amount != 99999) {
  total += amount;
  count++;
  System.out.print("Amount: ");
  amount = keyboard.nextInt();
}
if (count > 0) {
  System.out.println("Average: " + (double) total / count);
} else {
  System.out.println("No data");
}
```

</div>

The [same four patterns](01-algorithms-and-patterns.html#41) as the pseudocode, one line each.

---

## `do`-`while`

A **`do`-`while` loop** checks its condition after each iteration, so the block always runs at least once.

```java
Scanner keyboard = new Scanner(System.in);
String again;
do {
  System.out.println("Playing a round...");
  System.out.print("Again? ");
  again = keyboard.next();
} while (again.equalsIgnoreCase("y"));
```

<p class="caption">Console, typing y and n</p>

```text
Playing a round...
Again? y
Playing a round...
Again? n
```

---

## Predict: `do`-`while`

```java
int n = 10;
do {
  System.out.println(n);
  n++;
} while (n < 5);
```

What does it print?

<div class="choices">

**A.** Nothing

**B.** `10`

**C.** `10` to `14`

**D.** It never stops

</div>

---

## Answer: `do`-`while`

<p class="caption">Console</p>

```text
10
```

**B.** The block runs once before `n < 5` is checked. A `while` loop with the same condition would print nothing.

---

# How Do You Repeat a Set Number of Times?

---

## `for`

A **`for` loop** puts the start, condition, and change on one line.

```java
for (int lap = 1; lap <= 5; lap++) {
  System.out.println("Lap " + lap);
}
```

<p class="caption">Console</p>

```text
Lap 1
Lap 2
Lap 3
Lap 4
Lap 5
```

It does the same as the [`while` loop](#7), in three lines instead of five.

---

## The Three Parts

```java
for (int i = 0; i < 3; i++) {
  System.out.println("i is " + i);
}
```

<p class="caption">Console</p>

```text
i is 0
i is 1
i is 2
```

`int i = 0` runs once. `i < 3` is checked before each iteration. `i++` runs after each one. `i` exists only inside the loop.

Use `for` when you know how many times to repeat, and `while` when you repeat until something happens.

---

## Stepper and Most-Recent Holder

Two of Sajaniemi's roles show up in almost every loop [[4]](#92):

- A **stepper** steps "through a succession of values that can be predicted as soon as the succession starts": `i` in `for (int i = 0; i < 3; i++)` goes 0, 1, 2.
- A **most-recent holder** holds "the latest value encountered": `score` in [the sentinel loop](#18) holds the last number typed.

A stepper's next value is known ahead of time. A most-recent holder's is not.

---

## Predict: `for`

```java
for (int i = 0; i < 10; i += 3) {
  System.out.print(i + " ");
}
```

What does it print?

<div class="choices">

**A.** `0 3 6 9 `

**B.** `0 3 6 `

**C.** `3 6 9 `

**D.** `0 3 6 9 12 `

</div>

---

## Answer: `for`

<p class="caption">Console</p>

```text
0 3 6 9
```

**A.** After 9, `i` becomes 12, and `12 < 10` is `false`.

---

## Off by One

An **off-by-one error** is "a logic error that involves a number that differs from its intended value by 1" [[5]](#92).

> "If you build a straight fence 30 feet long with posts spaced 3 feet apart, how many posts do you need?" [[5]](#92)

The answer is 11, not 10: 10 gaps need 11 posts. This kind of mistake is called a **fencepost error**.

---

## Predict: Off by One

```java
int count = 0;
for (int i = 1; i < 5; i++) {
  count++;
}
System.out.println(count);
```

What does it print?

<div class="choices">

**A.** `4`

**B.** `5`

**C.** `6`

**D.** `1`

</div>

---

## Answer: Off by One

<p class="caption">Console</p>

```text
4
```

**A.** `i` takes 1, 2, 3, and 4. Starting at 1 and stopping before 5 gives 4 iterations. `i <= 5` would give 5.

---

## Looping over a String

Positions run from 0 to `length() - 1`, so the loop uses `<`.

```java
String word = "Ada";
for (int i = 0; i < word.length(); i++) {
  System.out.println(i + ": " + word.charAt(i));
}
```

<p class="caption">Console</p>

```text
0: A
1: d
2: a
```

`i <= word.length()` would run once too many, and `charAt(3)` stops the program.

---

## Counting Characters

```java
String word = "banana";
int count = 0;
for (int i = 0; i < word.length(); i++) {
  if (word.charAt(i) == 'a') {
    count++;
  }
}
System.out.println(count);
```

<p class="caption">Console</p>

```text
3
```

A counter inside a loop, with an `if` deciding when to count.

---

## Found It in a Loop

```java
String name = "Grace Hopper";
boolean found = false;
for (int i = 0; i < name.length(); i++) {
  if (name.charAt(i) == ' ') {
    found = true;
  }
}
System.out.println("Has a space: " + found);
```

<p class="caption">Console</p>

```text
Has a space: true
```

A [found it](01-algorithms-and-patterns.html#33) flag starts `false` and only ever turns `true`, so no `else`.

---

## Best So Far in a Loop

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("Score: ");
int best = keyboard.nextInt();
for (int i = 2; i <= 4; i++) {
  System.out.print("Score: ");
  int score = keyboard.nextInt();
  if (score > best) {
    best = score;
  }
}
System.out.println("Best: " + best);
```

<p class="caption">Console, typing 72, 95, 88, and 91</p>

```text
Score: 72
Score: 95
Score: 88
Score: 91
Best: 95
```

---

## Follower

A **follower** "gets its values by following another data entity" [[4]](#92): it keeps the value from the iteration before.

```java
Scanner keyboard = new Scanner(System.in);
System.out.print("Day 1: ");
int previous = keyboard.nextInt();
int rises = 0;
for (int day = 2; day <= 4; day++) {
  System.out.print("Day " + day + ": ");
  int today = keyboard.nextInt();
  if (today > previous) {
    rises++;
  }
  previous = today;
}
System.out.println("Warmer days: " + rises);
```

<p class="caption">Console, typing 50, 55, 53, and 60</p>

```text
Day 1: 50
Day 2: 55
Day 3: 53
Day 4: 60
Warmer days: 2
```

`day` is a stepper, `today` a most-recent holder, `previous` a follower, and `rises` a counter.

---

## Problem: Sum of Squares

Print the sum of the squares from 1 to 10: 1 + 4 + 9 + ... + 100.

<p class="caption">Console</p>

```text
385
```

---

## Solution: Sum of Squares

```java
int total = 0;
for (int i = 1; i <= 10; i++) {
  total += i * i;
}
System.out.println(total);
```

<p class="caption">Console</p>

```text
385
```

---

## Problem: Times Table

Print the 7 times table, from 1 to 10.

<p class="caption">Console</p>

```text
7 x 1 = 7
7 x 2 = 14
...
7 x 10 = 70
```

---

## Solution: Times Table

```java
int n = 7;
for (int i = 1; i <= 10; i++) {
  System.out.println(n + " x " + i + " = " + n * i);
}
```

`n * i` happens before the `+` joins it, because `*` comes first.

---

## Problem: Reverse

Print `word` backward.

```java
String word = "Grace";
// fill in here
```

<p class="caption">Console</p>

```text
ecarG
```

---

## Solution: Reverse

```java
String word = "Grace";
String reversed = "";
for (int i = word.length() - 1; i >= 0; i--) {
  reversed += word.charAt(i);
}
System.out.println(reversed);
```

<p class="caption">Console</p>

```text
ecarG
```

A loop can count down. `reversed` starts empty and grows, like a running total of text.

---

## Problem: Series

Print the sum 1/30 + 2/29 + 3/28 + ... + 30/1 to three decimal places.

<p class="caption">Console</p>

```text
93.845
```

---

## Solution: Series

```java
double total = 0;
for (int i = 1; i <= 30; i++) {
  total += (double) i / (31 - i);
}
System.out.printf("%.3f%n", total);
```

<p class="caption">Console</p>

```text
93.845
```

Without the cast, `i / (31 - i)` is [integer division](03-java-fundamentals.html#22), and most terms are 0.

---

# What If a Loop Is Inside a Loop?

---

## Nested Loops

A loop inside a loop runs all of its iterations for each iteration of the outer loop.

```java
for (int row = 1; row <= 3; row++) {
  for (int col = 1; col <= 4; col++) {
    System.out.print("*");
  }
  System.out.println();
}
```

<p class="caption">Console</p>

```text
****
****
****
```

---

## A Clock

```java
for (int hour = 0; hour < 2; hour++) {
  for (int minute = 0; minute < 60; minute += 20) {
    System.out.printf("%d:%02d%n", hour, minute);
  }
}
```

<p class="caption">Console</p>

```text
0:00
0:20
0:40
1:00
1:20
1:40
```

The inner loop finishes all its minutes before the hour changes. `%02d` pads with zeros to 2 digits.

---

## Predict: Nested

```java
int count = 0;
for (int i = 0; i < 3; i++) {
  for (int j = 0; j < 4; j++) {
    count++;
  }
}
System.out.println(count);
```

What does it print?

<div class="choices">

**A.** `7`

**B.** `12`

**C.** `4`

**D.** `16`

</div>

---

## Answer: Nested

<p class="caption">Console</p>

```text
12
```

**B.** 4 inner iterations for each of 3 outer ones.

---

## A Triangle

The inner loop's end can depend on the outer loop's variable.

```java
for (int row = 1; row <= 4; row++) {
  for (int col = 1; col <= row; col++) {
    System.out.print("*");
  }
  System.out.println();
}
```

<p class="caption">Console</p>

```text
*
**
***
****
```

---

## `break` and `continue`

`break` ends the loop now. `continue` skips the rest of this iteration.

```java
for (int i = 1; i <= 10; i++) {
  if (i % 2 == 0) {
    continue;
  }
  if (i > 7) {
    break;
  }
  System.out.print(i + " ");
}
```

<p class="caption">Console</p>

```text
1 3 5 7
```

Most loops read more clearly with a condition that says when to stop. Reach for `break` only when it is the simplest way.

---

## Problem: Number Triangle

<p class="caption">Console</p>

```text
1
1 2
1 2 3
1 2 3 4
```

---

## Solution: Number Triangle

```java
for (int row = 1; row <= 4; row++) {
  for (int col = 1; col <= row; col++) {
    System.out.print(col + " ");
  }
  System.out.println();
}
```

Each row ends with a space before the new line. On screen it looks the same.

---

## Problem: Multiplication Grid

<p class="caption">Console</p>

```text
   1   2   3   4
   2   4   6   8
   3   6   9  12
   4   8  12  16
```

---

## Solution: Multiplication Grid

```java
for (int row = 1; row <= 4; row++) {
  for (int col = 1; col <= 4; col++) {
    System.out.printf("%4d", row * col);
  }
  System.out.println();
}
```

<p class="caption">Console</p>

```text
   1   2   3   4
   2   4   6   8
   3   6   9  12
   4   8  12  16
```

---

# Where Do Random Numbers Come From?

---

## 1949: The Middle-Square Method

In 1949, John von Neumann described a way to make numbers that look random: square a number, and keep its middle digits as the next number [[6]](#92).

```java
int n = 1234;
for (int i = 0; i < 6; i++) {
  n = n * n / 100 % 10000;
  System.out.print(n + " ");
}
```

<p class="caption">Console</p>

```text
5227 3215 3362 3030 1809 2724
```

The catch: "its period is usually very short" [[6]](#92). Start at 2500, and 2500 squared is 6,250,000, so the next number is 2500 again, forever.

---

## 1955: A Million Random Digits

In 1955, the RAND Corporation published _A Million Random Digits with 100,000 Normal Deviates_ [[7]](#93).

The digits came from a vacuum tube machine RAND called an "electronic roulette wheel," fed by pulses "averaging 100,000 pulses per second" [[7]](#93).

Scientists who needed random numbers looked them up in a book.

---

## `Random`

Java's [`Random`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/Random.html) makes **pseudo-random** numbers: computed by a formula, like middle-square, but with a very long period.

<!-- no-run -->

```java
import java.util.Random;

public class Main {
  static void main(String[] args) {
    Random rand = new Random();
    int die = rand.nextInt(6) + 1; // 1 to 6
    double chance = rand.nextDouble(); // 0.0 up to, not including, 1.0
    System.out.println(die + " " + chance);
  }
}
```

`nextInt(6)` gives 0 to 5, so `+ 1` makes it 1 to 6. Each run prints something different.

---

## Seeds

A **seed** is the starting number for the formula. The same seed gives the same numbers, every run.

```java
Random rand = new Random(42);
for (int i = 0; i < 5; i++) {
  System.out.print(rand.nextInt(6) + 1 + " ");
}
```

<p class="caption">Console</p>

```text
3 4 1 3 1
```

A seed makes a random program testable. Without one, Java picks a different seed each run.

---

## Predict: `nextInt`

```java
Random rand = new Random();
int n = rand.nextInt(10);
```

Which values can `n` hold?

<div class="choices">

**A.** 0 to 10

**B.** 1 to 10

**C.** 0 to 9

**D.** 1 to 9

</div>

---

## Answer: `nextInt`

**C.** `nextInt(10)` gives 10 possible values, starting at 0. For 1 to 10, write `rand.nextInt(10) + 1`.

---

## Counting Sixes

```java
Random rand = new Random(7);
int sixes = 0;
for (int roll = 1; roll <= 600; roll++) {
  if (rand.nextInt(6) + 1 == 6) {
    sixes++;
  }
}
System.out.println(sixes + " sixes in 600 rolls");
```

<p class="caption">Console</p>

```text
90 sixes in 600 rolls
```

A fair die lands on 6 about 100 times in 600. Random means close to that, not exactly that.

---

## Problem: Roll Until Doubles

Roll two dice until they match. Print each roll, then how many rolls it took.

```java
Random rand = new Random(1);
// fill in here
```

<p class="caption">Console</p>

```text
4 and 5
2 and 4
3 and 5
3 and 5
5 and 5
Doubles after 5 rolls
```

---

## Solution: Roll Until Doubles

```java
Random rand = new Random(1);
int rolls = 0;
int first;
int second;
do {
  first = rand.nextInt(6) + 1;
  second = rand.nextInt(6) + 1;
  rolls++;
  System.out.println(first + " and " + second);
} while (first != second);
System.out.println("Doubles after " + rolls + " rolls");
```

<p class="caption">Console</p>

```text
4 and 5
2 and 4
3 and 5
3 and 5
5 and 5
Doubles after 5 rolls
```

`do`-`while` fits: you must roll at least once before you can check.

---

## Problem: Guess the Number

Pick a secret number from 1 to 100. Read guesses, and print `Too high` or `Too low` until the guess is right.

<p class="caption">Console, typing 50, 25, 37, and 31 when the secret is 31</p>

```text
Guess: 50
Too high
Guess: 25
Too low
Guess: 37
Too high
Guess: 31
Got it in 4 guesses
```

---

## Solution: Guess the Number

<div class="small-code">

```java
Scanner keyboard = new Scanner(System.in);
Random rand = new Random();
int secret = rand.nextInt(100) + 1;
int guesses = 0;
int guess;
do {
  System.out.print("Guess: ");
  guess = keyboard.nextInt();
  guesses++;
  if (guess > secret) {
    System.out.println("Too high");
  } else if (guess < secret) {
    System.out.println("Too low");
  }
} while (guess != secret);
System.out.println("Got it in " + guesses + " guesses");
```

</div>

---

# How Does Data Outlive the Program?

---

## 1956: The First Hard Disk

On September 13, 1956, IBM shipped the first hard disk unit, the IBM 350, part of the 305 RAMAC computer [[8]](#93).

It stored 5 million characters on fifty 24-inch disks, and took up about 16 square feet [[8]](#93).

It was [storage](02-computers-and-java.html#3): data that stays after the power goes off. A **file** is a named piece of storage.

---

## Text Files

A **text file** holds characters in lines, like `Main.java`. A program can write one, and a later run, or another program, can read it.

<p class="caption">Editor, scores.txt</p>

```text
Ada 95
Grace 88
Alan 91
```

IntelliJ runs your program from the project folder, so a file name like `scores.txt` means a file in that folder, next to `src`.

---

## Writing a File

[`PrintWriter`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/io/PrintWriter.html) writes to a file with the same `print`, `println`, and `printf` as `System.out`.

<!-- no-run -->

```java
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
  static void main(String[] args) throws IOException {
    PrintWriter out = new PrintWriter("scores.txt");
    out.println("Ada 95");
    out.println("Grace 88");
    out.println("Alan 91");
    out.close();
  }
}
```

`new PrintWriter("scores.txt")` makes the file, or empties it if it exists. `close()` finishes writing it.

---

## `throws IOException`

Opening a file can fail: the disk is full, or the folder does not exist. Java makes you say so.

<p class="caption">Console, compiling without <code>throws IOException</code></p>

```text
Main.java:6: error: unreported exception FileNotFoundException; must be caught or declared to be thrown
```

`throws IOException` on `main` says "this method may stop with a file error." Catching the error instead comes later.

---

## Predict: Forgot `close`

<!-- no-run -->

```java
PrintWriter out = new PrintWriter("note.txt");
out.println("Remember the milk");
```

The program ends here. What is in `note.txt`?

<div class="choices">

**A.** `Remember the milk`

**B.** Nothing

**C.** The file does not exist

**D.** An error message

</div>

---

## Answer: Forgot `close`

<p class="caption">Editor, note.txt</p>

```text

```

**B.** The file was made, but empty. `PrintWriter` collects text in memory and writes it out in batches. `close()` writes the last batch, so always close.

---

## Appending

To add to the end of a file instead of emptying it, wrap a [`FileWriter`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/io/FileWriter.html) made with `true`:

<!-- no-run -->

```java
PrintWriter out = new PrintWriter(new FileWriter("log.txt", true));
out.println("Opened the app");
out.close();
```

<p class="caption">Editor, log.txt, after three runs</p>

```text
Opened the app
Opened the app
Opened the app
```

---

## Reading a File

A [`Scanner`](03-java-fundamentals.html#69) can read a [`File`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/io/File.html) instead of the keyboard, with the same methods.

<!-- no-run -->

```java
Scanner in = new Scanner(new File("scores.txt"));
while (in.hasNext()) {
  String name = in.next();
  int score = in.nextInt();
  System.out.println(name + " scored " + score);
}
in.close();
```

<p class="caption">Console, with the scores.txt above</p>

```text
Ada scored 95
Grace scored 88
Alan scored 91
```

`hasNext()` is `true` while the file has more to read, so the loop stops at the end.

---

## Reading Lines

`hasNextLine()` and `nextLine()` read whole lines, spaces and all.

<!-- no-run -->

```java
Scanner in = new Scanner(new File("scores.txt"));
int lines = 0;
while (in.hasNextLine()) {
  String line = in.nextLine();
  lines++;
  System.out.println(lines + ": " + line);
}
in.close();
```

<p class="caption">Console</p>

```text
1: Ada 95
2: Grace 88
3: Alan 91
```

---

## A Missing File

<p class="caption">Console, reading a file that does not exist</p>

```text
Exception in thread "main" java.io.FileNotFoundException: score.txt (No such file or directory)
```

Check the spelling, and check that the file is in the project folder, not inside `src`. On Windows the message ends with "(The system cannot find the file specified)."

---

## Problem: Write a Table

Write the 7 times table to `table.txt`, one line per row.

<p class="caption">Editor, table.txt</p>

```text
7 x 1 = 7
7 x 2 = 14
...
7 x 10 = 70
```

---

## Solution: Write a Table

<!-- no-run -->

```java
PrintWriter out = new PrintWriter("table.txt");
for (int i = 1; i <= 10; i++) {
  out.println("7 x " + i + " = " + 7 * i);
}
out.close();
```

The same loop as the [times table](#43), with `out` in place of `System.out`.

---

## Problem: Average from a File

`scores.txt` holds one whole number per line. Print how many there are and their average, or `No scores` if the file is empty.

<p class="caption">Console, with 95, 88, and 91 in the file</p>

```text
3 scores, average 91.33
```

---

## Solution: Average from a File

<!-- no-run -->

```java
Scanner in = new Scanner(new File("scores.txt"));
int total = 0;
int count = 0;
while (in.hasNextInt()) {
  total += in.nextInt();
  count++;
}
in.close();
if (count > 0) {
  System.out.printf("%d scores, average %.2f%n", count, (double) total / count);
} else {
  System.out.println("No scores");
}
```

Running total, counter, and guard, reading from a file instead of the keyboard.

---

## Problem: Longest Name

`names.txt` holds one name per line. Print the longest one.

<p class="caption">Console, with Ada, Grace, and Linus in the file</p>

```text
Longest: Grace
```

---

## Solution: Longest Name

<!-- no-run -->

```java
Scanner in = new Scanner(new File("names.txt"));
String longest = "";
while (in.hasNextLine()) {
  String name = in.nextLine();
  if (name.length() > longest.length()) {
    longest = name;
  }
}
in.close();
System.out.println("Longest: " + longest);
```

Best so far, starting from the empty string. Grace and Linus both have 5 letters, and `>` keeps the first.

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
Scanner keyboard = new Scanner(System.in);
int passing = 0;
int best = -1;
int total = 0;
int count = 0;
System.out.print("Score (-1 to stop): ");
int score = keyboard.nextInt();
while (score != -1) {
  total += score;
  count++;
  if (score >= 60) {
    passing++;
  }
  if (score > best) {
    best = score;
  }
  System.out.print("Score (-1 to stop): ");
  score = keyboard.nextInt();
}
System.out.println(passing + " passed, best " + best + ", average " + total / count);
```

</div>

Name the role of each variable. Which pattern is missing?

---

## Solution: Name the Patterns

<div class="small-table">
<center>

| Variable  | Pattern                                      |
| --------- | -------------------------------------------- |
| `-1`      | sentinel                                     |
| `score`   | most-recent holder                           |
| `total`   | running total (gatherer)                     |
| `count`   | counter                                      |
| `passing` | counter, with an `if` deciding when to count |
| `best`    | best so far (most-wanted holder)             |

</center>
</div>

**Missing, a guard:** type -1 first, and `total / count` divides by 0. Wrap the last line in `if (count > 0)`.

---

## Next Up: Methods

[Methods](06-methods.html)

---

## References

<div class="references">

[1] "Structured program theorem," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Structured_program_theorem](https://en.wikipedia.org/wiki/Structured_program_theorem) (accessed Dec. 23, 2026).

[2] "Considered harmful," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Considered_harmful](https://en.wikipedia.org/wiki/Considered_harmful) (accessed Dec. 23, 2026).

[3] "Zune 30," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Zune_30](https://en.wikipedia.org/wiki/Zune_30) (accessed Dec. 23, 2026).

[4] J. Sajaniemi, "A list of data entity roles (v2)," Roles of Variables Home Page, Feb. 8, 2006. [Online]. Available: [http://saja.kapsi.fi/var_roles/role_list.html](http://saja.kapsi.fi/var_roles/role_list.html) (accessed Dec. 23, 2026).

[5] "Off-by-one error," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Off-by-one_error](https://en.wikipedia.org/wiki/Off-by-one_error) (accessed Dec. 23, 2026).

[6] "Middle-square method," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Middle-square_method](https://en.wikipedia.org/wiki/Middle-square_method) (accessed Dec. 23, 2026).

</div>

---

## References (cont.)

<div class="references">

[7] "A Million Random Digits with 100,000 Normal Deviates," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/A_Million_Random_Digits_with_100,000_Normal_Deviates](https://en.wikipedia.org/wiki/A_Million_Random_Digits_with_100,000_Normal_Deviates) (accessed Dec. 23, 2026).

[8] "IBM 305 RAMAC," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/IBM_305_RAMAC](https://en.wikipedia.org/wiki/IBM_305_RAMAC) (accessed Dec. 23, 2026).

</div>
