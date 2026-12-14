[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Folding the indices against the array

## What the fold does

Start at zero. Fold every index from zero up to the length, then fold every value in the array into the same running number. Everything that appears in both cancels, and what is left is the value that appears only in the indices.

## Three, zero, one

- The slots are zero, one, two, three, and the array holds three, zero, one.
- Folding zero, one, two, three gives zero.
- Folding three, zero, one into that gives two.
- Two is the value the array does not hold.

## What the counters say

The fold reads the indices and the array, so its steps are twice the length plus one, and the running number at the end is the answer. The sum route reports the same steps because it reads the same two sets of numbers.

## Where it goes wrong

- Folding the indices before the array and expecting a different answer, when XOR does not care about order.
- Starting the running number at the first value instead of zero, which is the same answer but needs an extra guard.
- Reporting the running number's bit count as the answer.

![Diagram: two folds, one value left](../diagrams/ms-xor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three zero one over four slots] --> B[Fold zero one two three]
  B --> C[Fold three zero one]
  C --> D[Two remains]
```

</details>
