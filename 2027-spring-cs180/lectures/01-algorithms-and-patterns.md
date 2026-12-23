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
/* Longer pseudocode, so it fits on one slide. */
.small-code pre { font-size: 0.8em; }
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# Algorithms and Patterns

Colan Biemer

---

## Course Info

- [Syllabus](../syllabus.html)
- [Schedule](../schedule.html)
- [Office hours](../../office-hours/2027-spring.html)
- [Installing IntelliJ and Java](../install-intellij.html)

---

# What Is an Algorithm?

---

## Algorithm

An **algorithm** is a finite list of exact steps that solves a problem.

Long division from grade school is one: the same steps work for any two numbers, and they always end with an answer.

---

## Around 825: Al-Khwarizmi

![bg right:35%](../images/al-khwarizmi-stamp.png)

Muhammad ibn Musa al-Khwarizmi was a mathematician at the House of Wisdom in Baghdad [[1]](#43).

Around 825, he wrote a book on doing arithmetic with Indian numerals, the digits 0 to 9 we use now. Its Latin translation was called _Liber Algoritmi de numero Indorum_, and "Algoritmi" was his name in Latin. That is where **algorithm** comes from [[2]](#43).

His other famous book, _Al-Jabr_, gave us the word **algebra** [[1]](#43).

<span class="credit">Stamp: USSR, 1983, public domain ([Commons](<https://commons.wikimedia.org/wiki/File:1983_CPA_5426_(1).png>)). The face is imagined.</span>

---

## Around 300 BC: Euclid's Algorithm

![bg right:40%](../images/euclid-papyrus.jpg)

Euclid's _Elements_ describes a way to find the **greatest common divisor** (GCD) of two numbers: the largest number that divides both with no remainder [[3]](#43).

It is one of the oldest algorithms still in common use [[3]](#43).

<span class="credit">Papyrus: P. Oxy. I 29, a fragment of Euclid's _Elements_, [University of Pennsylvania](https://commons.wikimedia.org/wiki/File:P._Oxy._I_29.jpg), public domain</span>

---

## Euclid's Steps

1. Divide the larger number by the smaller one.
2. If the remainder is 0, the smaller number is the GCD.
3. Otherwise, the smaller number becomes the larger, the remainder becomes the smaller, and go back to step 1.

<p class="caption">Steps, for 48 and 18</p>

```text
48 / 18 = 2 remainder 12
18 / 12 = 1 remainder 6
12 /  6 = 2 remainder 0   -> the GCD is 6
```

---

## 1843: Note G

![bg right:35%](../images/ada-lovelace.jpg)

Charles Babbage designed the **Analytical Engine**, a mechanical computer. In 1843, Ada Lovelace published notes on it, labeled A to G [[4]](#43).

Note G gave the steps for the engine to compute the Bernoulli numbers, a sequence from math. It is often called the first algorithm written for a computer. The engine was never built, so the steps never ran in her lifetime [[4]](#43).

<span class="credit">Portrait: Ada Lovelace around 1840, possibly by [Alfred Edward Chalon](https://commons.wikimedia.org/wiki/File:Ada_Lovelace_portrait.jpg), public domain</span>

---

## Note G's Table

<center>

![h:430](../images/note-g.jpg)

</center>

Each row is one step: which operation the engine does, on which stored numbers, and where the result goes [[4]](#43).

<span class="credit">Table: from Lovelace's notes, 1843, [Commons](https://commons.wikimedia.org/wiki/File:Diagram_for_the_computation_of_Bernoulli_numbers.jpg), public domain</span>

---

## What Makes Steps an Algorithm?

In 1968, Donald Knuth listed five properties of an algorithm [[5, 6]](#43):

- **Finiteness:** it always ends after a finite number of steps.
- **Definiteness:** each step is exact, with only one meaning.
- **Input:** it starts from values given before it begins.
- **Output:** it produces results that relate to the inputs in a set way.
- **Effectiveness:** each step is simple enough to do exactly, by hand if needed.

---

## Predict: Shampoo

The back of a shampoo bottle:

```text
1. Lather.
2. Rinse.
3. Repeat.
```

Which property does it break?

<div class="choices">

**A.** Input

**B.** Finiteness

**C.** Output

**D.** Effectiveness

</div>

---

## Answer: Shampoo

**B.** Nothing says when to stop, so step 3 sends you back to step 1 forever.

A computer follows the steps exactly as written, so it would never stop. "Repeat once" fixes it.

---

# How Do You Draw an Algorithm?

---

## 1921: Process Charts

![bg right:35%](../images/lillian-gilbreth.jpg)

Frank and Lillian Gilbreth studied how people work, to find the fewest motions for each job. In 1921, they showed the American Society of Mechanical Engineers how to draw a process as a chart of steps [[7]](#43).

Lillian Gilbreth was a psychologist and industrial engineer. In 1965, she became the first woman elected to the National Academy of Engineering [[8]](#44).

<span class="credit">Photo: Lillian Gilbreth in 1921, [Commons](https://commons.wikimedia.org/wiki/File:Lillian_Moller_Gilbreth,_1921.jpg), public domain in the US</span>

---

## 1947: Flow Diagrams for Programs

In 1947, Herman Goldstine and John von Neumann used flow diagrams to plan programs for an electronic computer before writing them [[7]](#43), [[9]](#44).

In the 1960s, ANSI (the American National Standards Institute) set standard flowchart symbols. The current standard, ISO 5807, dates from 1985 [[7]](#43).

A **flowchart** is a drawing of an algorithm: each step is a shape, and arrows show the order.

---

## Flowchart Symbols

<center>

![w:1000](../images/flowchart-symbols.svg)

</center>

A decision has one arrow out for each answer, labeled Yes or No.

---

## Example: Largest of Two

<center>

![h:480](../images/flowchart-largest.svg)

</center>

---

## Pseudocode

**Pseudocode** writes an algorithm's steps in plain words, with a few rules borrowed from programming languages. It has no standard form [[10]](#44); this course uses these keywords.

<div class="small-table">

| Keyword                          | Meaning                                    |
| -------------------------------- | ------------------------------------------ |
| `BEGIN` / `END`                  | Where the steps start and stop             |
| `PROMPT user for x`              | Ask the user for a value, and name it `x`  |
| `SET x = ...`                    | Store a value under the name `x`           |
| `DISPLAY ...`                    | Show something to the user                 |
| `IF ... THEN` / `ELSE` / `ENDIF` | Run steps only when a condition is true    |
| `WHILE ... DO` / `ENDWHILE`      | Repeat steps while a condition is true     |
| `FOR EACH x IN list` / `ENDFOR`  | Repeat steps once for each value in a list |
| `FOR i = 1 TO n` / `ENDFOR`      | Count from 1 to `n`, with `n` included     |

</div>

Inside a condition, `=` asks whether two values are equal, and `!=` asks whether they differ.

---

## Largest of Two in Pseudocode

```text
BEGIN
    PROMPT user for num1
    PROMPT user for num2
    IF num1 > num2 THEN
        SET max = num1
    ELSE
        SET max = num2
    ENDIF
    DISPLAY "The maximum is " + max
END
```

It is the [flowchart](#17) again, one shape per line.

---

# Where Do Patterns Come From?

---

## 1973: Chess Masters

In 1973, William Chase and Herbert Simon at Carnegie Mellon showed chess boards for 5 seconds to a master, a strong club player, and a beginner. Then each player rebuilt the board from memory [[11]](#44).

<div class="small-table">

| Pieces right, real game board | Master | Club player | Beginner |
| ----------------------------- | ------ | ----------- | -------- |
| After 5 seconds               | ~16    | ~8          | ~4       |

</div>

On boards with the pieces placed at random, all three did worse than the beginner on a real game. The master's memory was no better; he saw **chunks**: groups of pieces he had seen many times before [[11]](#44).

---

## 1977: A Pattern Language

Christopher Alexander, an architect, and his coauthors published _A Pattern Language_: 253 patterns for building towns and houses. Each one states a problem that comes up again and again, and the solution to it [[12]](#44).

A **pattern** is a named solution to a problem that keeps coming up.

---

## 1982: The Rainfall Problem

At the end of a first programming course, Elliot Soloway's group gave students this problem [[13]](#44):

```text
Read daily rainfall amounts until the number 99999 appears.
Display the average of the amounts before 99999.
```

Of 31 students, 23 turned in an answer, and 9 were correct [[13]](#44), [[14]](#45). In 1983, 8 of 58 students (14%) solved it [[13]](#44), [[15]](#45).

---

## 1986: Plans

Soloway studied programs in terms of **plans**: stored solutions to small goals that come up all the time, like keeping a running total [[13]](#44), [[16]](#45).

Experts have many plans, and they combine them. Beginners have few, so they build every piece from scratch [[13]](#44).

Rainfall is six goals combined: stop at 99999, skip bad amounts, add up the amounts, count them, never divide by zero, and average [[13]](#44).

---

## 1994: Design Patterns

In 1987, Kent Beck and Ward Cunningham tried Alexander's idea on programming [[17]](#45).

In 1994, Erich Gamma, Richard Helm, Ralph Johnson, and John Vlissides, the "Gang of Four," published _Design Patterns_: 23 patterns for organizing large programs [[17, 18]](#45).

Programmers still use their names, but those patterns are for big programs. Beginners need smaller ones.

---

## Roles of Variables

Jorma Sajaniemi sorted the variables in beginners' programs by the job each one does. Ten roles cover 99% of them [[19]](#45). A few:

<div class="small-table">

| Role               | Job                                   |
| ------------------ | ------------------------------------- |
| Gatherer           | Collects values, like a running total |
| Most-wanted holder | Keeps the best value seen so far      |
| One-way flag       | Changes once, and never changes back  |
| Temporary          | Holds a value for a moment            |

</div>

---

## 2015: Rainfall Again

Otto Seppälä and four colleagues gave Rainfall to first-year students at three schools. In all three, about half or more solved it fully [[13]](#44).

Most of the bugs came from not handling invalid or missing input, like no amounts before 99999 [[13]](#44).

Which patterns would have caught them?

---

# Which Patterns Show Up Everywhere?

---

## Counter

```text
SET scores = [95, 72, 90, 88]
SET count = 0
FOR EACH score IN scores
    IF score >= 90 THEN
        SET count = count + 1
    ENDIF
ENDFOR
DISPLAY count
```

<p class="caption">Console</p>

```text
2
```

A **counter** starts at 0 and adds 1 each time something happens.

---

## Running Total

```text
SET scores = [95, 72, 90, 88]
SET total = 0
FOR EACH score IN scores
    SET total = total + score
ENDFOR
DISPLAY total
```

<p class="caption">Console</p>

```text
345
```

A **running total** starts at 0 and adds each value. It is Sajaniemi's [gatherer](#26).

---

## Predict: Best So Far

```text
SET temps = [-5, -2, -9]
SET best = 0
FOR EACH t IN temps
    IF t > best THEN
        SET best = t
    ENDIF
ENDFOR
DISPLAY best
```

What does it display?

<div class="choices">

**A.** `-2`

**B.** `0`

**C.** `-9`

**D.** `-5`

</div>

---

## Answer: Best So Far

<p class="caption">Console</p>

```text
0
```

**B.** No temperature is above 0, so `best` never changes. Start `best` at the first value instead, `SET best = first value in temps`, and it displays `-2`.

The **best so far** pattern keeps the best value seen, and checks each new value against it. It is Sajaniemi's [most-wanted holder](#26).

---

## Predict: Found It

```text
SET names = ["Ada", "Grace", "Linus"]
SET found = false
FOR EACH name IN names
    IF name = "Grace" THEN
        SET found = true
    ELSE
        SET found = false
    ENDIF
ENDFOR
DISPLAY found
```

What does it display?

<div class="choices">

**A.** `true`

**B.** `false`

**C.** `Grace`

**D.** Nothing

</div>

---

## Answer: Found It

<p class="caption">Console</p>

```text
false
```

**B.** `found` becomes `true` at Grace, but Linus comes next, and the `ELSE` sets it back to `false`. Delete the `ELSE`, and it displays `true`.

A **found it** flag starts `false`, and turns `true` once a match shows up. It is Sajaniemi's [one-way flag](#26): it never changes back.

---

## Temporary

```text
SET a = 5
SET b = 9
SET temp = a
SET a = b
SET b = temp
DISPLAY a + " " + b
```

<p class="caption">Console</p>

```text
9 5
```

A **temporary** holds a value for a moment, so it is not lost. Without `temp`, `SET a = b` loses the 5, and both end up 9. [Euclid's steps](#7) swap the numbers this way each round.

---

## Sentinel

```text
PROMPT user for value
WHILE value != 99999 DO
    DISPLAY "Got " + value
    PROMPT user for value
ENDWHILE
```

<p class="caption">Console, typing 4, 7, and 99999</p>

```text
Got 4
Got 7
```

A **sentinel** is a special value that means "stop." It asks before the loop and again at the end of each round, so 99999 is never treated as data.

---

## Guard

```text
IF count > 0 THEN
    DISPLAY total / count
ELSE
    DISPLAY "No data"
ENDIF
```

A **guard** checks before a step that can fail. Dividing by 0 has no answer, and missing input like this caused most of the [2015 bugs](#27).

---

## Problem: Name the Patterns

<div class="small-code">

```text
BEGIN
    PROMPT user for goal
    PROMPT user for days
    SET total = 0
    FOR day = 1 TO days
        PROMPT user for steps
        SET total = total + steps
    ENDFOR
    SET average = total / days
    DISPLAY "Average steps: " + average
    IF average >= goal THEN
        DISPLAY "Goal met"
    ELSE
        DISPLAY "Goal not met"
    ENDIF
END
```

</div>

Which patterns does this step tracker use, and which one is missing?

---

## Solution: Name the Patterns

- **Running total:** `total` adds each day's steps.
- **Counter:** `FOR day = 1 TO days` counts the days for you.
- **Missing, a guard:** if the user types 0 days, `total / days` divides by 0.

<p class="caption">Editor, the guard around the average</p>

```text
IF days > 0 THEN
    SET average = total / days
    ...
ELSE
    DISPLAY "No days tracked"
ENDIF
```

---

## Problem: Rainfall

Write [the Rainfall problem](#23) in pseudocode: read amounts until 99999, then display their average. If the first amount is 99999, display `No data`.

<p class="caption">Console, typing 4, 2, 6, and 99999</p>

```text
Average: 4
```

<p class="caption">Console, typing 99999</p>

```text
No data
```

---

## Solution: Rainfall

<div class="small-code">

```text
BEGIN
    SET total = 0
    SET count = 0
    PROMPT user for amount
    WHILE amount != 99999 DO
        SET total = total + amount
        SET count = count + 1
        PROMPT user for amount
    ENDWHILE
    IF count > 0 THEN
        DISPLAY "Average: " + total / count
    ELSE
        DISPLAY "No data"
    ENDIF
END
```

</div>

Four patterns: a sentinel, a running total, a counter, and a guard.

---

## Next Up: Intro to Computers and Java

[Intro to Computers and Java](02-computers-and-java.html)

---

## References

<div class="references">

[1] "Al-Khwarizmi," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Al-Khwarizmi](https://en.wikipedia.org/wiki/Al-Khwarizmi) (accessed Dec. 22, 2026).

[2] "Algorithm," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Algorithm](https://en.wikipedia.org/wiki/Algorithm) (accessed Dec. 22, 2026).

[3] "Euclidean algorithm," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Euclidean_algorithm](https://en.wikipedia.org/wiki/Euclidean_algorithm) (accessed Dec. 22, 2026).

[4] "Note G," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Note_G](https://en.wikipedia.org/wiki/Note_G) (accessed Dec. 22, 2026).

[5] D. E. Knuth, _The Art of Computer Programming, Vol. 1: Fundamental Algorithms_. Reading, MA, USA: Addison-Wesley, 1968.

[6] "Algorithm characterizations," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Algorithm_characterizations](https://en.wikipedia.org/wiki/Algorithm_characterizations) (accessed Dec. 22, 2026).

[7] "Flowchart," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Flowchart](https://en.wikipedia.org/wiki/Flowchart) (accessed Dec. 22, 2026).

</div>

---

## References (cont.)

<div class="references">

[8] "Lillian Moller Gilbreth," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Lillian_Moller_Gilbreth](https://en.wikipedia.org/wiki/Lillian_Moller_Gilbreth) (accessed Dec. 22, 2026).

[9] H. H. Goldstine and J. von Neumann, "Planning and coding of problems for an electronic computing instrument," Part II, Vol. 1, unpublished report, 1947.

[10] "Pseudocode," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Pseudocode](https://en.wikipedia.org/wiki/Pseudocode) (accessed Dec. 22, 2026).

[11] W. G. Chase and H. A. Simon, "Perception in chess," _Cogn. Psychol._, vol. 4, no. 1, pp. 55–81, 1973, doi: [10.1016/0010-0285(73)90004-2](<https://doi.org/10.1016/0010-0285(73)90004-2>).

[12] "A Pattern Language," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/A_Pattern_Language](https://en.wikipedia.org/wiki/A_Pattern_Language) (accessed Dec. 22, 2026).

[13] O. Seppälä, P. Ihantola, E. Isohanni, J. Sorva, and A. Vihavainen, "Do we know how difficult the Rainfall Problem is?," in _Proc. 15th Koli Calling Int. Conf. Comput. Educ. Res._, Koli, Finland, 2015, pp. 87–96, doi: [10.1145/2828959.2828963](https://doi.org/10.1145/2828959.2828963).

</div>

---

## References (cont.)

<div class="references">

[14] E. Soloway, K. Ehrlich, J. G. Bonar, and J. Greenspan, "What do novices know about programming?," in _Directions in Human–Computer Interactions_, vol. 6, A. Badre and B. Shneiderman, Eds. Norwood, NJ, USA: Ablex, 1982, pp. 27–54.

[15] E. Soloway, J. G. Bonar, and K. Ehrlich, "Cognitive strategies and looping constructs: An empirical study," _Commun. ACM_, vol. 26, no. 11, pp. 853–860, 1983, doi: [10.1145/182.358436](https://doi.org/10.1145/182.358436).

[16] E. Soloway, "Learning to program = learning to construct mechanisms and explanations," _Commun. ACM_, vol. 29, no. 9, pp. 850–858, 1986, doi: [10.1145/6592.6594](https://doi.org/10.1145/6592.6594).

[17] "Software design pattern," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Software_design_pattern](https://en.wikipedia.org/wiki/Software_design_pattern) (accessed Dec. 22, 2026).

[18] "Design Patterns," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Design_Patterns](https://en.wikipedia.org/wiki/Design_Patterns) (accessed Dec. 22, 2026).

[19] J. Sajaniemi, "Why roles?," Roles of Variables Home Page, 2005. [Online]. Available: [http://saja.kapsi.fi/var_roles/why_roles.html](http://saja.kapsi.fi/var_roles/why_roles.html) (accessed Dec. 22, 2026).

</div>
