# One valid suffix boundary counts many intervals

[Chapter](../README.md) | [Repository](../../README.md)

After upper-budget restoration at end r, left is the earliest valid start. Every later start through r is valid because its interval is a suffix of a nonnegative-cost feasible interval. Every earlier start is invalid by the frontier proof. There are exactly r - left + 1 nonempty valid intervals ending at r.

Adding that number at every end counts each valid interval once, at its unique right end. Equal values are not deduplicated because positions, not value sequences, identify an interval. No list of intervals is built. If left is r+1, the contribution is zero.

For [2, 0, 3, 1, 0, 4] with budget 4, the settled widths are 1, 2, 2, 3, 4 and 2. The total is 14. This includes shorter feasible suffixes even when they are not global longest witnesses. The [ledger](../worked-examples/variable-cost-window-ledger.md) names the boundary and width at every end.

For n zeros and budget zero, all n(n+1)/2 intervals are feasible. At n = 100000 that is 5000050000, beyond int. The implementation accumulates a long count directly from each width. It does not multiply two ints before widening. For any Java int array length the triangular count fits long.

A single sum equality is not a down-closed predicate: on [0, 1, 0], target 1, some suffixes have sum zero. Do not add the width of an exact-sum window without another argument. At-most subtraction can count integer exact costs, but it is not implemented in this row and cannot be used unchanged for arbitrary signed sums. The later exactly-distinct source row remains separate.

The [quadratic count](../src/main/java/atlas/window/VariableCostWindow.java) enumerates pairs independently from the optimized count. Tests also use a length-first oracle that recomputes each sum, so two implementations do not merely repeat the same rolling-sum mistake.

## Visual explanation

![Diagram: One valid suffix boundary counts many intervals](../diagrams/cost-counting-wedge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Settle the earliest valid left for end r"] --> B["Every start left through r is valid"]
 B --> C["Earlier starts are invalid"]
 C --> D["Add r - left + 1 nonempty intervals"]
 D --> E["Each interval belongs to one unique end"]
 E --> F["Accumulate in long; do not deduplicate equal values"]
```

</details>

[Editable diagram source](../diagrams/cost-counting-wedge.mmd).
