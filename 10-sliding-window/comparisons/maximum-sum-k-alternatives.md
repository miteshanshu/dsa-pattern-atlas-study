# Fixed maximum versus prefixes, variable length and disjoint ranges

[Chapter](../README.md) | [Repository](../../README.md)

## Compare the feasible sets first

The phrase maximum subarray hides several different questions. Exactly k positions means each candidate has fixed width. At most k admits several lengths. Any length admits more ranges again. Three non-overlapping ranges add compatibility between candidates. A correct method for one question can be wrong for another before its arithmetic is considered.

## Nested sums, rolling sums and prefixes

Nested recomputation checks n-k+1 starts and adds k values per start. It uses O((n-k+1)k) time and O(1) state. It is a useful independent baseline, particularly for tiny arrays and tests. Rolling sums exploit the k-1 shared values and reduce a single complete scan to O(n) time with O(1) extra state.

A prefix array takes O(n) construction and O(n) storage. Each fixed range then needs one subtraction, so scanning all width-k starts is still O(n) total. Prefixes become attractive when the stored array also answers many arbitrary static range-sum queries. For just one width and one optimum, they spend storage without improving the asymptotic scan time. Changes to the input invalidate static prefixes unless maintained by another structure.

## Unconstrained maximum is not exact length

For [100,-1000,100], k=2, both fixed-width sums are -900. An unconstrained maximum can take one 100, so returning 100 answers a different question. Kadane-style decisions about dropping an unfavorable prefix depend on allowing the remaining length to change. This fixed-width scan cannot drop a position early merely because it is negative.

## Fixed width is not validity-driven shrinking

For a positive sum threshold, a variable window sometimes expands to become large enough and shrinks while preserving validity. Its discard argument depends on the condition and often on nonnegative values. Fixed width never asks whether a sum is too high or low to choose a boundary: length alone determines expiry. Negative numbers therefore do not invalidate exact-width rolling sums.

For at-most-k length with signed values, inspecting only length k can miss a better shorter candidate. For [-8,4,-8], at most two allows the singleton 4, while exact width two gives -4. A new feasible-set proof is needed. A shared word such as window does not supply it.

## Additive indicators and complements

[1456](../solutions/maximum-vowels-1456.md) maps characters to zero/one contributions, so its score is an ordinary exact-width sum. It is not a frequency-map matching problem. [1423](../solutions/card-points-1423.md) chooses end cards, leaving one contiguous block of fixed length n-k. Total minus the minimum left-behind sum converts that geometry into a rolling calculation. The complement may be empty when k=n, so it needs an explicit branch.

## Several ranges need compatibility state

Official [689](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/) asks for three non-overlapping width-k subarrays and the lexicographically smallest starting triple. The largest individual windows can overlap. A single best witness, or three best scalar scores without compatibility checks, is insufficient. This row uses 689 as a statement-grounded Hard contrast only. No solution is implemented or counted.

## Selection checklist

Name the candidate shape, exact or variable length, score update, tie rule, output witness and arithmetic range. Then ask whether the stored state can remove an expired contribution and whether choices interact. The [main note](../notes/02-maximum-sum-of-size-k.md), [rolling pattern](../patterns/maximum-sum-k-rolling.md) and [practice route](../problem-sets/maximum-sum-k-practice.md) use these questions rather than keyword matching alone.

## Visual explanation

![Diagram: Fixed maximum versus prefixes, variable length and disjoint ranges](../diagrams/maximum-sum-k-maximum-sum-k-alternatives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Exact width and additive score] --> B[Rolling sum: one optimum, constant state]
 B --> C[Prefix array: repeated static range queries]
 C --> D[Variable length: needs a new boundary proof]
 D --> E[End picks: prove fixed leftover block]
 E --> F[Several ranges: enforce compatibility]
```

</details>
