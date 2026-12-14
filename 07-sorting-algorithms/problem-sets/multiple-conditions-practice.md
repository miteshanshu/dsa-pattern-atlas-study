# Practice multi-key order deliberately

[Main note](../notes/11-sort-by-multiple-conditions.md) | [Chapter](../README.md) | [Root](../../README.md)

![Diagram: multiple-conditions-practice](../diagrams/multiple-conditions-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent practice contracts"]
 space
 B["Easy 1337: row strength<br/>Count ascending, index ascending"]
 space
 C["Medium 937: log order<br/>Type, content, identifier, arrival"]
 space
 D["Hard 354: envelope reduction<br/>Width up, tied height down, strict LIS"]
```

</details>

## Easy: 1337. The K Weakest Rows in a Matrix

[Official problem](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) | [Original solution](../solutions/multiple-conditions-1337.md)

A row ranks by soldier count, then original row index. This is the smallest useful two-key contract: equal counts are common, and the requested answer fixes their tie order. Rows have their ones before zeros, so the boundary can be found by binary search before sorting.

Hints: count the ones without changing the row; store `(count,index)`; sort both fields ascending and return the first k indices. Compare against scanning every cell and repeatedly selecting the best unused row.

## Medium: 937. Reorder Data in Log Files

[Official problem](https://leetcode.com/problems/reorder-data-in-log-files/) | [Original solution](../solutions/multiple-conditions-937.md)

The current official metadata labels this Medium. Letter logs precede digit logs. Letters use content, then identifier. Digits retain arrival order instead of being sorted numerically. One universal “sort strings” call misses these conditional keys.

Hints: parse each log once; compare type before any text keys; within digit logs use source index; within letters compare content then identifier. A separate partition followed by a letter-only sort is another valid algorithm, not a required earlier stage of the decorated sort.

## Hard: 354. Russian Doll Envelopes

[Official problem](https://leetcode.com/problems/russian-doll-envelopes/) | [Original solution](../solutions/multiple-conditions-354.md)

Both dimensions must grow strictly. Width ascending alone is not enough. Equal widths must have heights descending before a strict height-LIS pass, or impossible equal-width pairs can be counted together. This shows a tie rule being required for a later reduction's correctness, not just presentation.

Hints: make a quadratic strict-dominance reference first; sort widths ascending and equal-width heights descending; maintain minimal tails for strictly increasing subsequence lengths, replacing the first tail >= the current height. Rotation is not allowed.

## What these exercises do and do not complete

These are original implementations and explanations checked against official statements and native method metadata. There is no online acceptance or personal-solving claim. The exercises apply this row's Custom Comparator and Tie-Breaking techniques. They do not automatically complete later standalone binary-search, LIS, matrix or geometry source rows.

All native snippets keep the exact required `Solution` class and method signatures in separate judge directories. Package adapters differ only by their package line and public class visibility. [JUnit tests](../src/test/java/atlas/sorting/MultiKeyOrderingTest.java) use independent references; separate isolated compilation checks the actual native files. Keep their constraints distinct from the broader reusable library's null and signed-extreme contract.
