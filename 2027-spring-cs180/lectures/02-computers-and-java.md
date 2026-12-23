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
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# Intro to Computers and Java

Colan Biemer

---

# What Does a Computer Actually Run?

---

## Hardware

<div class="small-table">
<center>

| Part             | What it does                                                        |
| ---------------- | ------------------------------------------------------------------- |
| **Processor**    | runs instructions, one after another, billions per second           |
| **Memory** (RAM) | holds the running program and its data; it empties when power stops |
| **Storage**      | keeps files, such as `Main.java`, with the power off                |
| **Input/output** | brings data in (keyboard, mouse) and sends it out (screen, speaker) |

</center>
</div>

A program sits in storage until you run it. Then it is copied into memory, and the processor works through it.

---

## Machine Code

A processor runs only **machine code**: instructions stored as numbers. On an x86 processor, these five bytes mean "put 5 in register `eax`":

```text
B8 05 00 00 00
```

Each family of processors, such as x86 and ARM, has its own instruction set. Machine code for one family generally does not run on another [[1]](#23).

So how do you write one program for every computer?

---

## Predict: Power Cut

You type a paper for an hour without saving. The power goes out. What is lost?

<div class="choices">

**A.** Nothing

**B.** The paper

**C.** Every file

**D.** The program you typed in

</div>

---

## Answer: Power Cut

**B.** The paper was only in memory, which empties when the power stops. Saving copies it to storage, which keeps it.

Your variables live in memory too, so they are gone once the program ends.

---

# Where Did Java Come From?

---

## 1991: The Green Project

![bg right:35%](../images/james-gosling.jpg)

In June 1991, James Gosling, Mike Sheridan, and Patrick Naughton started a language project at Sun Microsystems [[2]](#23). Sun wanted software for the next generation of smart appliances [[3]](#23).

Gosling named the language **Oak**, after the oak tree outside his office [[2, 3]](#23). He created Java's original design, and wrote its first compiler and virtual machine [[4]](#23).

<span class="credit">Photo: James Gosling, by [Peter Campbell](https://commons.wikimedia.org/wiki/File:James_Gosling_2008.jpg), CC BY-SA 4.0</span>

---

## 1992: Star7

On September 3, 1992, the team showed what Oak could do: **Star7**, a handheld device with a graphical interface and a helper called Duke [[3]](#23).

The demo covered "the Green OS, the Oak language, the libraries, and the hardware" [[3]](#23).

---

## 1994: Oak Becomes Java

In 1994, a trademark search found that Oak Technology already used the name [[3]](#23). Frank Yellin, on the team, remembered:

> "The lawyers had told us that we couldn't use the name 'OAK'..." [[3]](#23)

The new name came from Java coffee, a coffee from Indonesia [[2]](#23).

---

## 1995: Write Once, Run Anywhere

Sun released Java in May 1995 [[2]](#23). One of its five design goals:

> "It must be architecture-neutral and portable." [[2]](#23)

Java 1.0 came out in 1996 and promised **write once, run anywhere**: compiled Java code runs on every computer that supports Java, without compiling again [[2]](#23). How?

---

# How Does Your Code Run?

---

## Compiling

A **compiler** is a program that translates code from one language into another. Java's compiler is [`javac`](https://docs.oracle.com/en/java/javase/27/docs/specs/man/javac.html).

<p class="caption">Console, compiling Main.java</p>

```text
$ javac Main.java
$ ls
Main.class  Main.java
```

`Main.class` holds **bytecode**: instructions for the JVM, not for any one processor [[5]](#23).

---

## The JVM

![w:820](../images/compile-and-run.svg)

The **Java Virtual Machine** (JVM) is a program that runs bytecode [[5]](#23). Each kind of computer gets its own JVM, so one `Main.class` runs on all of them. That answers [machine code](#4)'s question.

---

## Parts of a Java Program

```java
public class Main {
  static void main(String[] args) {
    // Print one line.
    System.out.println("Hello World!");
  }
}
```

<p class="caption">Console</p>

```text
Hello World!
```

Every program is a `class`, named the same as its file. It starts at `main`. [`System.out.println`](<https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/io/PrintStream.html#println(java.lang.String)>) prints a line, `;` ends each statement, and `//` starts a comment. IntelliJ's green arrow compiles and runs in one click.

---

## Predict: Print

```java
System.out.print("Ada");
System.out.println("Grace");
System.out.print("Alan");
```

What does it print?

<div class="choices">

**A.** `Ada Grace Alan`

**B.** `AdaGrace` then `Alan`

**C.** `Ada` then `GraceAlan`

**D.** Three lines

</div>

---

## Answer: Print

<p class="caption">Console</p>

```text
AdaGrace
Alan
```

**B.** `print` leaves the cursor at the end of the line. `println` ends the line after printing.

---

## Three Kinds of Errors

<div class="small-table">
<center>

| Error       | When          | Example                                   |
| ----------- | ------------- | ----------------------------------------- |
| **Syntax**  | compiling     | a missing `;`, so `javac` refuses         |
| **Runtime** | running       | dividing by 0 stops the program           |
| **Logic**   | after running | the program runs, but the answer is wrong |

</center>
</div>

<p class="caption">Console, compiling Hello World without its <code>;</code></p>

```text
Main.java:4: error: ';' expected
    System.out.println("Hello World!")
                                      ^
```

---

## Predict: Which Error?

```java
int total = 10;
int count = 0;
System.out.println(total / count);
```

What kind of error is this?

<div class="choices">

**A.** Syntax

**B.** Runtime

**C.** Logic

**D.** None

</div>

---

## Answer: Which Error?

<p class="caption">Console</p>

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at Main.main(Main.java:5)
```

**B.** It compiles, then stops when it divides by 0. A [guard](01-algorithms-and-patterns.html#37) checks `count > 0` first.

---

## JShell

**JShell** runs one line of Java at a time, with no class and no `main`. IntelliJ no longer bundles it: install the **JShell** plugin from **Settings > Plugins**, then open **Tools > JShell Console**.

<p class="caption">JShell, typing three lines</p>

```text
jshell> 7 / 2
$1 ==> 3
jshell> 7.0 / 2
$2 ==> 3.5
jshell> "Ada".length()
$3 ==> 3
```

Why is `7 / 2` equal to 3?

---

## Next Up: Java Fundamentals

[Java Fundamentals](03-java-fundamentals.html)

---

## References

<div class="references">

[1] "Machine code," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Machine_code](https://en.wikipedia.org/wiki/Machine_code) (accessed Dec. 23, 2026).

[2] "Java (programming language)," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Java_(programming_language)](<https://en.wikipedia.org/wiki/Java_(programming_language)>) (accessed Dec. 23, 2026).

[3] "Oak (programming language)," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Oak_(programming_language)](<https://en.wikipedia.org/wiki/Oak_(programming_language)>) (accessed Dec. 23, 2026).

[4] "James Gosling," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/James_Gosling](https://en.wikipedia.org/wiki/James_Gosling) (accessed Dec. 23, 2026).

[5] "Java virtual machine," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Java_virtual_machine](https://en.wikipedia.org/wiki/Java_virtual_machine) (accessed Dec. 23, 2026).

</div>
