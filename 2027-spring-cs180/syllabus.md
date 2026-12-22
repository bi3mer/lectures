# Syllabus

CS 180: Programming Fundamentals, Section 1, Spring 2027, Bentley University

## Course Information

|              |                                                              |
| ------------ | ------------------------------------------------------------ |
| Professor    | Colan Biemer                                                 |
| Email        | cbiemer@bentley.edu                                          |
| Office       | Smith 400C                                                   |
| Class        | Mondays, 6:30 to 9:10 PM, in person                          |
| Classroom    | TBA                                                          |
| Office hours | [Spring 2027 office hours](../office-hours/2027-spring.html) |

All dates are in the [schedule](schedule.html).

## About the Course

CS 180 is a 3-credit, programming-intensive course. The prerequisite is CS 100. Bentley describes the course this way:

> Students will develop basic programming and problem-solving skills through a variety of assignments that explore the use of fundamental control and data structures using the Java programming language. Students learn about the concepts of classes and objects without being exposed to the advanced principles of object orientation. Testing and debugging techniques, the development of sound programming logic, and the writing of well-structured code are also emphasized.

By the end of the course, you should be able to:

- Plan a solution as an algorithm, in pseudocode, before writing code
- Store and work with data using variables, arithmetic, and strings
- Make decisions with `if` and `switch`
- Repeat work with loops, and read and write files
- Break a program into methods
- Store many values in arrays and ArrayLists
- Write classes, and create objects from them
- Test a program, then find and fix its errors
- Write well-structured code that other people can read

## Materials

