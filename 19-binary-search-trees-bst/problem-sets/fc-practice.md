[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the two boundaries of a value in a sorted array

Both problems are free on the judge. Neither needs a tree, and both ask the question this row asks of a search tree, of a sorted array instead: where the values below a target end and where the values above it begin.

## 34. Find First and Last Position of Element in Sorted Array

The first position whose value is not below the target is the floor boundary, and the first position above it ends the range, so the last occurrence is one before that.

- Difficulty: Medium.
- What it teaches: the floor and the ceiling of a value are the two ends of its range, and two halvings find them.
- What to watch: a value that is not there has to be detected, because the boundary then belongs to a different value.

## 35. Search Insert Position

The position where a value belongs is the first position not below it, which is the ceiling of the target in the array.

- Difficulty: Easy.
- What it teaches: the same boundary answers the insert question, whether the value is present or not.
- What to watch: an empty array answers zero, and a target above every value answers the length.

## The order to try them

1. Read [the note](../notes/09-floor-and-ceil.md) and write the floor and the ceiling of every target on the lesson tree from memory.
2. Do 35 first, because it is one boundary and one answer.
3. Do 34 second, because it is two boundaries and a check between them.
4. Compare both against the [ledger](../worked-examples/fc-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/fc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Halve the array] --> B[Find the first value not below the target]
  B --> C[That is the floor boundary]
  C --> D[Find the first value above it]
  D --> E[The last occurrence is one before]
```

</details>

## Where to read next

[34](../solutions/find-first-and-last-position-of-element-in-sorted-array-34.md) and [35](../solutions/search-insert-position-35.md) each have three hints before their solution.
