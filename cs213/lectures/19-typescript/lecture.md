---
marp: true
theme: lecture
paginate: true
---

<style>
.caption { font-size: 20px; color: var(--secondary); }
/* Photo credits, small and out of the way. */
.credit { font-size: 0.5em; }
</style>

# What Is TypeScript?

Colan Biemer

---

## Find the Bug

```js
const player = { name: "Ana", points: 600 };

player.points = player.point + 10;
console.log(player.points);
```

What does the program above print?

---

## Answer: Find the Bug

```js
const player = { name: "Ana", points: 600 };

player.points = player.point + 10;
console.log(player.points);
```

<p class="caption">Console</p>

```text
NaN
```

The object (`player`) has no `point`, so JavaScript [gives `undefined`](../10-js-objects-loops/lecture.html#5), and `undefined + 10` is `NaN`.

---

## TypeScript

![bg right:35%](examples/images/anders-hejlsberg.jpg)

- **TypeScript** is JavaScript, plus types that are checked before the program runs.
- Microsoft released it in 2012 for teams building large programs in JavaScript.
- Anders Hejlsberg led it. He also designed [C#](https://learn.microsoft.com/en-us/dotnet/csharp/).

<span class="credit">Photo: Anders Hejlsberg in 2008, by [DBegley](https://commons.wikimedia.org/wiki/File:Anders_Hejlsberg.jpg), CC BY 2.0</span>

---

## JavaScript Is Inside

![w:960](examples/diagrams/superset.svg)

Everything we learned this semester is also TypeScript. A language that contains all of another one is called a **superset**.

---

## Labeling a Variable

A colon after a name gives its type. This label is called a **type annotation**.

```ts
let age: number = 20;

age = "twenty";
```

<p class="caption">Editor, under "twenty"</p>

```text
Type 'string' is not assignable to type 'number'.
```

---

## Labeling a Function

Each parameter gets a type, and so does the value the function returns.

```ts
function addPoints(points: number, bonus: number): number {
  return points + bonus;
}

addPoints("600", 10);
addPoints(600);
```

<p class="caption">Editor</p>

```text
Argument of type 'string' is not assignable to parameter of type 'number'.
Expected 2 arguments, but got 1.
```

---

## The Typo, Caught

The [same bug](lecture.html#2), in TypeScript:

```ts
const player = { name: "Ana", points: 600 };
player.points = player.point + 10;
```

<p class="caption">Editor, under "point"</p>

```text
Property 'point' does not exist on type '{ name: string; points: number; }'.
Did you mean 'points'?
```

---

# Can a Browser Run TypeScript?

---

## Running It in a Browser

```html
<script>
  let age: number = 20;
</script>
```

<p class="caption">Console, in Chrome</p>

```text
Uncaught SyntaxError: Unexpected token ':'
```

Types are not part of JavaScript, so the browser stops at `: number`.

---

# Why Build on Top of JavaScript?

---

## Browsers Run JavaScript

Chrome, Firefox, and Safari all run JavaScript.<sup>1</sup> A new language would need every browser to add it.

Google tried with **Dart** in 2011, then gave up on putting it in Chrome.<sup>2</sup>

<div class="footnote">1. Since 2017 they also run <a href="https://en.wikipedia.org/wiki/WebAssembly">WebAssembly</a>, a compact format that other languages compile to. A page still needs JavaScript to load it and to change the page.<br>2. Google planned to build <a href="https://en.wikipedia.org/wiki/Dart_(programming_language)">Dart</a> into Chrome, and dropped the plan in 2015. Dart now compiles to JavaScript.</div>

---

# How Does TypeScript Run on a Web Page?

---

## TypeScript Is Compiled to JavaScript

![w:1120](examples/diagrams/compiler.svg)

A **compiler** is a program that turns one language into another. TypeScript's compiler checks the types, then removes them, leaving valid JavaScript.

---

## Before and After

<p class="caption">What we write: addPoints.ts</p>

```ts
function addPoints(points: number, bonus: number): number {
  return points + bonus;
}
```

<p class="caption">What the browser gets: addPoints.js</p>

```js
function addPoints(points, bonus) {
  return points + bonus;
}
```

---

## The Types Are Gone When It Runs

TypeScript checks **our code** before it runs. It cannot check **data** that arrives at runtime.

For example, if a server sends points as the text "600", adding 1 still glues them into "6001". We still need [form validation](../16-js-form-validation/lecture.html#3) and checks on the server.

---

# Why Use TypeScript over JavaScript?

---

## Mistakes Found Sooner

<center>

| Who finds it | When           | What it costs                       |
| ------------ | -------------- | ----------------------------------- |
| us           | while typing   | two seconds                         |
| us           | when we try it | a few minutes                       |
| a teammate   | next week      | an hour, and a message to us        |
| a user       | next year      | maybe they leave, and never say why |

</center>

TypeScript moves many mistakes to the top row.

---

## The Editor Knows More

Once the editor<sup>1</sup> knows the type of everything, it can:

- **suggest**: type a dot after `player`, and it lists `name` and `points`
- **rename**: change `points` to `score` everywhere, and nothing else with the same name
- **explain**: the types say what a function needs, and unlike a comment, they get checked

<div class="footnote">1. Editors get these features from a <a href="https://microsoft.github.io/language-server-protocol/overviews/lsp/overview/">language server</a>, a program that understands one language. The <a href="https://microsoft.github.io/language-server-protocol/">Language Server Protocol (LSP)</a> is the shared way editors talk to language servers, so one server works in many editors.</div>

---

## No Need to Start Over

A team with a million lines of JavaScript cannot stop for a year to add types.

Because JavaScript is already TypeScript, they can move **one file at a time**, and the rest keeps working. TypeScript works out many types from the values, so they do not have to label everything.

---

# What Are the Downsides?

---

## Downsides

- **A build step**: the code must be compiled before it runs. Our pages this semester had none.
- **More to write**: every label is extra typing, and extra reading.
- **Arguing with the checker**: sometimes our code is right, and the checker still says no.
- **Hard-to-read types**: the types for complicated code can be harder to read than the code.<sup>1</sup>

In 2023, the Svelte team [stopped writing their own code in TypeScript](https://devclass.com/2023/05/11/typescript-is-not-worth-it-for-developing-libraries-says-svelte-author-as-team-switches-to-javascript-and-jsdoc/), moving the types into comments, to skip the build step.

<div class="footnote">1. These are not the only costs. Eric Elliott's <a href="https://medium.com/javascript-scene/the-typescript-tax-132ff4cb175b">"The TypeScript Tax"</a> (2019) covers more of them, in more detail.</div>

---

# Is It Worth It?

---

## Who Uses It?

In August 2025, more people on GitHub contributed TypeScript code than code in any other language, which made it the [most used language on GitHub](https://github.blog/news-insights/octoverse/octoverse-a-new-developer-joins-github-every-second-as-ai-leads-typescript-to-1/). It passed both Python and JavaScript.

---

# The End
