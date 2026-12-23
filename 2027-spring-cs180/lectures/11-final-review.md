---
marp: true
theme: lecture
paginate: true
---

<style>
.caption { font-size: 20px; color: var(--secondary); }
.small-table table { font-size: 0.75em; }
/* Answer choices for the Predict slides, all on one line. */
.choices { display: flex; gap: 48px; }
/* Longer code, so it fits on one slide. */
.small-code pre { font-size: 0.75em; }
</style>

# Final Review

Colan Biemer

---

# Which Patterns Did Every Program Use?

---

## The Patterns

<div class="small-table">
<center>

| Pattern       | Job                                              | First seen                                          |
| ------------- | ------------------------------------------------ | --------------------------------------------------- |
| Counter       | Starts at 0 and adds 1 per match                 | [Counter](01-algorithms-and-patterns.html#29)       |
| Running total | Starts at 0 and adds each value                  | [Running Total](01-algorithms-and-patterns.html#30) |
| Best so far   | Keeps the best value seen, starting at the first | [Best So Far](01-algorithms-and-patterns.html#31)   |
| Found it      | A flag that changes once, on the first match     | [Found It](01-algorithms-and-patterns.html#33)      |
| Temporary     | Holds a value for a moment, as in a swap         | [Temporary](01-algorithms-and-patterns.html#35)     |
| Sentinel      | A special value that means "stop"                | [Sentinel](01-algorithms-and-patterns.html#36)      |
| Guard         | Checks before a step that can fail               | [Guard](01-algorithms-and-patterns.html#37)         |

</center>
</div>

Each came back in Java: in a loop, in a method, over an array, and in an object's fields.

---

## The Roles

<div class="small-table">
<center>

| Role               | Job                                   | Seen in                                                   |
| ------------------ | ------------------------------------- | --------------------------------------------------------- |
| Fixed value        | Never changes after it is set         | [`static final`](03-java-fundamentals.html#11)            |
| Stepper            | Steps through values known in advance | [loop counters](05-loops-and-files.html#29)               |
| Most-recent holder | Holds the latest value read           | [the sentinel loop](05-loops-and-files.html#18)           |
| Follower           | Holds the value from one step before  | [warmer days](05-loops-and-files.html#39)                 |
| Gatherer           | Running total, or a `String` built up | [just the digits](07-wrapper-classes-and-strings.html#30) |
| Most-wanted holder | Best so far                           | [largest rug](10-java-objects.html#56)                    |
| Container          | Elements can be added and removed     | [`ArrayList`](09-arraylists.html#32)                      |

</center>
</div>

Jorma Sajaniemi's names for the jobs variables do, from the [first class](01-algorithms-and-patterns.html#26).

---

## Problem: Name the Patterns

<div class="small-code">

```java
int[] readings = {12, 15, 15, 9, 20, -1, 30};
int max = readings[0];
int total = 0;
int count = 0;
int repeats = 0;
boolean sawDrop = false;
int i = 0;
while (readings[i] != -1) {
  total += readings[i];
  count++;
  if (readings[i] > max) {
    max = readings[i];
  }
  if (i > 0 && readings[i] == readings[i - 1]) {
    repeats++;
  }
  if (i > 0 && readings[i] < readings[i - 1]) {
    sawDrop = true;
  }
  i++;
}
if (count > 0) {
  System.out.println(max + " " + total / count + " " + repeats + " " + sawDrop);
}
```

</div>

Name every pattern. Why is the 30 never read?

---

## Solution: Name the Patterns

<p class="caption">Console</p>

```text
20 14 1 true
```

<div class="small-table">

| Variable or value  | Pattern                                       |
| ------------------ | --------------------------------------------- |
| `-1`               | sentinel: the loop stops there, before the 30 |
| `max`              | best so far                                   |
| `total`            | running total                                 |
| `count`, `repeats` | counters                                      |
| `sawDrop`          | found it                                      |
| `i`                | stepper                                       |
| `count > 0`        | guard                                         |

</div>

---

# What Does This Print?

---

## Predict: Mixed Math

```java
System.out.println(9 / 2 + 9 % 2 + 9 / 2.0);
```

<div class="choices">

**A.** 9.0

**B.** 9.5

**C.** 13.5

**D.** 10.0

</div>

---

## Answer: Mixed Math

<p class="caption">Console</p>

```text
9.5
```

**B.** `9 / 2` is 4 and `9 % 2` is 1, both `int`. `9 / 2.0` is 4.5, so the sum becomes a `double`.

---

## Predict: Characters and Text

```java
System.out.println("" + 'A' + 1);
System.out.println('A' + 1 + "");
```

<div class="choices">

**A.** A1, then A1

**B.** A1, then 66

**C.** 66, then 66

</div>

---

## Answer: Characters and Text

<p class="caption">Console</p>

```text
A1
66
```

**B.** `+` runs left to right. Once a `String` is on the left, `+` joins; before that, `'A' + 1` is the number 66.

---

## Predict: Which Side First?

```java
int a = 5;
System.out.println(!(a > 3) || a / 0 > 1);
```

<div class="choices">

**A.** true

**B.** false

**C.** It stops with an error

</div>

---

## Answer: Which Side First?

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

**C.** `!(a > 3)` is `false`, so `||` has to check the right side, and that divides by zero. Short-circuiting skips the right side only when the left side settles the answer.

---

## Predict: Halving

```java
for (int i = 10; i > 0; i /= 2) {
  System.out.print(i + " ");
}
System.out.println();
```

<div class="choices">

**A.** 10 5 2 1

**B.** 10 5 2.5 1.25

**C.** 10 5 2 1 0

**D.** It never stops

</div>

---

## Answer: Halving

<p class="caption">Console</p>

```text
10 5 2 1
```

**A.** Integer division: 5 / 2 is 2, and 1 / 2 is 0, which ends the loop.

---

# What Does a Method Get?

---

## Predict: A Number and an Array

```java
static void main(String[] args) {
  int x = 1;
  int[] arr = {1};
  setNine(x, arr);
  System.out.println(x + " " + arr[0]);
}

static void setNine(int x, int[] arr) {
  x = 9;
  arr[0] = 9;
}
```

<div class="choices">

**A.** 1 1

**B.** 9 9

**C.** 1 9

**D.** 9 1

</div>

---

## Answer: A Number and an Array

<p class="caption">Console</p>

```text
1 9
```

**C.** Both arguments are copied. The `int` copy is a number, so `main`'s `x` stays 1; the array copy is a reference to the same array.

---

## Predict: Which `show`?

```java
static void main(String[] args) {
  show(5);
  show(5.0);
  show('A');
}

static void show(int n) {
  System.out.println("int " + n);
}

static void show(double n) {
  System.out.println("double " + n);
}
```

<div class="choices">

**A.** int 5, double 5.0, int 65

**B.** int 5, double 5.0, a compile error

**C.** int 5, int 5, int 65

</div>

---

## Answer: Which `show`?

<p class="caption">Console</p>

```text
int 5
double 5.0
int 65
```

**A.** Java picks the [overload](10-java-objects.html#27) whose parameters fit best. There is no `show(char)`, and a `char` is a number, so `'A'` goes to `show(int)`.

---

## Problem: Palindrome

A palindrome reads the same backward, ignoring case. Write `isPalindrome`.

```java
static void main(String[] args) {
  System.out.println(isPalindrome("Racecar") + " " + isPalindrome("Java"));
}

// fill in here: isPalindrome(text)
```

<p class="caption">Console</p>

```text
true false
```

---

## Solution: Palindrome

```java
static void main(String[] args) {
  System.out.println(isPalindrome("Racecar") + " " + isPalindrome("Java"));
}

static boolean isPalindrome(String text) {
  String lower = text.toLowerCase();
  for (int i = 0; i < lower.length() / 2; i++) {
    if (lower.charAt(i) != lower.charAt(lower.length() - 1 - i)) {
      return false;
    }
  }
  return true;
}
```

<p class="caption">Console</p>

```text
true false
```

The same index pairs as [reverse in place](08-arrays.html#30), and [found it, returned early](06-methods.html#33) for the first mismatch.

---

# What About Text?

---

## Predict: Cut the Address

```java
String email = "ada.lovelace@school.edu";
String first = email.substring(0, email.indexOf('.'));
String ending = email.substring(email.lastIndexOf('.') + 1);
System.out.println(first + " " + ending);
```

<div class="choices">

**A.** ada edu

**B.** ada. edu

**C.** ada .edu

**D.** ada.lovelace school.edu

</div>

---

## Answer: Cut the Address

<p class="caption">Console</p>

```text
ada edu
```

**A.** `substring`'s end is not included, so the first dot is left out. `+ 1` skips the last dot.

---

## Predict: Two Characters

```java
String word = "Hello";
System.out.println(word.charAt(1) + word.charAt(4));
```

<div class="choices">

**A.** eo

**B.** 212

**C.** A compile error

</div>

---

## Answer: Two Characters

<p class="caption">Console</p>

```text
212
```

**B.** Two `char`s add as numbers: `'e'` is 101 and `'o'` is 111. Start with `"" +` to join them instead.

---

## Problem: Initials

Print the initials of a name of any length.

```java
String name = "Grace Brewster Murray Hopper";
// fill in here
```

<p class="caption">Console</p>

```text
GBMH
```

---

## Solution: Initials

```java
String name = "Grace Brewster Murray Hopper";
String initials = "";
for (String part : name.split(" ")) {
  initials += part.charAt(0);
}
System.out.println(initials);
```

<p class="caption">Console</p>

```text
GBMH
```

Compare the [follower version](07-wrapper-classes-and-strings.html#55) from deck 07: `split` does the word-finding for you.

---

# What About Arrays and Lists?

---

## Predict: An Empty Name

```java
String[] names = new String[2];
names[0] = "Ada";
System.out.println(names[0] + " and " + names[1]);
```

<div class="choices">

**A.** Ada and

**B.** Ada and null

**C.** It stops with an error

</div>

---

## Answer: An Empty Name

<p class="caption">Console</p>

```text
Ada and null
```

**B.** Object elements start as `null`, and joining `null` to a `String` prints the word. Calling a method on it, like `names[1].length()`, would stop the program.

---

## Predict: Remove Twice

```java
ArrayList<Integer> list = new ArrayList<>();
list.add(1);
list.add(2);
list.add(3);
list.remove(Integer.valueOf(1));
list.remove(0);
System.out.println(list);
```

<div class="choices">

**A.** [3]

**B.** [2]

**C.** [2, 3]

**D.** [1, 3]

</div>

---

## Answer: Remove Twice

<p class="caption">Console</p>

```text
[3]
```

**A.** The first call removes the value 1, leaving `[2, 3]`. The second removes index 0, the 2.

---

## Predict: Double Each

```java
int[] values = {1, 2, 3};
for (int v : values) {
  v = v * 2;
}
System.out.println(Arrays.toString(values));
```

<div class="choices">

**A.** [2, 4, 6]

**B.** [1, 2, 3]

**C.** A compile error

</div>

---

## Answer: Double Each

<p class="caption">Console</p>

```text
[1, 2, 3]
```

**B.** The enhanced `for` hands you a copy of each element. To change the array, use an index: `values[i] = values[i] * 2;`.

---

## Problem: Second Largest

Find the second-largest value in one pass. Assume at least two values.

```java
int[] scores = {72, 95, 88, 64, 91};
// fill in here
```

<p class="caption">Console</p>

```text
Second largest: 91
```

---

## Solution: Second Largest

```java
int[] scores = {72, 95, 88, 64, 91};
int best = Math.max(scores[0], scores[1]);
int second = Math.min(scores[0], scores[1]);
for (int i = 2; i < scores.length; i++) {
  if (scores[i] > best) {
    second = best;
    best = scores[i];
  } else if (scores[i] > second) {
    second = scores[i];
  }
}
System.out.println("Second largest: " + second);
```

<p class="caption">Console</p>

```text
Second largest: 91
```

Two best-so-far variables. When a new best arrives, the old best becomes second: `second` follows `best`.

---

## Problem: Evens to a List

Write `evens`, which returns a list of the even values in an array.

```java
static void main(String[] args) {
  int[] values = {3, 8, 5, 12, 7, 2};
  System.out.println(evens(values));
}

// fill in here: evens(values)
```

<p class="caption">Console</p>

```text
[8, 12, 2]
```

---

## Solution: Evens to a List

```java
static void main(String[] args) {
  int[] values = {3, 8, 5, 12, 7, 2};
  System.out.println(evens(values));
}

static ArrayList<Integer> evens(int[] values) {
  ArrayList<Integer> result = new ArrayList<>();
  for (int value : values) {
    if (value % 2 == 0) {
      result.add(value);
    }
  }
  return result;
}
```

<p class="caption">Console</p>

```text
[8, 12, 2]
```

An array in, a list out: the list grows to fit however many pass.

---

# What About Objects?

---

## Predict: Change After Adding

```java
// Room.java
class Room {
  double width;
}
```

<!-- with: Room.java -->

```java
ArrayList<Room> rooms = new ArrayList<>();
Room den = new Room();
den.width = 10;
rooms.add(den);
den.width = 14;
System.out.println(rooms.get(0).width);
```

<div class="choices">

**A.** 10.0

**B.** 14.0

**C.** 0.0

</div>

---

## Answer: Change After Adding

<p class="caption">Console</p>

```text
14.0
```

**B.** The list holds a reference to `den`, not a copy, so the change shows through the list.

---

## Predict: No Name Yet

```java
// Pet.java
class Pet {
  String name;
}
```

<!-- with: Pet.java -->
<!-- no-run -->

```java
Pet rex = new Pet();
System.out.println(rex.name);
System.out.println(rex.name.length());
```

<div class="choices">

**A.** An empty line, then 0

**B.** null, then it stops with an error

**C.** A compile error

</div>

---

## Answer: No Name Yet

<p class="caption">Console</p>

```text
null
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "rex.name" is null
```

**B.** A `String` field starts as `null`. A constructor that sets every field avoids this.

---

## Problem: Movie

Write `Movie`: private title and minutes, a constructor, `toString` as below, and `isLongerThan(Movie other)`.

<!-- no-run -->

```java
Movie a = new Movie("Arrival", 116);
Movie b = new Movie("Up", 96);
System.out.println(a + " " + a.isLongerThan(b));
```

<p class="caption">Console</p>

```text
Arrival (1h 56m) true
```

---

## Solution: Movie

<div class="small-code">

```java
// Movie.java
class Movie {
  private String title;
  private int minutes;

  Movie(String title, int minutes) {
    this.title = title;
    this.minutes = minutes;
  }

  boolean isLongerThan(Movie other) {
    return minutes > other.minutes;
  }

  @Override
  public String toString() {
    return title + " (" + minutes / 60 + "h " + minutes % 60 + "m)";
  }
}
```

</div>

<!-- with: Movie.java -->

```java
Movie a = new Movie("Arrival", 116);
Movie b = new Movie("Up", 96);
System.out.println(a + " " + a.isLongerThan(b));
```

<p class="caption">Console</p>

```text
Arrival (1h 56m) true
```

---

## Problem: UML to Java

Write the class this diagram describes. `feed` adds to `meals`, and `isHungry` is `true` when `meals` is under 2.

<div class="small-table">
<center>

| Pet                    |
| ---------------------- |
| - name : String        |
| - meals : int          |
| + Pet(name : String)   |
| + feed() : void        |
| + isHungry() : boolean |

</center>
</div>

---

## Solution: UML to Java

```java
// Pet.java, from UML
class Pet {
  private String name;
  private int meals;

  Pet(String name) {
    this.name = name;
  }

  void feed() {
    meals++;
  }

  boolean isHungry() {
    return meals < 2;
  }
}
```

<!-- with: Pet.java, from UML -->

```java
Pet rex = new Pet("Rex");
rex.feed();
System.out.println(rex.isHungry());
rex.feed();
System.out.println(rex.isHungry());
```

<p class="caption">Console</p>

```text
true
false
```

`meals` is a counter kept in a field.

---

# What About Files?

---

## Predict: Write, Then Read

```java
PrintWriter out = new PrintWriter("log.txt");
out.println("start");
out.println("middle");
out.print("end");
out.close();
Scanner in = new Scanner(new File("log.txt"));
int lines = 0;
while (in.hasNextLine()) {
  in.nextLine();
  lines++;
}
in.close();
System.out.println(lines);
```

<div class="choices">

**A.** 2

**B.** 3

**C.** 0

</div>

---

## Answer: Write, Then Read

<p class="caption">Console</p>

```text
3
```

**B.** `print` writes "end" with no line break, but `hasNextLine` still finds it. Without `close()`, the file could have been empty, and the answer 0.

---

## Next Up: The Final Exam

The date and room are on the [schedule](../schedule.html).
