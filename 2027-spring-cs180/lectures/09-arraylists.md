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

# ArrayLists

Colan Biemer

---

# What If You Don't Know How Many?

---

## Room for Three

```java
String[] guests = new String[3];
guests[0] = "Ada";
guests[1] = "Grace";
guests[2] = "Alan";
guests[3] = "Linus";
```

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
```

An array's length is fixed when it is made. A guest list, a file of unknown length, or a shopping cart has no length to give it.

---

## A Bigger Array?

Make it large, and keep a [counter](01-algorithms-and-patterns.html#29) of how many slots are used.

```java
String[] guests = new String[100];
int count = 0;
guests[count] = "Ada";
count++;
guests[count] = "Grace";
count++;
System.out.println(count + " guests, room for " + guests.length);
```

<p class="caption">Console</p>

```text
2 guests, room for 100
```

Every loop has to stop at `count`, not `length`. Guest 101 still does not fit. What happens in a language that writes guest 101 anyway?

---

## 1988: The Morris Worm

On November 2, 1988, a program written by Robert Tappan Morris, a graduate student at Cornell, spread across the Internet [[1]](#36).

One way in was "a buffer overflow" in the finger service [[1]](#36): "a program writes data to a buffer beyond the buffer's allocated memory" [[2]](#36). Finger read a line with C's `gets`, which "does not perform bounds checking" [[7]](#36).

"It is usually reported that around 6,000 major UNIX machines were infected" [[1]](#36). It was "the first felony conviction in the US under the 1986 Computer Fraud and Abuse Act" [[1]](#36).

---

## The Collections Framework

![bg right:30%](../images/joshua-bloch.jpg)

Java's first versions had arrays, `Vector`, and `Hashtable`, "which unfortunately were not easy to extend" [[3]](#36).

JDK 1.2 added the **collections framework**, "designed and developed primarily by Joshua Bloch" [[3]](#36), who later became a Distinguished Engineer at Sun [[4]](#36). Its `ArrayList` is a "Resizable-array implementation" [[5]](#36): an array that grows as you add to it.

<span class="credit">Photo: Joshua Bloch at JavaOne in 2005, by [Billy Bob Bain](<https://commons.wikimedia.org/wiki/File:Joshua_Bloch_at_JavaOne_2005_(cropped).jpg>), CC BY 2.0</span>

---

## `ArrayList`

An [`ArrayList`](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/ArrayList.html) holds a list of objects that grows and shrinks. The type of its elements goes in angle brackets.

```java
ArrayList<String> guests = new ArrayList<>();
guests.add("Ada");
guests.add("Grace");
guests.add("Alan");
guests.add("Linus");
System.out.println(guests.size());
System.out.println(guests.get(0));
System.out.println(guests);
```

<p class="caption">Console</p>

```text
4
Ada
[Ada, Grace, Alan, Linus]
```

It needs `import java.util.ArrayList;`. `add` puts an element at the end, and printing the list shows every element.

---

## Predict: A List of `int`

<!-- no-run -->

```java
ArrayList<int> scores = new ArrayList<>();
scores.add(95);
System.out.println(scores);
```

<div class="choices">

**A.** [95]

**B.** 95

**C.** A compile error

</div>

---

## Answer: A List of `int`

<p class="caption">Console</p>

```text
Main.java:3: error: unexpected type
  required: reference
  found:    int
