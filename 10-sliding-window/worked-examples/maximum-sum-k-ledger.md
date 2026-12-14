# A signed ledger with full and temporary ranges

[Chapter](../README.md) | [Repository](../../README.md)

## Values and candidate set

Take values [-5,4,-1,7,-8,7] and width 3. The starts are 0, 1, 2 and 3. The answer must use one of these four ranges, even if an individual value or a shorter range looks better. The original positions do not move.

## Build and move

Initialization adds -5, then 4, then -1. The partial sums are -5, -1 and -2. Only the last is a complete width-three candidate. Save [0,3), sum -2, as the first witness.

| Start | Span | Sum | Best start | Best sum |
| --- | --- | --- | --- | --- |
| 0 | [0,3) | -2 | 0 | -2 |
| 1 | [1,4) | 10 | 1 | 10 |
| 2 | [2,5) | -2 | 1 | 10 |
| 3 | [3,6) | 6 | 1 | 10 |

For incoming index 3, the expired index is 0. Subtracting -5 raises the sum from -2 to 3. This temporary state represents positions 1 and 2. Add values[3]=7 to get 10 at [1,4). It strictly beats -2, so the saved witness becomes start 1, end 4, sum 10.

For incoming index 4, expire values[1]=4. The temporary sum is 6. Adding -8 gives -2 at [2,5). For incoming index 5, expire values[2]=-1, raising -2 to -1, then add 7 to get 6 at [3,6). Neither beats 10. No additional candidate exists because the next exclusive end would exceed n.

## Check with a different representation

The prefix totals are [0,-5,-1,-2,5,-3,4]. Subtract prefix[start] from prefix[start+3] for each start. The resulting -2, 10, -2 and 6 match the rolling scan. Prefixes store all prior totals; the rolling scan stores only the current sum. Both enumerate the same candidate set.

An all-negative check uses [-8,-2,-5], k=2. First sum is -10. Removing -8 and adding -5 gives -7, so [1,3) wins. No zero candidate is allowed. A tie check uses [2,2,2], k=2: the later 4 does not replace the first 4.

## Reproduce the trace

[MaximumSumKDemo](../src/main/java/atlas/window/MaximumSumKDemo.java) prints the four complete ranges, then the rolling, recomputed and prefix results. The [main note](../notes/02-maximum-sum-of-size-k.md) includes the actual output and root commands. The [test class](../src/test/java/atlas/window/MaximumSumKTest.java) checks signed examples, ties, absent candidates and full-int arithmetic.

## What this trace proves and does not prove

The trace makes the observation point visible, but one example is not a correctness proof. The [rolling invariant](../patterns/maximum-sum-k-rolling.md) establishes every current sum, and the [witness invariant](../patterns/maximum-sum-k-witness.md) establishes the answer. The table uses O(n) displayed rows for teaching; the production scan does not retain this table or a prefix array.

## Visual explanation

![Diagram: A signed ledger with full and temporary ranges](../diagrams/maximum-sum-k-maximum-sum-k-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Start 0 sum minus 2] --> B[Remove minus 5]
 B --> C[Temporary sum 3]
 C --> D[Add 7]
 D --> E[Start 1 sum 10]
 E --> F[Replace best with start 1]
 F --> G[Later sums minus 2 and 6]
 G --> H[Best remains 10]
```

</details>
