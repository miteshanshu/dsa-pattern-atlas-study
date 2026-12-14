[Trees](../README.md) | [Repository root](../../README.md)

# The mask that remembers parity

## Why a sum is not enough

Some questions about a path are not about its total but about which values it holds. A path can be rearranged into a palindrome exactly when at most one of its digits appears an odd number of times, and that fact depends on counts, not on a sum.

A small integer can carry those counts. Each digit owns one bit, and visiting a node flips that digit's bit: an even count is a zero, an odd count is a one. The mask travels down like any other running state, and a leaf reads it.

## Why it is one integer

There are nine digits, so nine bits are enough, and the flip is one exclusive-or. The number of odd digits is then the number of set bits, which the language counts in one call. Nothing else about the path has to be remembered, because an even count and a count of zero behave the same way.

## What the counters say

On the lesson tree the mask reaches three leaves, and every one of them carries three odd bits, so the count is zero. On the first practice problem the same walk finds two paths whose digits pair off.

## Where it goes wrong

- Adding the digit instead of flipping its bit, so an even count looks odd.
- Forgetting to flip the bit back when the path is unwound, which leaks one branch into the next.
- Counting set bits against the wrong limit, so a path with two odd digits is accepted.
- Using a mask for digits outside the range the bits can hold.

![Diagram: the mask travels down](../diagrams/run-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Flip the digit's bit] --> B[Carry the mask down]
  B --> C[At a leaf count the odd bits]
  C --> D[One or none passes]
```

</details>