```

**C.** A list holds objects only. Use the [wrapper class](07-wrapper-classes-and-strings.html#11): `ArrayList<Integer>`, and autoboxing turns 95 into an `Integer`.

---

## `get` and `set`

`get(i)` reads the element at index `i`, and `set(i, value)` replaces it. Indexes start at 0, as in arrays.

```java
ArrayList<Integer> scores = new ArrayList<>();
scores.add(72);
scores.add(95);
scores.add(88);
scores.set(0, 75);
int total = scores.get(0) + scores.get(2);
System.out.println(scores + " " + total);
```

<p class="caption">Console</p>

```text
[75, 95, 88] 163
```

`get(3)` here stops with an `IndexOutOfBoundsException`: the list checks bounds too.

---

## Insert and Remove

`add(i, value)` inserts at index `i` and shifts the rest right. `remove(i)` takes out index `i`, shifts the rest left, and returns the removed element.

```java
ArrayList<String> line = new ArrayList<>();
line.add("Ada");
line.add("Alan");
line.add(1, "Grace");
System.out.println(line);
String served = line.remove(0);
System.out.println(served + " served, " + line + " waiting");
```

<p class="caption">Console</p>

```text
[Ada, Grace, Alan]
Ada served, [Grace, Alan] waiting
```

---

## Searching a List

`contains` answers yes or no. `indexOf` returns the first index, or -1, like [`indexOf`](07-wrapper-classes-and-strings.html#32) on a `String`. `remove` with an object removes its first match.

```java
ArrayList<String> line = new ArrayList<>();
line.add("Ada");
line.add("Grace");
line.add("Alan");
System.out.println(line.contains("Grace") + " " + line.indexOf("Alan"));
line.remove("Grace");
System.out.println(line + " " + line.indexOf("Grace"));
```

<p class="caption">Console</p>

```text
true 2
[Ada, Alan] -1
```

They compare with `equals`, so "grace" does not match "Grace".

---

## Predict: Remove the One

```java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(5);
numbers.add(10);
numbers.add(1);
numbers.remove(1);
System.out.println(numbers);
```

<div class="choices">

**A.** [5, 10]

**B.** [5, 1]

**C.** [10, 1]

</div>

---

## Answer: Remove the One

<p class="caption">Console</p>

```text
[5, 1]
```

**B.** An `int` argument means an index, so `remove(1)` removes index 1, the 10. To remove the value 1, pass an object: `numbers.remove(Integer.valueOf(1))`.

---

## Arrays and Lists Side by Side

<div class="small-table">
<center>

| Task             | Array `int[] a`      | List `ArrayList<Integer> list` |
| ---------------- | -------------------- | ------------------------------ |
| Make             | `new int[5]`         | `new ArrayList<>()`            |
| How many         | `a.length`           | `list.size()`                  |
| Read index `i`   | `a[i]`               | `list.get(i)`                  |
| Change index `i` | `a[i] = 7`           | `list.set(i, 7)`               |
| Add at the end   | not possible         | `list.add(7)`                  |
| Element type     | any type             | objects only                   |
| Print            | `Arrays.toString(a)` | `System.out.println(list)`     |

</center>
</div>

Use an array when the count is fixed, like the 7 days of a week, and a list when it changes.

---

# How Do You Walk Through a List?

---

## The Same Two Loops

An index loop stops before `size()`. The [enhanced `for`](08-arrays.html#15) works on lists unchanged.

```java
ArrayList<Double> prices = new ArrayList<>();
prices.add(3.50);
prices.add(12.25);
prices.add(4.75);
for (int i = 0; i < prices.size(); i++) {
  System.out.println((i + 1) + ". $" + prices.get(i));
}
double total = 0;
for (double price : prices) {
  total += price;
}
System.out.println("Total: $" + total);
```

<p class="caption">Console</p>

```text
1. $3.5
2. $12.25
3. $4.75
Total: $20.5
```

---

## Building a List in a Loop

Start with an empty list, and `add` inside an `if`: the new list holds only the elements that pass.

```java
int[] scores = {72, 45, 88, 59, 91};
ArrayList<Integer> passing = new ArrayList<>();
for (int score : scores) {
  if (score >= 60) {
    passing.add(score);
  }
}
System.out.println(passing + ", " + passing.size() + " passed");
```

<p class="caption">Console</p>

```text
[72, 88, 91], 3 passed
```

An array could not do this without knowing the count first.

---

## A List as a Parameter

A list is passed by reference, like an [array](08-arrays.html#24): a method can add to the caller's list.

```java
static void main(String[] args) {
  ArrayList<String> cart = new ArrayList<>();
  addTwice(cart, "apple");
  addTwice(cart, "pear");
  System.out.println(cart);
}

