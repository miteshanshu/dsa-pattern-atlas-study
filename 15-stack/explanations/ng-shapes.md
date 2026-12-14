[Stack](../README.md) | [Repository root](../../README.md)

# The shapes an array can take

## Why the shapes matter

The stack's cost is one push per position and at most one pop per position, and the shape of the array decides when the pops happen. Reading the shapes is how the linear claim stops being a formula and becomes something you can see.

## A falling array

Nine, seven, five, three, one. Nothing is greater than the value before it, so nothing is ever answered and nothing is popped. The stack grows to five entries and the answers are all none.

This is the worst case for space and the cheapest case for work, and it is the case a direct scan handles worst: the scan reads every pair to the right and finds nothing, which is ten comparisons for five values.

## A rising array

One, three, five, seven, nine. Every value answers the one before it at the moment it arrives, so the stack never holds more than one entry. The answers are the next position for every value but the last.

This is the worst case for a single step, four pops at once at the end of the array, and it is still one pop per position over the pass.

## A run of equal values

Four, four, four, four. The question asks for a value strictly greater, so equal values do not answer each other. Nothing is popped, the stack grows to four entries, and every answer is none.

An implementation that compares with greater than or equal pops the whole run at the first repeat and answers positions that should stay unanswered. That is the mistake the tests check.

## A valley

Three, one, four. Three waits, one waits on top, and four answers both in one step. The two answers are the same position, which is why the answer is a position rather than a value: two positions can share one answer, and a value alone could not say which of them it answered.

## What the shapes say together

- The pushes are always the length, whatever the shape.
- The pops are the number of positions that have a greater value to their right.
- The positions left waiting are the pops subtracted from the length, which is the count of positions with no greater value after them.
- The space is the largest number of waiters at once, which a falling array maximises and a rising array minimises.

![Diagram: Three shapes, three costs](../diagrams/ng-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Falling values never answer"]
 A --> B["Rising values answer at once"]
 B --> C["Equal values do not answer"]
```

</details>

