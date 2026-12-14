# The same split with three combines

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the three combines](../diagrams/divide-and-conquer-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same split: cut at the middle"] --> B
 B["Same solve: one item, then both halves"] --> C
 C["Combine: merge for sorting"] --> D
 D["Combine: larger value for maximum"] --> E
 E["Combine: merge and count for inversions"]
```

</details>

## One recursion, three answers

- Sort. The combine merges. For 5, 2, 4, 1, 3 the answer is 1, 2, 3, 4, 5, with 9 calls and 8 comparisons.
- Maximum. The combine keeps the larger value. The answer is 5, and the work in each combine is one comparison.
- Inversions. The combine merges and counts. The answer is 7.

The split and the solve are the same in all three, and the calls are the same: 2n - 1. Only the combine changes, so the cost of the combine decides the cost of the whole.

## Same answers, other methods

- The library sort gives the same values as the sort of the lesson.
- A loop gives the same maximum.
- A count of every pair gives the same inversions, in time proportional to n squared, which is why the lesson uses a merge.

## Where each wins

- The maximum by a loop is simpler and has no calls. The recursion is only a way to show the three steps.
- The inversions by pairs wins for tiny arrays, since the merge has overhead, and loses at 200000 items, where the pairs are about 2 times 10 to the 10 and the merge makes at most 3.6 million comparisons.
- The sort by the library is the better tool in practice. The recursion is the one that shows the steps.

## Measured against the tests

The tests compare the sort, the maximum and the inversions with the library sort, a loop and a count of every pair for 800 random arrays. They check the calls, the depth and the comparison bound, the wrong combine, and an array of 200000 items. The lesson claims no times.
