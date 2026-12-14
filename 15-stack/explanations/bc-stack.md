[Stack](../README.md) | [Repository root](../../README.md)

# The stack route, and why it agrees

## The same pass, keeping the openers

The stack route runs the matching pass from the last row and reads the count off its two failure points instead of stopping at the first one.

- A closer that arrives with an empty stack is a dip. The stack route adds one to the before count and carries on, which is the same reset the counter makes.
- At the end, the size of the stack is the number of openers left, and that is the after count.

Nothing else changes. Openers are pushed with their index, a closer pops the top, and the answer is the before count plus the size at the end.

## Why the two routes cannot disagree

Both routes maintain the same quantity: the openers read and not yet closed, once every closer with no opener has been paid for. The counter keeps it as a number, the stack keeps it as its size, and each character changes it the same way. The one difference is that the stack remembers which openers are waiting, and this row never asks which.

That is the sense in which the row is one technique with two records. The tests compare the two records on every lesson string and on three hundred random strings.

## What the stack pays for what it does not use

The stack costs one entry per open opener at its deepest, so its space is the depth rather than a constant. On the lesson strings that is at most two entries. The counter is cheaper and the stack is more general: with three bracket types the stack is still right and the counter is not.

The row compiles the stack version anyway, because the technique label names both and because the agreement between them is the claim the row makes.

![Diagram: Openers wait on a stack](../diagrams/bc-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Openers wait on a stack"]
 A --> B["A closer pops the top"]
 B --> C["An empty stack records a need"]
 C --> D["What is left needs closers"]
```

</details>

## Which to reach for

Reach for the counter when the string has one type and the answer is a number. Reach for the stack when the string has several types, when the openers have to be told apart, or when the same pass also has to report where the failures are.

The next rows of the chapter use the stack for a third reason: the values on it are candidates that a later value may take, which is the monotonic rule.
