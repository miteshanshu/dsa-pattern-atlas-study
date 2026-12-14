[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Counting by Clearing

## The step that removes one one

One less than a value turns its lowest set bit into zeros and everything below it into ones. The and of the value with one less than itself therefore keeps every bit above the lowest set bit and clears the lowest set bit, so the value loses exactly one one. Repeating that until the value is empty counts the ones in one step each.

## Why it works

- Subtracting one borrows from the lowest set bit, which turns it to zero and fills everything below it with ones.
- The and with the original value keeps the bits above that position and clears everything at and below it.
- So each step removes exactly one one, whatever the value looks like.
- The loop ends when the value is empty, which is when no one is left to remove.

## What it costs and when to use it

- One step per set bit, so a value with three ones costs three steps however high they sit.
- A value with one high bit costs one step where the shift count costs thirty-one.
- A value of all ones costs as many steps as the shift count, because every position is a one.
- The row keeps it as the count to reach for when the value is sparse.

## What the numbers say

- Thirteen is `01101`, so the first step clears bit zero and leaves `01100`, the second clears bit two and leaves `01000`, and the third clears bit three and leaves nothing.
- Thirty-one is `11111` and takes five steps, one per one.
- A single bit at position thirty takes one step.

## Where it goes wrong

- Writing the subtraction as a negation of the value, which is a different number.
- Clearing the highest set bit instead of the lowest, which changes how many ones are counted.
- Looping while the value is not zero but never clearing, which never ends.
- Reporting the steps as the width when they are the number of ones.

![Diagram: clear the lowest one, one step per one](../diagrams/ct-clearing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Clear the lowest set bit"]
 A --> B["One step per one"]
 B --> C["Stop when the value is empty"]
```

</details>
