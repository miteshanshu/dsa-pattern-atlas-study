[Stack](../README.md) | [Repository root](../../README.md)

# Two ways to convert, and where each fits

## The forms

- One stack pass over the characters, with the precedence rule deciding every pop, which is the classic conversion.
- A recursive descent that parses a tighter part of the expression before returning, and writes each operator when its own level finishes.
- A third route that is worth naming and rejecting: evaluate the infix directly with two stacks, one of values and one of operators, and print the operators as they are applied.

## On the lesson

- The stack pass reads five characters, makes two pushes and two pops, and keeps an explicit stack of at most two operators.
- The recursive descent reads the same five characters and keeps no explicit stack, because each level of the recursion is a level of precedence.
- The two-stack evaluation reads the same five and gives a value rather than a string, so it answers a different question unless the output is rebuilt.

## What separates them

The stack pass keeps the precedence table in one comparison inside the loop, which makes the whole rule visible in a few lines and makes the counts easy to state. The recursive descent keeps the precedence in the shape of the code: a function per level, each one calling the tighter level first, so there is no table to read and no stack to reason about.

The cost is that the recursion is as deep as the nesting of the brackets, and a long chain of brackets can exhaust the call stack where the explicit stack would not.

## When each is the answer

- The stack pass when the input is a flat string and the precedence table is small, which is the interview default.
- The recursive descent when the grammar has several levels and the code should read like the grammar.
- The two-stack evaluation when the answer is a number rather than a string, which is the calculator questions.
- A real parser when the grammar has alternatives, functions or types, where neither of these routes is enough.

![Diagram: Two routes, one order](../diagrams/pf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One stack pass"]
 A --> B["Recursive descent"]
 B --> C["Both give one order"]
```

</details>

