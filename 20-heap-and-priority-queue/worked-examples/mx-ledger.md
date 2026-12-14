[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the second row

## What this page records

Every reading here comes from running the row's code. The lesson array is the same one the first row uses, read under the other rule.

## The lesson array

The array 50, 30, 70, 20, 40, 60, 80.

| Reading | Value |
| --- | --- |
| Does the rule hold | no |
| The first index that breaks it | 2 |
| One repair from the root | 70, 30, 80, 20, 40, 60, 50 |
| Comparisons and swaps | 4 and 2 |
| Does the rule hold afterwards | no, and the first break is still index 2 |

## The other arrays

| Array | After one repair from the root | Comparisons | Swaps | Holds |
| --- | --- | --- | --- | --- |
| 50, 40, 30, 20, 10 | unchanged | 2 | 0 | yes |
| 50, 70, 30, 20, 10 | 70, 50, 30, 20, 10 | 4 | 1 | yes |
| 10, 70, 60, 50, 40, 30, 20 | 70, 50, 60, 10, 40, 30, 20 | 4 | 2 | yes |

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1338 | the array 3, 3, 3, 3, 5, 5, 5, 2, 2, 7 | 2 |
| 1338 | six copies of 7 | 1 |
| 1338 | one value twice | 1 |
| 1405 | one a, one b and seven c | ccaccbcc |
| 1405 | seven a, one b and no c | aabaa |
| 1405 | nothing of any letter | the empty string |
| 1405 | two a and nothing else | aa |

Both readings are checked against a search on random input: the set against every subset of the distinct values, and the string against a recursion over every legal next letter.

![Diagram: the ledger of the lesson array](../diagrams/mx-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson array breaks at index two] --> B[One repair makes four comparisons and two swaps]
  B --> C[The array still breaks below the root]
  C --> D[A single break is repaired in one swap]
  D --> E[Two levels cost two swaps]
```

</details>

## Where to read next

- [The rule turned round](../explanations/mx-mirror.md)
- [The repair that moves the largest](../explanations/mx-repair.md)
- [Practice route](../problem-sets/mx-practice.md)
