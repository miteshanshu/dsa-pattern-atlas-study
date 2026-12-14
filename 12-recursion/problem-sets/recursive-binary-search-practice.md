# Recursive Binary Search Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [441 Arranging Coins](https://leetcode.com/problems/arranging-coins/) (Easy): find how many complete rows of a staircase `n` coins can build.
- [540 Single Element in a Sorted Array](https://leetcode.com/problems/single-element-in-a-sorted-array/) (Medium): find the one item that has no twin in a sorted array, in `O(log n)`.
- [793 Preimage Size of Factorial Zeroes Function](https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/) (Hard): count the numbers whose factorial ends in exactly `k` zeros.

Honest edges. Problem 540 is the clearest fit, because it asks for `O(log n)` on a sorted array and one look at the middle rules out one side. Problems 441 and 793 halve a range of answers and not an array, so they use the second form of the lesson, and for 441 a formula with a square root would also work. Problem 793 is a Hard problem mainly because of the idea that the answer is 5 or 0, and the halving itself is the easy part. I did not search for a harder unused halving problem beyond the ones I checked, and many classic ones such as 4, 410 and 719 are already used in the Handbook or the Atlas. The standalone solutions do not call the module class. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/recursive-binary-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["441: rows from 1 to 65535"] --> B
 B["540: look at even indexes"] --> C
 C["793: first x with enough zeros"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 441 Arranging Coins (Easy)

<details>
<summary>Hint 1</summary>
How many coins do k complete rows need?
</details>

<details>
<summary>Hint 2</summary>
If k rows fit in n coins, do fewer rows fit too? And if k rows do not fit, do more rows fit?
</details>

<details>
<summary>Hint 3</summary>
Search the number of rows from 1 up to 65535, because 65536 rows need more than 2^31 - 1 coins. When the middle row count fits, keep it and look to its right. When it does not fit, drop it and look to its left. Take the upper middle so the range shrinks when the middle is kept.
</details>

### 540 Single Element in a Sorted Array (Medium)

<details>
<summary>Hint 1</summary>
At which index does each pair start, before the single item?
</details>

<details>
<summary>Hint 2</summary>
After the single item, does each pair start at the same kind of index?
</details>

<details>
<summary>Hint 3</summary>
Look at an even index near the middle. If it equals the next item, the single item is to the right of the pair. If not, it is at that index or to its left. Keep the range starting and ending at even indexes, and return the item when the range has one index.
</details>

### 793 Preimage Size of Factorial Zeroes Function (Hard)

<details>
<summary>Hint 1</summary>
How are the zeros at the end of a factorial counted, using the factors of 5?
</details>

<details>
<summary>Hint 2</summary>
Can the zeros ever fall when x grows? At which numbers do they rise?
</details>

<details>
<summary>Hint 3</summary>
Find the first x with at least k zeros, searching from 0 to 5 times k plus 1. If that x has exactly k zeros, the numbers x to x plus 4 all have k, so the answer is 5. Otherwise the answer is 0. Use a long, because the range passes the largest int.
</details>

## Order

Do 540 first, because it is the array form of the shape. Then 441 to halve a range of answers, and then 793 to halve a range where the test needs a formula. The [ledger](../worked-examples/recursive-binary-search-ledger.md) works small cases by hand, and the three solutions ([441](../solutions/arranging-coins-441.md), [540](../solutions/single-sorted-element-540.md), [793](../solutions/factorial-zeroes-793.md)) embed the byte-for-byte sources the harness checks.
