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
.small-code pre { font-size: 0.75em; }
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# Java Objects

Colan Biemer

---

# What If a Value Knew What It Was?

---

## Three Rooms

```java
String name1 = "Kitchen";
double width1 = 12;
double length1 = 10;
String name2 = "Office";
double width2 = 9;
double length2 = 11;
System.out.println(name1 + ": " + width1 * length1);
System.out.println(name2 + ": " + width2 * length2);
```

<p class="caption">Console</p>

```text
Kitchen: 120.0
Office: 99.0
```

Nothing ties `width2` to `name2` but its name. Three parallel arrays have the same problem: sort one, and the others no longer line up.

---

## 1999: Mars Climate Orbiter

On September 23, 1999, NASA lost contact with the Mars Climate Orbiter as it went into orbit [[1]](#73).

Ground software from Lockheed Martin "produced results in pound-force seconds." A second system "expected those results to be in newton-seconds (incorrect by a factor of 4.45)" [[1]](#73).

The orbiter and its partner mission, the Mars Polar Lander, cost $327.6 million, launch included [[1]](#73). The numbers were right; nothing said which unit they were in.

---

## A Number and Its Meaning

A `double` holds 4.45 and nothing else. What if a value carried its unit, or a room carried its name, width, and length together, with methods that use them correctly?

That is an **object**. The idea is older than the Mars orbiter.

---

## 1962–1968: Simula

![bg right:30%](../images/kristen-nygaard.png)

Ole-Johan Dahl and Kristen Nygaard built Simula at the Norwegian Computing Center in Oslo [[2]](#73). The first version, by 1962, "was designed for doing simulations" [[2]](#73).

"Simula 67 introduced objects, classes, inheritance and subclasses" [[2]](#73). Their 2001 Turing Award was "For ideas fundamental to the emergence of object oriented programming" [[3]](#73).

<span class="credit">Photo: Kristen Nygaard in 1997, by [Jorge Stolfi](https://commons.wikimedia.org/wiki/File:Kristen-Nygaard-SBLP-1997-head.png), public domain</span>

---

## 1970s: Smalltalk

![bg right:35%](../images/alan-kay.jpg)

Alan Kay joined Xerox PARC in 1970 [[4]](#73). There he led the development of Smalltalk, "personally designing most of the early versions of the language and coining the term "object-oriented"" [[4]](#73).

<span class="credit">Photo: Alan Kay with a Dynabook prototype, by [Marcin Wichary](<https://commons.wikimedia.org/wiki/File:Alan_Kay_and_the_prototype_of_the_Dynabook_(3009206205).jpg>), CC BY 2.0</span>

---

# How Do You Make a Class?

---

## Class and Object

A **class** describes a kind of thing: the data each one holds, in **fields**, and what it can do, in **methods**. An **object** is one thing made from the class.

```java
// Room.java
class Room {
  String name;
  double width;
  double length;

  double area() {
    return width * length;
  }
}
```

`Room` is the blueprint. The kitchen and the office will be two objects.

---

## Making Objects

`new Room()` makes an object, and the variable holds a reference to it. A dot reaches its fields and methods.

<!-- with: Room.java -->

```java
Room kitchen = new Room();
kitchen.name = "Kitchen";
kitchen.width = 12;
kitchen.length = 10;
Room office = new Room();
office.name = "Office";
office.width = 9;
office.length = 11;
System.out.println(kitchen.name + ": " + kitchen.area());
System.out.println(office.name + ": " + office.area());
```

<p class="caption">Console</p>

```text
Kitchen: 120.0
Office: 99.0
```

---

## One Class, One File

In IntelliJ, each class goes in its own file named after it: `Room.java` beside `Main.java`, in the same `src` folder. Right-click `src`, then **New -> Java Class**.

`main` stays in `Main`, and uses `Room` with no `import`.

In these slides, a block that starts with `// Room.java` is that file.

---

## Predict: Two Rooms

<!-- with: Room.java -->

```java
Room a = new Room();
a.width = 5;
Room b = new Room();
b.width = 8;
a.width = 6;
System.out.println(a.width + " " + b.width);
```

<div class="choices">

**A.** 6.0 8.0

**B.** 6.0 6.0

**C.** 5.0 8.0

</div>

---

## Answer: Two Rooms

<p class="caption">Console</p>

```text
6.0 8.0
```

**A.** Each object has its own copy of every field. Changing `a` leaves `b` alone.

---

## Instance Methods

`area` has no `static`: it is an **instance method**, called on one object, and it reads that object's fields. A `static` method, like every method you wrote before this deck, belongs to the class and has no object.

<!-- with: Room.java -->

```java
Room hall = new Room();
hall.width = 3;
hall.length = 15;
System.out.println(hall.area());
hall.length = 20;
System.out.println(hall.area());
```

<p class="caption">Console</p>

```text
45.0
60.0
```

---

## Predict: No Object

<!-- with: Room.java -->
<!-- no-run -->

```java
System.out.println(Room.area());
```

<div class="choices">

**A.** 0.0

**B.** A compile error

**C.** It stops with an error

</div>

---

## Answer: No Object

<p class="caption">Console</p>

```text
Main.java:3: error: non-static method area() cannot be referenced from a static context
```

**B.** `area` needs a room to measure. Call it on an object: `hall.area()`.

---

## 1997: UML

Grady Booch and James Rumbaugh merged their diagram methods at Rational Software, and Ivar Jacobson's joined after [[5]](#73). "In 1997, UML was adopted as a standard by the Object Management Group" [[5]](#73).

A **UML class diagram** draws a class as a box: the name, then the fields, then the methods.

<div class="small-table">
<center>

| Room            |
| --------------- |
| name : String   |
| width : double  |
| length : double |
| area() : double |

</center>
</div>

The type comes after a colon, the reverse of Java.

---

## Problem: Book

Write a `Book` class with a title, a page count, and a method `minutesToRead(int pagesPerMinute)`.

<!-- no-run -->

```java
// fill in here: Book.java

// Main.java
Book novel = new Book();
novel.title = "Frankenstein";
novel.pages = 280;
System.out.println(novel.title + ": " + novel.minutesToRead(2) + " minutes");
```

<p class="caption">Console</p>

```text
Frankenstein: 140 minutes
```

---

## Solution: Book

```java
// Book.java
class Book {
  String title;
  int pages;

  int minutesToRead(int pagesPerMinute) {
    return pages / pagesPerMinute;
  }
}
```

<!-- with: Book.java -->

```java
Book novel = new Book();
novel.title = "Frankenstein";
novel.pages = 280;
System.out.println(novel.title + ": " + novel.minutesToRead(2) + " minutes");
```

<p class="caption">Console</p>

```text
Frankenstein: 140 minutes
```

A method can take parameters and read fields at once.

---

# How Does an Object Start?

---

## Predict: A Fresh Object

<!-- with: Room.java -->

```java
Room empty = new Room();
System.out.println(empty.name + " " + empty.width);
```

<div class="choices">

**A.** A compile error

**B.** null 0.0

**C.** It stops with an error

</div>

---

## Answer: A Fresh Object

<p class="caption">Console</p>

```text
null 0.0
```

**B.** Fields start at a default: 0 for numbers, `false` for `boolean`, and `null` for objects. **`null`** means "no object." Unlike a [local variable](06-methods.html#26), a field can be used before you set it, which hides the mistake.

---

## Constructors

A **constructor** runs when `new` makes the object, and sets its fields. It has the class's name and no return type.

```java
// Rectangle.java
class Rectangle {
  double width;
  double height;

  Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  double area() {
    return width * height;
  }

  Rectangle scaled(double factor) {
    return new Rectangle(width * factor, height * factor);
  }
}
```

<!-- with: Rectangle.java -->

```java
Rectangle door = new Rectangle(3, 7);
System.out.println(door.area());
```

<p class="caption">Console</p>

```text
21.0
```

---

## `this`

The parameter `width` hides the field `width`. **`this`** is the object being built or used, so `this.width` is the field.

```java
// Box.java
class Box {
  double width;

  Box(double width) {
    width = width;
  }

  double getWidth() {
    return width;
  }
}
```

<!-- with: Box.java -->

```java
Box box = new Box(4);
System.out.println(box.getWidth());
```

<p class="caption">Console</p>

```text
0.0
```

`width = width;` copies the parameter onto itself, and the field stays 0.0. It compiles, so the bug is silent.

---

## Predict: No Arguments

<!-- with: Rectangle.java -->
<!-- no-run -->

```java
Rectangle blank = new Rectangle();
System.out.println(blank.area());
```

<div class="choices">

**A.** 0.0

**B.** A compile error

**C.** null

</div>

---

## Answer: No Arguments

<p class="caption">Console</p>

```text
Main.java:3: error: constructor Rectangle in class Rectangle cannot be applied to given types;
```

**B.** Java gives a class an empty constructor only when it has none. Once `Rectangle(double, double)` exists, `new Rectangle()` needs a constructor of its own.

---

## Overloading

Methods and constructors can share a name when their parameter lists differ. That is **overloading**, and Java picks by the arguments, as with `println(int)` and `println(String)`.

```java
// Square.java
class Square {
  double side;

  Square() {
    this(1);
  }

  Square(double side) {
    this.side = side;
  }

  double area() {
    return side * side;
  }
}
```

<!-- with: Square.java -->

```java
System.out.println(new Square().area() + " " + new Square(3).area());
```

<p class="caption">Console</p>

```text
1.0 9.0
```

`this(1)` calls the other constructor, so the setup is written once.

---

# Who Can Change the Fields?

---

## Any Code Can Break It

<!-- with: Room.java -->

```java
Room closet = new Room();
closet.width = -4;
closet.length = 3;
System.out.println(closet.area());
```

<p class="caption">Console</p>

```text
-12.0
```

No room is -4 feet wide, and the class cannot stop it. Every `if` that should guard `width` would have to be copied into every program that uses `Room`.

---

## `private`

A `private` field can be read and changed only by code inside its own class.

```java
// Account.java
class Account {
  private String owner;
  private double balance;

  Account(String owner) {
    this.owner = owner;
  }

  String getOwner() {
    return owner;
  }

  double getBalance() {
    return balance;
  }

  void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
    }
  }
}
```

---

## Predict: Reach In

<!-- with: Account.java -->
<!-- no-run -->

```java
Account ada = new Account("Ada");
ada.balance = 1000000;
System.out.println(ada.getBalance());
```

<div class="choices">

**A.** 1000000.0

**B.** 0.0

**C.** A compile error

</div>

---

## Answer: Reach In

<p class="caption">Console</p>

```text
Main.java:4: error: balance has private access in Account
```

**C.** Outside `Account`, `balance` does not exist. The only way to add money is `deposit`, and `deposit` checks the amount.

---

## Getters and Setters

A **getter** (accessor) returns a private field. A **setter** (mutator) changes it, and can refuse a bad value: a [guard](01-algorithms-and-patterns.html#37) that lives in one place.

<!-- with: Account.java -->

```java
Account ada = new Account("Ada");
ada.deposit(50);
ada.deposit(-20);
System.out.println(ada.getOwner() + " has $" + ada.getBalance());
```

<p class="caption">Console</p>

```text
Ada has $50.0
```

`getOwner` has no setter, so after the account is made, its owner can never change.

---

## Encapsulation

**Encapsulation** keeps an object's fields private and lets other code use them only through its methods. The class then decides which values are allowed.

<div class="small-table">
<center>

| Account                           |
| --------------------------------- |
| - owner : String                  |
| - balance : double                |
| + getOwner() : String             |
| + getBalance() : double           |
| + deposit(amount : double) : void |

</center>
</div>

In UML, `-` marks private and `+` public.

---

## Problem: Withdraw

Add `withdraw(double amount)` to `Account`. It returns `true` and takes the money only when the amount is positive and no more than the balance.

<!-- no-run -->

```java
Account grace = new Account("Grace");
grace.deposit(100);
System.out.println(grace.withdraw(30) + " " + grace.withdraw(500) + " " + grace.getBalance());
```

<p class="caption">Console</p>

```text
true false 70.0
```

---

## Solution: Withdraw

```java
// Account.java, with withdraw
class Account {
  private String owner;
  private double balance;

  Account(String owner) {
    this.owner = owner;
  }

  double getBalance() {
    return balance;
  }

  void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
    }
  }

  boolean withdraw(double amount) {
    if (amount <= 0 || amount > balance) {
      return false;
    }
    balance -= amount;
    return true;
  }
}
```

<!-- with: Account.java, with withdraw -->

```java
Account grace = new Account("Grace");
grace.deposit(100);
System.out.println(grace.withdraw(30) + " " + grace.withdraw(500) + " " + grace.getBalance());
```

<p class="caption">Console</p>

```text
true false 70.0
```

---

## Problem: Thermometer

Write `Thermometer`: a constructor takes Celsius, a setter refuses anything below -273.15, and a getter returns Fahrenheit (C × 9 / 5 + 32).

<!-- no-run -->

```java
Thermometer t = new Thermometer(20);
t.setCelsius(-300);
System.out.println(t.getFahrenheit());
t.setCelsius(100);
System.out.println(t.getFahrenheit());
```

<p class="caption">Console</p>

```text
68.0
212.0
```

---

## Solution: Thermometer

<div class="small-code">

```java
// Thermometer.java
class Thermometer {
  private static final double ABSOLUTE_ZERO = -273.15;
  private double celsius;

  Thermometer(double celsius) {
    setCelsius(celsius);
  }

  void setCelsius(double celsius) {
    if (celsius >= ABSOLUTE_ZERO) {
      this.celsius = celsius;
    }
  }

  double getFahrenheit() {
    return celsius * 9 / 5 + 32;
  }
}
```

</div>

<!-- with: Thermometer.java -->

```java
Thermometer t = new Thermometer(20);
t.setCelsius(-300);
System.out.println(t.getFahrenheit());
t.setCelsius(100);
System.out.println(t.getFahrenheit());
```

<p class="caption">Console</p>

```text
68.0
212.0
```

The constructor calls the setter, so even the starting value is checked.

---

## A Unit in the Class

Back to the [orbiter](#4): a class can store one unit and convert at the door.

```java
// Impulse.java
class Impulse {
  private static final double NEWTONS_PER_POUND_FORCE = 4.44822;
  private double newtonSeconds;

  static Impulse fromPoundForceSeconds(double value) {
    Impulse result = new Impulse();
    result.newtonSeconds = value * NEWTONS_PER_POUND_FORCE;
    return result;
  }

  double inNewtonSeconds() {
    return newtonSeconds;
  }
}
```

<!-- with: Impulse.java -->

```java
Impulse burn = Impulse.fromPoundForceSeconds(10);
System.out.printf("%.2f%n", burn.inNewtonSeconds());
```

<p class="caption">Console</p>

```text
44.48
```

---

# How Do You Print and Compare Objects?

---

## Printing an Object

<!-- with: Rectangle.java -->
<!-- no-run -->

```java
Rectangle door = new Rectangle(3, 7);
System.out.println(door);
```

<p class="caption">Console</p>

```text
Rectangle@1b6d3586
```

Java does not know which fields matter, so it prints the class name and a hash code, a number that changes from run to run.

---

## `toString`

When an object is printed or joined to a `String`, Java calls its `toString` method. Write one, and `@Override` says it replaces the default.

```java
// Point.java
class Point {
  private int x;
  private int y;

  Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ")";
  }
}
```

<!-- with: Point.java -->

```java
Point p = new Point(3, 4);
System.out.println(p);
System.out.println("Start at " + p);
```

<p class="caption">Console</p>

```text
(3, 4)
Start at (3, 4)
```

`toString` must be `public`, because the one it replaces is.

---

## Predict: Equal Points

<!-- with: Point.java -->

```java
Point a = new Point(3, 4);
Point b = new Point(3, 4);
System.out.println(a == b);
```

<div class="choices">

**A.** true

**B.** false

**C.** A compile error

</div>

---

## Answer: Equal Points

<p class="caption">Console</p>

```text
false
```

**B.** `==` compares references, as with [two boxes](07-wrapper-classes-and-strings.html#16): two `new` calls make two objects. To compare their fields, the class needs an `equals` method.

---

## `equals`

```java
// Point.java, with equals
class Point {
  private int x;
  private int y;

  Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  boolean equals(Point other) {
    return other != null && x == other.x && y == other.y;
  }
}
```

<!-- with: Point.java, with equals -->

```java
Point a = new Point(3, 4);
System.out.println(a.equals(new Point(3, 4)) + " " + a.equals(new Point(4, 3)));
```

<p class="caption">Console</p>

```text
true false
```

A method can read `other.x` though it is private: `private` limits by class, not by object. The full version takes an `Object`; this one is enough for comparing two `Point`s.

---

## Problem: Time of Day

Write `Clock` with hours and minutes, a `toString` that prints `9:05`, and an `equals`.

<!-- no-run -->

```java
Clock open = new Clock(9, 5);
Clock now = new Clock(9, 5);
System.out.println("Opens at " + open + ": " + open.equals(now));
```

<p class="caption">Console</p>

```text
Opens at 9:05: true
```

---

## Solution: Time of Day

<div class="small-code">

```java
// Clock.java
class Clock {
  private int hours;
  private int minutes;

  Clock(int hours, int minutes) {
    this.hours = hours;
    this.minutes = minutes;
  }

  @Override
  public String toString() {
    return String.format("%d:%02d", hours, minutes);
  }

  boolean equals(Clock other) {
    return other != null && hours == other.hours && minutes == other.minutes;
  }
}
```

</div>

<!-- with: Clock.java -->

```java
Clock open = new Clock(9, 5);
Clock now = new Clock(9, 5);
System.out.println("Opens at " + open + ": " + open.equals(now));
```

<p class="caption">Console</p>

```text
Opens at 9:05: true
```

`%02d` pads with a zero: [`String.format`](03-java-fundamentals.html#80) again.

---

# What Happens When You Pass an Object?

---

## Predict: Grow the Room

<!-- with: Room.java -->

```java
static void main(String[] args) {
  Room den = new Room();
  den.width = 10;
  widen(den);
  System.out.println(den.width);
}

static void widen(Room room) {
  room.width += 2;
}
```

<div class="choices">

**A.** 10.0

**B.** 12.0

**C.** A compile error

</div>

---

## Answer: Grow the Room

<p class="caption">Console</p>

```text
12.0
```

**B.** The method gets a copy of the reference, as with an [array](08-arrays.html#24), so `room` and `den` are one object.

---

## Predict: Replace the Room

<!-- with: Room.java -->

```java
static void main(String[] args) {
  Room den = new Room();
  den.width = 10;
  replace(den);
  System.out.println(den.width);
}

static void replace(Room room) {
  room = new Room();
  room.width = 50;
}
```

<div class="choices">

**A.** 10.0

**B.** 50.0

**C.** 0.0

</div>

---

## Answer: Replace the Room

<p class="caption">Console</p>

```text
10.0
```

**A.** `room = new Room()` points the method's copy at a new object, as in [change a `String`](06-methods.html#30). `den` still points at the old room.

---

## Returning an Object

A method can build and return an object, and the caller gets its reference.

<!-- with: Rectangle.java -->

```java
Rectangle small = new Rectangle(2, 3);
Rectangle big = small.scaled(10);
System.out.println(small.area() + " " + big.area());
```

<p class="caption">Console</p>

```text
6.0 600.0
```

`scaled`, on the [constructors](#23) slide, makes a new rectangle and leaves `small` alone.

---

## Predict: Nobody Home

<!-- with: Point.java -->
<!-- no-run -->

```java
Point[] marks = new Point[2];
marks[0] = new Point(1, 1);
System.out.println(marks[0]);
System.out.println(marks[1].toString());
```

<div class="choices">

**A.** (1, 1), then null

**B.** (1, 1), then it stops with an error

**C.** (1, 1), then (0, 0)

</div>

---

## Answer: Nobody Home

<p class="caption">Console</p>

```text
(1, 1)
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "Point.toString()" because "marks[1]" is null
```

**B.** An array of objects starts full of `null`. Calling a method on `null` stops the program. Printing `marks[1]` alone would print `null`.

---

## Lists of Objects

An `ArrayList` can hold any class, and the loops are the same as for numbers.

<!-- with: Rectangle.java -->

```java
ArrayList<Rectangle> rugs = new ArrayList<>();
rugs.add(new Rectangle(5, 8));
rugs.add(new Rectangle(9, 12));
rugs.add(new Rectangle(4, 6));
Rectangle largest = rugs.get(0);
for (Rectangle rug : rugs) {
  if (rug.area() > largest.area()) {
    largest = rug;
  }
}
System.out.println("Largest rug: " + largest.area() + " square feet");
```

<p class="caption">Console</p>

```text
Largest rug: 108.0 square feet
```

[Best so far](01-algorithms-and-patterns.html#31) keeps the whole object, not just its area.

---

## A `static` Field

A `static` field belongs to the class: one copy shared by every object. It can count the objects made.

```java
// Ticket.java
class Ticket {
  private static int issued = 0;
  private int number;

  Ticket() {
    issued++;
    number = issued;
  }

  int getNumber() {
    return number;
  }

  static int getIssued() {
    return issued;
  }
}
```

<!-- with: Ticket.java -->

```java
Ticket a = new Ticket();
Ticket b = new Ticket();
Ticket c = new Ticket();
System.out.println(b.getNumber() + " of " + Ticket.getIssued());
```

<p class="caption">Console</p>

```text
2 of 3
```

`issued` is a [counter](01-algorithms-and-patterns.html#29) shared by the whole class.

---

## Problem: Cheapest Item

Write `Item` with a name and a price, then find the cheapest in the list.

<!-- no-run -->

```java
ArrayList<Item> cart = new ArrayList<>();
cart.add(new Item("Notebook", 4.25));
cart.add(new Item("Pen", 1.50));
cart.add(new Item("Backpack", 39.99));
// fill in here
```

<p class="caption">Console</p>

```text
Cheapest: Pen at $1.50
```

---

## Solution: Cheapest Item

<div class="small-code">

```java
// Item.java
class Item {
  private String name;
  private double price;

  Item(String name, double price) {
    this.name = name;
    this.price = price;
  }

  String getName() {
    return name;
  }

  double getPrice() {
    return price;
  }
}
```

</div>

<!-- with: Item.java -->

```java
ArrayList<Item> cart = new ArrayList<>();
cart.add(new Item("Notebook", 4.25));
cart.add(new Item("Pen", 1.50));
cart.add(new Item("Backpack", 39.99));
Item cheapest = cart.get(0);
for (Item item : cart) {
  if (item.getPrice() < cheapest.getPrice()) {
    cheapest = item;
  }
}
System.out.printf("Cheapest: %s at $%.2f%n", cheapest.getName(), cheapest.getPrice());
```

<p class="caption">Console</p>

```text
Cheapest: Pen at $1.50
```

---

# Can an Object Hold Other Objects?

---

## Aggregation

**Aggregation** is a "has-a" relationship: one object holds references to others. A spacecraft has crew members.

<div class="small-code">

```java
// CrewMember.java
class CrewMember {
  private String name;
  private String role;

  CrewMember(String name, String role) {
    this.name = name;
    this.role = role;
  }

  @Override
  public String toString() {
    return name + " (" + role + ")";
  }
}
```

</div>

---

## The Spacecraft

<div class="small-code">

```java
// Spacecraft.java
class Spacecraft {
  private String name;
  private ArrayList<CrewMember> crew = new ArrayList<>();

  Spacecraft(String name) {
    this.name = name;
  }

  void board(CrewMember member) {
    crew.add(member);
  }

  @Override
  public String toString() {
    return name + " with " + crew.size() + " crew: " + crew;
  }
}
```

</div>

<!-- with: CrewMember.java -->
<!-- with: Spacecraft.java -->

```java
Spacecraft eagle = new Spacecraft("Eagle");
eagle.board(new CrewMember("Neil Armstrong", "commander"));
eagle.board(new CrewMember("Buzz Aldrin", "pilot"));
System.out.println(eagle);
```

<p class="caption">Console</p>

```text
Eagle with 2 crew: [Neil Armstrong (commander), Buzz Aldrin (pilot)]
```

The list's `toString` calls each crew member's `toString`.

---

## Aggregation in UML

<div class="small-table">
<center>

| Spacecraft                       |     | CrewMember            |
| -------------------------------- | --- | --------------------- |
| - name : String                  | ◇── | - name : String       |
| - crew : ArrayList\<CrewMember\> |     | - role : String       |
| + board(member : CrewMember)     |     | + toString() : String |

</center>
</div>

The hollow diamond sits on the side that holds the others. A crew member exists apart from the spacecraft and could board another one.

---

## Predict: One Room, Two Floors

<!-- with: Room.java -->

```java
Room shared = new Room();
shared.width = 10;
Room[] floorA = {shared};
Room[] floorB = {shared};
floorA[0].width = 15;
System.out.println(floorB[0].width);
```

<div class="choices">

**A.** 10.0

**B.** 15.0

**C.** 0.0

</div>

---

## Answer: One Room, Two Floors

<p class="caption">Console</p>

```text
15.0
```

**B.** Both arrays hold the same reference, as in [copy or same](08-arrays.html#26). Holding an object does not copy it.

---

## Problem: Gradebook

A `Course` has a name and a list of `Student`s, each with a name and a GPA. Write `Course.averageGpa()`, returning 0 when the course is empty.

<!-- no-run -->

```java
Course cs180 = new Course("CS 180");
cs180.enroll(new Student("Ada", 3.9));
cs180.enroll(new Student("Alan", 3.4));
cs180.enroll(new Student("Grace", 3.8));
System.out.printf("%s average: %.2f%n", cs180.getName(), cs180.averageGpa());
```

<p class="caption">Console</p>

```text
CS 180 average: 3.70
```

---

## Solution: Gradebook

<div class="small-code">

```java
// Course.java
class Course {
  private String name;
  private ArrayList<Student> students = new ArrayList<>();

  Course(String name) {
    this.name = name;
  }

  String getName() {
    return name;
  }

  void enroll(Student student) {
    students.add(student);
  }

  double averageGpa() {
    if (students.isEmpty()) {
      return 0;
    }
    double total = 0;
    for (Student student : students) {
      total += student.getGpa();
    }
    return total / students.size();
  }
}
```

</div>

The guard, then a running total over the list. `Student` is two fields, a constructor, and `getGpa`.

---

## Running the Gradebook

```java
// Student.java
class Student {
  private String name;
  private double gpa;

  Student(String name, double gpa) {
    this.name = name;
    this.gpa = gpa;
  }

  double getGpa() {
    return gpa;
  }
}
```

<!-- with: Course.java -->
<!-- with: Student.java -->

```java
Course cs180 = new Course("CS 180");
cs180.enroll(new Student("Ada", 3.9));
cs180.enroll(new Student("Alan", 3.4));
cs180.enroll(new Student("Grace", 3.8));
System.out.printf("%s average: %.2f%n", cs180.getName(), cs180.averageGpa());
```

<p class="caption">Console</p>

```text
CS 180 average: 3.70
```

---

# Which Patterns Did We Use?

---

## Problem: Name the Patterns

<div class="small-code">

```java
// Scoreboard.java
class Scoreboard {
  private static final int WIN_SCORE = 21;
  private int points;
  private int best;
  private int rounds;
  private int lastRound;

  void record(int score) {
    lastRound = score;
    points += score;
    rounds++;
    if (score > best) {
      best = score;
    }
  }

  boolean hasWon() {
    return points >= WIN_SCORE;
  }

  @Override
  public String toString() {
    return points + " in " + rounds + " rounds, best " + best + ", last " + lastRound;
  }
}
```

</div>

Name the role of each field. Fields keep their values between calls; what does that change about these patterns?

---

## Solution: Name the Patterns

<div class="small-table">
<center>

| Field       | Pattern                          |
| ----------- | -------------------------------- |
| `WIN_SCORE` | fixed value                      |
| `points`    | running total (gatherer)         |
| `rounds`    | counter                          |
| `best`      | best so far (most-wanted holder) |
| `lastRound` | most-recent holder               |

</center>
</div>

<!-- with: Scoreboard.java -->

```java
Scoreboard board = new Scoreboard();
board.record(7);
board.record(9);
board.record(6);
System.out.println(board + " " + board.hasWon());
```

<p class="caption">Console</p>

```text
22 in 3 rounds, best 9, last 6 true
```

A loop used to update these patterns. Now each call to `record` is one step, and the object keeps the state between steps.

---

## Next Up: Final Review

[Final Review](11-final-review.html)

---

## References

<div class="references">

[1] "Mars Climate Orbiter," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Mars_Climate_Orbiter](https://en.wikipedia.org/wiki/Mars_Climate_Orbiter) (accessed Dec. 23, 2026).

[2] "Simula," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Simula](https://en.wikipedia.org/wiki/Simula) (accessed Dec. 23, 2026).

[3] "Kristen Nygaard," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Kristen_Nygaard](https://en.wikipedia.org/wiki/Kristen_Nygaard) (accessed Dec. 23, 2026).

[4] "Alan Kay," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Alan_Kay](https://en.wikipedia.org/wiki/Alan_Kay) (accessed Dec. 23, 2026).

[5] "Unified Modeling Language," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Unified_Modeling_Language](https://en.wikipedia.org/wiki/Unified_Modeling_Language) (accessed Dec. 23, 2026).

</div>