static void addTwice(ArrayList<String> list, String item) {
  list.add(item);
  list.add(item);
}
```

<p class="caption">Console</p>

```text
[apple, apple, pear, pear]
```

---

## Problem: Short Names

Return a new list of the names with 4 letters or fewer.

```java
static void main(String[] args) {
  String[] names = {"Ada", "Grace", "Alan", "Barbara", "Linus"};
  System.out.println(shortNames(names));
}

// fill in here: shortNames(names)
```

<p class="caption">Console</p>

```text
[Ada, Alan]
```

---

## Solution: Short Names

```java
static void main(String[] args) {
  String[] names = {"Ada", "Grace", "Alan", "Barbara", "Linus"};
  System.out.println(shortNames(names));
}

static ArrayList<String> shortNames(String[] names) {
  ArrayList<String> result = new ArrayList<>();
  for (String name : names) {
    if (name.length() <= 4) {
      result.add(name);
    }
  }
  return result;
}
```

<p class="caption">Console</p>

```text
[Ada, Alan]
```

The return type names the element type too: `ArrayList<String>`.

---

## Predict: Remove While Walking

```java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(2);
numbers.add(4);
numbers.add(5);
for (int i = 0; i < numbers.size(); i++) {
  if (numbers.get(i) % 2 == 0) {
    numbers.remove(i);
  }
}
System.out.println(numbers);
```

<div class="choices">

**A.** [5]

**B.** [4, 5]

**C.** [2, 4, 5]

</div>

---

## Answer: Remove While Walking

<p class="caption">Console</p>

```text
[4, 5]
```

**B.** Removing index 0 shifts 4 into index 0, then `i++` moves past it. Walk backward, so a removal shifts only elements already checked:

```java
for (int i = numbers.size() - 1; i >= 0; i--) {
  if (numbers.get(i) % 2 == 0) {
    numbers.remove(i);
  }
}
```

---

## Problem: No Repeats

Add each name to `unique` only the first time it appears.

```java
String[] signIns = {"Ada", "Alan", "Ada", "Grace", "Alan", "Ada"};
ArrayList<String> unique = new ArrayList<>();
// fill in here
System.out.println(unique);
```

<p class="caption">Console</p>

```text
[Ada, Alan, Grace]
```

---

## Solution: No Repeats

```java
String[] signIns = {"Ada", "Alan", "Ada", "Grace", "Alan", "Ada"};
ArrayList<String> unique = new ArrayList<>();
for (String name : signIns) {
  if (!unique.contains(name)) {
    unique.add(name);
  }
}
System.out.println(unique);
```

<p class="caption">Console</p>

```text
[Ada, Alan, Grace]
```

`contains` is a [linear search](08-arrays.html#20) through the list each time.

---

## Reading Lines into a List

The [line-reading loop](05-loops-and-files.html#80) can `add` each line, so the file can be any length. A `Scanner` reads a `String` the same way it reads a `File`, which keeps this example self-contained.

```java
Scanner in = new Scanner("Ada\nGrace\nAlan\n");
ArrayList<String> names = new ArrayList<>();
while (in.hasNextLine()) {
  names.add(in.nextLine());
}
in.close();
System.out.println(names.size() + " names: " + names);
```

<p class="caption">Console</p>

```text
3 names: [Ada, Grace, Alan]
```

---

## Sorting

`Collections.sort` puts a list in order, and `Arrays.sort` an array. Both change the original.

```java
ArrayList<String> names = new ArrayList<>();
names.add("Grace");
names.add("Ada");
names.add("alan");
Collections.sort(names);
System.out.println(names);
int[] scores = {88, 72, 95};
Arrays.sort(scores);
System.out.println(Arrays.toString(scores));
```

<p class="caption">Console</p>

```text
[Ada, Grace, alan]
[72, 88, 95]
```

Strings sort by [character code](04-decision-structures.html#63), so lowercase comes after uppercase.

---

# How Does a List Grow?

---

## Capacity

Inside, an `ArrayList` is an array with spare room. Its **size** is how many elements it holds, and its **capacity** is how many fit before it needs a bigger array.

"As elements are added to an ArrayList, its capacity grows automatically" [[5]](#36). When the array is full, `add` makes a bigger one and copies every element across.

The documentation promises only that "adding an element has constant amortized time cost" [[5]](#36): the copies are rare enough that, on average, each `add` stays fast.

---

## Growing by Hand

This is the [bigger array](#4) with the missing step: when it is full, double it.

<div class="small-code">

```java
String[] items = new String[2];
int count = 0;
String[] incoming = {"Ada", "Grace", "Alan", "Linus", "Barbara"};
for (String name : incoming) {
  if (count == items.length) {
    String[] bigger = new String[items.length * 2];
    for (int i = 0; i < count; i++) {
      bigger[i] = items[i];
    }
    items = bigger;
    System.out.println("Grew to " + items.length);
  }
  items[count] = name;
  count++;
}
System.out.println(count + " items, capacity " + items.length);
```

</div>

<p class="caption">Console</p>

```text
Grew to 4
Grew to 8
5 items, capacity 8
```

---

# Which Patterns Did We Use?

---

## Container

Sajaniemi names one more role: a **container** is "A data structure where elements can be added and removed" [[6]](#36). An array is not one: its length never changes. An `ArrayList` is.

```java
ArrayList<Integer> rolls = new ArrayList<>();
Random dice = new Random(42);
int total = 0;
while (total < 20) {
  int roll = dice.nextInt(6) + 1;
  rolls.add(roll);
  total += roll;
}
System.out.println(rolls + " total " + total);
```

<p class="caption">Console</p>

```text
[3, 4, 1, 3, 1, 2, 6] total 20
```

---

## Problem: Name the Patterns

<div class="small-code">

```java
ArrayList<String> words = new ArrayList<>();
words.add("tree");
words.add("a");
words.add("forest");
words.add("of");
words.add("pines");
String longest = "";
ArrayList<String> shortOnes = new ArrayList<>();
for (String word : words) {
  if (word.length() > longest.length()) {
    longest = word;
  }
  if (word.length() < 3) {
    shortOnes.add(word);
  }
}
System.out.println(longest + " " + shortOnes);
```

</div>

Name the role of `word` in the loop above, and of `longest` and `shortOnes`.

---

## Solution: Name the Patterns

<p class="caption">Console</p>

```text
forest [a, of]
```

<div class="small-table">
<center>

| Variable    | Pattern                                   |
| ----------- | ----------------------------------------- |
| `word`      | most-recent holder: the element this time |
| `longest`   | best so far (most-wanted holder)          |
| `shortOnes` | container, filled by a filter             |
| `words`     | container                                 |

</center>
</div>

---

## Next Up: Java Objects

[Java Objects](10-java-objects.html)

---

## References

<div class="references">

[1] "Morris worm," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Morris_worm](https://en.wikipedia.org/wiki/Morris_worm) (accessed Dec. 23, 2026).

[2] "Buffer overflow," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Buffer_overflow](https://en.wikipedia.org/wiki/Buffer_overflow) (accessed Dec. 23, 2026).

[3] "Java collections framework," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Java_collections_framework](https://en.wikipedia.org/wiki/Java_collections_framework) (accessed Dec. 23, 2026).

[4] "Joshua Bloch," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Joshua_Bloch](https://en.wikipedia.org/wiki/Joshua_Bloch) (accessed Dec. 23, 2026).

[5] Oracle, "Class ArrayList," _Java SE 27 API Specification_. [Online]. Available: [https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/ArrayList.html](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/ArrayList.html) (accessed Dec. 23, 2026).

[6] J. Sajaniemi, "A list of data entity roles (v2)," Roles of Variables Home Page, Feb. 8, 2006. [Online]. Available: [http://saja.kapsi.fi/var_roles/role_list.html](http://saja.kapsi.fi/var_roles/role_list.html) (accessed Dec. 23, 2026).

[7] "gets, gets_s," _cppreference.com_. [Online]. Available: [https://en.cppreference.com/w/c/io/gets](https://en.cppreference.com/w/c/io/gets) (accessed Dec. 23, 2026).

</div>
