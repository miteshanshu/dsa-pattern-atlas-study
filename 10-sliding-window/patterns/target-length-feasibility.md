# Binary search a feasible length

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Search another quantity

For width w, ask whether any exact-width range reaches target. A fixed-size rolling sum answers that question in O(n) worst-case time. This is not a binary search over prefix values. The search variable is a possible answer length.

If a width-w range is sufficient and w<n, extend it by one adjacent element. If it does not end at n, extend right. Otherwise its start is positive, so extend left. Nonnegative input means the sum cannot fall. Thus feasibility is false for smaller widths and true for every width at least the minimum feasible width. The extension argument handles ranges touching either edge.

For nonempty input, first test width n. If the full array is insufficient, no shorter range can work. Otherwise search lo=1, hi=n. A feasible mid keeps hi=mid. An infeasible mid raises lo=mid+1. At convergence, scan the winning width again and return its first sufficient start. That last scan establishes the same earliest-start tie rule as the other methods.

## Fixed-length check

Sum the first w values. If sufficient, return [0, w). Otherwise, add the entering value and subtract the leaving value for each shift. Exact-width sums need not be monotone as their start moves. The checker scans them all until a hit; only feasibility across widths is monotone.

For width 1, [0, 4, 0] with target 4 has one sufficient position. For width 2, two ranges work. For target 0 every positive width is feasible on nonempty nonnegative input, so the minimum is 1. Empty input has no permitted width and returns absent.

## Cost and failure condition

There are O(log(n+1)) width checks, each O(n) in the worst case, plus the final scan and full-input validation. Total is O(n log(n+1)) time. The copied input is O(n) space; the checker itself keeps scalar state. Direct shrinking is simpler and linear for this exact model. The alternative teaches how an answer predicate is proved before binary search is applied.

With signed values, feasibility across exact widths can fail monotonicity. [5,-10] reaches 5 at width 1 but not width 2. A binary search over widths is then unjustified. Do not count this contrast as completion of the later Sliding Window + Binary Search source row. See [signed failure](target-signed-failure.md).

## Visual explanation

![Diagram: Binary search a feasible length](../diagrams/target-length-feasibility.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Test whether some width w reaches target"] --> B
 B["A sufficient range can extend left or right"] --> C
 C["Nonnegative extension keeps it sufficient"] --> D
 D["Feasible widths form a suffix of lengths"] --> E
 E["Binary search the first feasible width"] --> F
 F["Rescan that width for earliest sufficient start"]
```

</details>

[Diagram source](../diagrams/target-length-feasibility.mmd) | [Sliding Window](../README.md)
