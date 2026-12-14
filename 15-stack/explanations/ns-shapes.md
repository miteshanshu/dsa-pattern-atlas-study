[Stack](../README.md) | [Repository root](../../README.md)

# The shapes an array can take

## Why the shapes matter

The stack's cost is one push per position and at most one pop per position, and the shape of the array decides when the pops fall. Reading the shapes is how the linear claim becomes something you can see on a small array.

## A rising array

One, three, five, seven, nine. Nothing after a value is smaller than it, so nothing is answered and nothing is popped. The stack grows to five entries and every answer is none.

This is the worst case for space, and the case a direct scan handles worst: the scan reads every pair to the right and finds nothing, which is ten comparisons for five values.

## A falling array

Nine, seven, five, three, one. Every value answers the one before it at the moment it arrives, so the stack never holds more than one entry. The answers are the next position for every value but the last.

This is the worst case for a single step, four pops at once at the end, and still one pop per position over the pass.

## A run of equal values

Four, four, four. Equal values do not answer each other, so nothing is popped and every answer is none. An implementation that compares with greater than or equal pops the whole run at the first repeat and answers positions that should stay unanswered.

## A peak

Five, two, seven, four, three, eight, one, six is the lesson, and the position holding one answers three waiters at once. Three answers from a single arrival is the case worth noticing, because it shows that the pops are not one per arrival but one per waiter.

## What the shapes say together

- The pushes are always the length, whatever the shape.
- The pops are the positions that have a smaller value to their right.
- The waiters left are the pops subtracted from the length.
- The space is the largest number of waiters at once, which a rising array maximises and a falling array minimises.

![Diagram: Three shapes, three costs](../diagrams/ns-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising values never answer"]
 A --> B["Falling values answer at once"]
 B --> C["Equal values do not answer"]
```

</details>

