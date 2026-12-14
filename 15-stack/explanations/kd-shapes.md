[Stack](../README.md) | [Repository root](../../README.md)

# The three digit shapes

## Why the shapes matter

The pass reads every digit once and pushes every digit once, whatever the number is, but the shape decides how many pops happen and where the budget goes.

## A rising number

One two three four five, with one removal.

- No pop during the pass, because no digit is larger than the one before it.
- The budget is spent at the end, so the last digit goes.
- The answer is one two three four, which is the number with its cheapest digit dropped.

## A falling number

Five four three two one, with two removals.

- Every arrival evicts, so the first two digits go and the budget is empty by the third.
- The rest are pushed untouched, because the budget is gone.
- The answer is three two one, which is the last three digits.

## Zeros in the middle

One zero two zero zero, with one removal.

- The one evicts nothing, the zero evicts the one, and the budget is spent at the second digit.
- The kept digits are zero two zero zero.
- The trim then removes the leading zero, so the answer is two zero zero.

## Everything removed

One zero, with two removals.

- The zero evicts the one, and the second removal comes off the end.
- Nothing is left, so the answer is the single digit zero, not an empty string.

## What the shapes share

Every digit is read once and pushed once in all four cases. The pops differ, and so does the place where the budget runs out: during the pass for a falling number, at the end for a rising one. The trimming is the only step that depends on where the zeros ended up rather than on the order of the digits.

![Diagram: Rising and falling](../diagrams/kd-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising keeps the prefix"]
 A --> B["Falling drops the prefix"]
 B --> C["Zeros go first"]
```

</details>

