# A valid length predicate exists, but one scan is better

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The predicate

P (w) asks whether some length-w contiguous range has at most K distinct values. P (0) is true. If P (w) is true, every shorter length has a valid witness inside that range. Thus feasible lengths form a prefix of 0 through n. Binary search can find its maximum.

For each candidate width, use a fixed-width count map: add the incoming token, and once the width is exceeded, remove the outgoing token and erase zero. Check validity only after a full width is present. Return the first feasible start. After binary search finds the best width, run that same predicate scan once more to recover the earliest witness.

## Why this is a comparison, not the preferred route

Expected O(n) work per predicate and O(log (n+1)) predicates give O(n log (n+1)) time. A candidate can contain many more than K distinct values, so the predicate map can use O(n) space. The direct frequency-shrink scan shares work across all endpoints in one expected-linear traversal with K-bounded support. It is simpler when maintained state supports both add and remove.

The exact binarySearch and firstFixed methods are in [DistinctBudgetWindow](../src/main/java/atlas/window/DistinctBudgetWindow.java). They use an upper midpoint and strict progress: feasible moves lo to mid; infeasible moves hi below mid. Empty width returns start 0 without indexing. This comparison does not complete later source 10.20.

## Failure conditions

An exactly-K length predicate does not have a true prefix starting at 0. A length-two range with two types does not imply a length-one range with two types. A signed-sum threshold needs its own monotonic argument; do not transfer this predicate merely because the answer is a length.

For [1, 1, 2], K 1, width 2 is feasible at start 0, width 3 is not. For K 0, only width 0 is feasible. The [state comparison](../comparisons/distinct-budget-state-contracts.md) explains another length-only alternative and why it cannot replace a valid-witness scan.

## Visual explanation

![Diagram: A valid length predicate exists, but one scan is better](../diagrams/distinct-budget-feasibility.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ask whether a fixed length is feasible"] --> B
 B["A valid range contains shorter valid ranges"] --> C
 C["Feasible lengths form a prefix"] --> D
 D["Test candidate with fixed-width counts"] --> E
 E["Binary search maximum feasible length"] --> F
 F["Run earliest feasible scan for witness"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-feasibility.mmd).