- **Computer:** bring a laptop to every class.
- **Software:** IntelliJ IDEA and Java 27, which are both free for students. Follow [Installing IntelliJ and Java](install-intellij.html) to set them up.
- **Textbook (optional):** [_Starting Out with Java: Control Structures through Objects_](https://www.pearson.com/en-us/subject-catalog/p/starting-out-with-java-control-structures-through-objects/P200000003368/9780137451524) by Tony Gaddis, ISBN 9780137451524.

## Grade Weights

<div class="centered">

| Work          | Share of grade |
| ------------- | -------------- |
| Final exam    | 30%            |
| Assignments   | 20%            |
| Midterm exam  | 20%            |
| Quizzes       | 20%            |
| Participation | 10%            |

</div>

## Assignment Submission

Assignments are submitted on Brightspace. Every assignment needs two things: your code, and a PDF about your AI use named `ai.pdf`.

- If you used AI, the PDF must contain all of your AI use, including full chats, searches, etc.
- If you did not use AI, the PDF must say, "I did not use AI for any part of this assignment."

Note that if you searched on Google and read or used the AI response, then you did use AI, and you need to document it.

Without the PDF, the assignment gets a zero. Once you submit the PDF, you will get your points back minus the [late penalty](#late-policy) for the days it was late, with a minimum penalty of 5%.

The PDF will be reviewed based on the course's [Academic Integrity and AI](#academic-integrity-and-ai) policy below.

## Late Policy

A late assignment loses 5% per day, for up to 7 days.

<div class="centered">

| Days late | Penalty | Highest possible grade |
| --------- | ------- | ---------------------- |
| 1         | 5%      | 95%                    |
| 2         | 10%     | 90%                    |
| 3         | 15%     | 85%                    |
| 4         | 20%     | 80%                    |
| 5         | 25%     | 75%                    |
| 6         | 30%     | 70%                    |
| 7         | 35%     | 65%                    |
| 8 or more | 100%    | 0%                     |

</div>

Anything not submitted by the day of the final exam gets an automatic zero.

The late policy is meant to be forgiving enough that you should not need an extension. Extensions are given only for serious problems outside your control, such as an illness or a funeral. If you need one, email me as soon as you can, before the assignment is due. Extensions are rarely given after the due date.

### Broken Computers

A broken computer is not a reason for an extension. Back up your work on [OneDrive](https://www.microsoft.com/en-us/microsoft-365/onedrive/online-cloud-storage), [Dropbox](https://www.dropbox.com/), or [Google Drive](https://drive.google.com/), so that if your computer breaks, you can pick up where you left off on one in the [library](https://library.bentley.edu/) or the [CIS Sandbox](https://cissandbox.bentley.edu/sandbox/).

To get your computer fixed, you can take it to [Bentley's repair service](https://www.bentley.edu/offices/it/computer-repair-services) at the Help Desk, on the lower level of the library. If you need a laptop for class in the meantime, the Help Desk may be able to lend you one. They may require a faculty sponsor. If they do, email me what they need from me, and I will take care of it.

## Quizzes

Quizzes are given in class with pen and paper, and no notes. Each quiz is designed to take 10 minutes, but everyone gets 30.

There are no makeups unless you have a [planned absence](#participation-and-attendance). Your two lowest scores are dropped.

## Exams

The midterm and final are on paper. You can bring one page of handwritten notes to each.

A makeup exam must be arranged at least one week before the exam for a valid reason. The only exception is an emergency, which requires proof.

## Participation and Attendance

Attendance is taken every class. Your participation grade is the percentage of classes you attended. You are allowed one unplanned absence, which does not lower your grade.

In addition, there are planned absences. A planned absence, such as a religious observance, does not count against your participation grade if you email me before class. Please email me earlier rather than later to avoid any problems. If there is a quiz that day, you can make it up or take a zero, which can be one of your two dropped scores.

Missing two or more consecutive weeks of class is grounds for [administrative withdrawal](https://catalog.bentley.edu/undergraduate/academic-policies-procedures/) from the course. Do not book travel during [final exam week](https://www.bentley.edu/offices/registrar/semesterdates).

## Academic Integrity and AI

You can discuss concepts and general approaches with classmates, but do not share code, look at another student's code, or write code together unless the assignment allows it. Similarly, you may use AI tools such as ChatGPT or Copilot to ask general questions about the Java concepts used in an assignment. You may NOT use AI to generate, rewrite, or debug your solution, and you may NOT use AI on a quiz or exam. The program you submit must be work you typed yourself, and you must be able to explain every line. You are fully responsible for the accuracy, integrity, and quality of all work you submit, regardless of whether you used AI tools.

You may NOT use methods, algorithms, or anything else that was not taught in class unless you document it in a comment. The comment must say what it is and where you learned it. For example, inheritance is not taught in this course, so using it needs a comment:

```java
class Animal {
    void eat() {
        System.out.println("Eating");
    }
}

// What it is: inheritance. "extends" gives Dog every method that Animal has,
// so a Dog can call eat() without writing it again.
//
// Where I learned it: I took a class on programming in high school which covered
// inheritance.
class Dog extends Animal {
    void bark() {
        System.out.println("Woof");
    }
}
```

If your work on an assignment, quiz, or exam appears to break a rule in this section, we will meet to discuss it. You will be asked to explain how the work was done and why it works. If you broke a rule or cannot show that the work is yours, it gets a zero, and I will submit an [Academic Integrity Incident Report](https://catalog.bentley.edu/undergraduate/academic-policies-procedures/academic-integrity/), as required by the Faculty Manual.

## Accommodations

If you have a disability that may require accommodations, contact [Student Accessibility Services](https://www.bentley.edu/offices/student-accessibility-services) within the first four weeks of the semester (781-891-2004, Jennison 336). They will give you an accommodation plan, and you need one each semester.

Send me your plan as soon as you have it, so we can work out the details together. For the midterm and final, contact me at least one week before the exam.

## Canceled Classes

If class is canceled, a video that covers what we missed will be posted to Brightspace. Any quiz planned for that day will be canceled, given in the next class, or given online on Brightspace.

## Getting Help

- **Me:** come to [office hours](../office-hours/2027-spring.html), or email me from your Bentley account with "CS 180" in the subject line. If you start to fall behind, reach out early.
- **[CIS Sandbox](https://cissandbox.bentley.edu/sandbox/):** student tutors who can go over concepts with you. Show them what you have tried, but do not ask them to do your homework.

This syllabus may change during the semester. Any change will be announced in class.

## Grading Scale

<div class="centered">

| Grade | Quality Points | Numerical Equivalent |
| ----- | -------------- | -------------------- |
| A     | 4.0            | 95 – 100             |
| A-    | 3.7            | 90 – 95              |
| B+    | 3.3            | 87 – 90              |
| B     | 3.0            | 83 – 87              |
| B-    | 2.7            | 80 – 83              |
| C+    | 2.3            | 77 – 80              |
| C     | 2.0            | 73 – 77              |
| C-    | 1.7            | 70 – 73              |
| D+    | 1.3            | 67 – 70              |
| D     | 1.0            | 63 – 67              |
| D-    | 0.7            | 60 – 63              |
| F     | 0              | < 60                 |

</div>

## The Fine Print

All courses offered at Bentley University reflect our institution's commitment to a set of core values and practices. The links below will take you to full explanations of our policies and procedures related to accommodations and equitable learning environments. As a student, you are expected to review and be familiar with each of these policies:

- [Bentley's honor code and academic integrity system](https://catalog.bentley.edu/undergraduate/academic-policies-procedures/academic-integrity/)
- [Equity and bias reporting forms and procedures](https://www.bentley.edu/equity-reporting)
- [Student disability accommodations](https://www.bentley.edu/offices/student-accessibility-services)
- [Religious observances](https://catalog.bentley.edu/undergraduate/academic-policies-procedures/#Religious_Observances_Policy)
- [Bentley's core values](https://www.bentley.edu/about/mission-and-values)
