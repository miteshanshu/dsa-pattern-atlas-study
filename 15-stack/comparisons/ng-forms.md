[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask the same question

## The three forms

- A scan from each position: read to the right until a greater value appears. No extra space, quadratic time on a falling array.
- A stack of positions: the waiters, in decreasing order of value, with the arriving position recorded as the answer of every waiter it beats. Linear time, space up to the length.
- A stack of values: the same pass with the values instead of the positions. Linear time, and it can report the value but not where it was.

The row compiles the first two. The third is what a reader often writes first, and it is enough for the rows that want a count rather than a position.

## On the lesson array

- The scan reads ten pairs on eight values, because it stops early at the positions that are answered quickly and reads to the end at the two that are not.
- The stack makes eight pushes and six pops, and reads each value once.
- A stack of values makes the same eight pushes and six pops and reports the values four, four, five, five, nine and six for the six answered positions, losing which position each one came from.

The stack is cheaper here and the scan is not wrong; the scan's ten reads are simply the first sign of the shape that makes it quadratic.

## What separates them

The scan's cost depends on the array's order, which is why it is quadratic in the worst case and linear in the best. The stack's cost does not depend on the order at all: one push and at most one pop per position, whatever the array looks like.

The two stacks differ only in what they remember. Positions are one integer each and answer every question; values are the same size and answer only the value. When the question is a count, as in both practice problems, values or counts are enough, and the code usually keeps counts rather than either.

## When each is the answer

- A short array, or an array that rises: the scan is fine and needs nothing extra.
- One pass over a large array: the stack of positions, unless only values are wanted.
- A count of rounds or of visible people: a stack that carries a count per waiter, which is the shape both practice solutions take.

![Diagram: Three ways to ask](../diagrams/ng-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["A scan from each position"]
 B --> C["A stack of waiting positions"]
 C --> D["The stack reads once"]
```

</details>

