# Choose state from the question: first, ranked or maximum

[Chapter](../README.md) | [Repository](../../README.md)

## The same window can have three different answers

Take [-2, -9, 4] with width 3. The first negative by position is -2. The smallest negative by value is -9. The maximum is 4. The input geometry is identical, but the ordering used by the question changes. I choose state only after making that ordering explicit.

The [first-negative lesson](../notes/04-first-negative-in-every-window.md) asks for earliest qualifying original position. [Sliding Subarray Beauty 2653](../solutions/subarray-beauty-2653.md) asks for an xth value rank, clipped to zero when that rank is nonnegative. [Sliding Window Maximum 239](../solutions/window-maximum-239.md) asks for the greatest value. Each has a separate original implementation and proof.

## FIFO candidates preserve arrival order

For first negative, keep all active negative indices in increasing positional order. A later item never replaces an earlier qualifying item before expiry. Removing the front only when stale is enough. ArrayDeque's two-ended interface does not require using both ends for removal. The worst-case queue has k candidates and processing costs O(n) amortized time.

A simple min-heap of values would select -9 rather than -2. A heap keyed by original position could answer correctly with explicit expiry, but it adds logarithmic work where a FIFO queue is enough. A frequency map counts values and cannot recover which occurrence arrived first without extra positional state.

## Bounded value ranks use frequencies

For 2653, current official values lie between -50 and 50. Fifty counters retain frequencies for -50 through -1. On each slide remove the outgoing negative bucket, add the incoming negative bucket and scan from the smallest value upward. The bucket where cumulative count reaches x gives the answer. If no negative rank reaches x, output 0.

Duplicates count repeatedly because rank is over occurrences, not distinct values. Input [-2, -2, -9], x = 2 has beauty -2. Arbitrary int values would not fit these fifty buckets. A larger universe would need coordinate compression or an ordered rank structure and a new complexity analysis. Do not index a fixed bucket array before verifying bounds.

This takes O(50 n) time, which is O(n) only because 50 is a fixed bound. Auxiliary counters use O(50), plus O(n - k + 1) output. It loses positional order intentionally because the answer depends on the multiset, not arrival.

## Maximum permits a different deletion proof

For 239, suppose an earlier active position a has value <= a later incoming position b. Any future window that still includes a after b arrived also includes b until a expires, because b is newer. b is at least as large and lives at least as long. So a cannot be needed for a future maximum. Remove such dominated positions from the back.

For first negative, that argument fails at the answer-order step. A later -9 does not beat an earlier -2 under earliest-position order. The maximum method keeps decreasing values and increasing indices; the first-negative method keeps increasing indices without value sorting. Calling both merely monotonic deque hides the reason one can remove from the back and the other cannot.

## Alternatives and limits

Direct per-window scans work for all three queries but repeat work. Prefix sums support additive range totals, not first position or maximum through one subtraction. Sorting each window can answer ranks and maxima but costs O(k log k) per window and destroys positional order unless original positions are carried. A single forward cursor is a special constant-working-space alternative for earliest qualifying position over retained input, not a generic rank solution.

The [practice route](../problem-sets/first-negative-practice.md) supplies current official examples and increasing hints for each choice. Implementing 239 here as a contrast does not close later Atlas 10.15 Maximum in Every Sliding Window. Repeated source entries remain independent teaching obligations. Revise by inventing one counterexample for each invalid transfer before comparing the loops.

## Visual explanation

![Diagram: Choose state from the question: first, ranked or maximum](../diagrams/negative-position-rank-and-extremum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Window: -2, -9, 4"] --> B
 B["First by position: -2"] --> C
 C["Use FIFO negative positions"] --> D
 D["Value rank 1: -9"] --> E
 E["Use bounded frequency counts"] --> F
 F["Maximum: 4, use value dominance"]
```

</details>
