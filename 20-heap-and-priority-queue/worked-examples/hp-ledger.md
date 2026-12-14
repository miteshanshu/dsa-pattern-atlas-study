[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the first row

## What this page records

Every reading here comes from running the row's code. The lesson array is the chapter's lesson tree written in level order, and the other arrays are the shapes that separate one repair from a whole build.

## The lesson array

The array 50, 30, 70, 20, 40, 60, 80.

| Reading | Value |
| --- | --- |
| Does the rule hold | no |
| The first index that breaks it | 1 |
| One repair from the root | 30, 20, 70, 50, 40, 60, 80 |
| Comparisons and swaps | 4 and 2 |
| Does the rule hold afterwards | no, and the first break is still index 1 |

## The other arrays

| Array | After one repair from the root | Comparisons | Swaps | Holds |
| --- | --- | --- | --- | --- |
| 10, 20, 30, 40, 50 | unchanged | 2 | 0 | yes |
| 30, 10, 20, 40, 50 | 10, 30, 20, 40, 50 | 4 | 1 | yes |
| 90, 20, 30, 40, 50, 60, 70 | 20, 40, 30, 90, 50, 60, 70 | 4 | 2 | yes |
| 1, 2, 3 repaired at the leaf | unchanged | 0 | 0 | yes |
| an empty array | unchanged | 0 | 0 | yes |

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 2336 | two values taken, then one put back, then one taken | 1, 2, 1 |
| 1962 | piles 5, 4, 9 with two rounds | 12 |
| 1962 | piles 4, 3, 6, 7 with three rounds | 12 |
| 1962 | one pile of 10 with one round | 5 |
| 1962 | piles 5, 4, 8 with no rounds | 17 |

Both readings are checked against a model on random input: the set against an ordered set that never repeats a value, and the piles against a search over every choice of pile.

![Diagram: the ledger of the lesson array](../diagrams/hp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson array breaks at index one] --> B[One repair makes four comparisons and two swaps]
  B --> C[The array still breaks below the root]
  C --> D[A single break is repaired in one swap]
  D --> E[Two levels cost two swaps]
```

</details>

## Where to read next

- [The rule the array keeps](../explanations/hp-invariant.md)
- [One repair down a path](../explanations/hp-repair.md)
- [Practice route](../problem-sets/hp-practice.md)
