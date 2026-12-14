# Practice

## What the row practises

The row walks two sorted lists with one pointer each and advances the one that cannot meet anything further. The practice carries that discipline in two settings: narrowing a pair space from both ends, and matching one sequence inside another.

## 15. 3Sum

An integer array, and every triple of distinct positions that sums to zero, without repeats.

Hints:

1. Sorting the array turns the question into a search for pairs that complete a fixed value.
2. With the array sorted, a sum that is too small can only grow by moving the left pointer, and a sum that is too large can only shrink by moving the right one.
3. Skipping equal values after a match is what keeps the triples distinct.

[The solution](../solutions/3sum-15.md)

## 392. Is Subsequence

Two strings, and whether the first is a subsequence of the second.

Hints:

1. Walk the longer string once, keeping a position in the shorter one.
2. A character that matches advances the shorter pointer, and one that does not advances nothing.
3. The answer is yes when the shorter pointer has passed its last character.

[The solution](../solutions/is-subsequence-392.md)

## What the two share with the row

Both keep two positions and advance exactly one of them per step, and both rely on an argument about what a move can safely retire: a pointer that is past a value can never need it again.

## Where to read next

- [The lesson](../notes/09-interval-intersection.md)
- [The ledger](../worked-examples/int-ledger.md)

![Diagram: the practice](../diagrams/int-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[15: fix one value] --> B[Narrow the other two]
    B[Narrow the other two] --> C[392: one pointer per string]
    C[392: one pointer per string] --> D[Advance only on a match]
```

</details>
