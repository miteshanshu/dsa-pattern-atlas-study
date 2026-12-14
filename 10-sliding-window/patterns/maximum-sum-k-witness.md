# Keep the earliest maximum witness

[Chapter](../README.md) | [Repository](../../README.md)

## The answer includes a location

A maximum scalar says how good the answer is. A witness says which original positions achieve it. For exact width k, a start is enough to reconstruct the exclusive end as start+k. The core returns start, exclusive end and sum together in an immutable record, so a caller need not guess whether an index is inclusive.

The tie rule is earliest start. This matters for [2,2,2], k=2: both sums are 4, but [0,2) is the required witness. A comparison using greater-than-or-equal would replace it with [1,3), changing the contract even though the sum remains correct.

## Derive the best invariant

After observing the first j candidates in increasing start order, best stores their largest sum and the earliest start attaining it. The first real candidate establishes the invariant. If a new sum is larger, its witness must replace best. If it is equal, its start is later, so retaining best preserves the tie rule. A smaller sum cannot improve the answer.

When the last candidate has been observed, this invariant covers the whole feasible set. There is no need to sort candidates, allocate every sum or revisit a discarded smaller candidate. The rolling state and the best-so-far state answer different questions and must not be confused.

## Absence is not a bad score

For [-8,-2,-5], k=2, the possible scores are -10 and -7. Returning zero would claim a nonexistent range. Use a first real candidate for best. For an empty array or width greater than n, there is no such candidate, so the core returns Optional.empty(). Negative infinity is an internal comparison aid, not an externally usable location.

The [nested baseline](../src/main/java/atlas/window/MaximumSumK.java) uses an unset witness and recomputes each sum. The rolling version builds the first sum explicitly and keeps scalar bestStart/best values. Their different mechanics make agreement useful in tests. Neither mutates the input.

## Time, storage and scope

Keeping one best start and one best sum is O(1) state. One strict comparison per candidate is O(n) overall. The record contains no reference to the input. Copying the selected subarray would instead allocate O(k) output and is unnecessary when the required result is its range.

The proof assumes candidates arrive in increasing start order. A parallel reduction or a different traversal must compare pairs explicitly: larger sum wins, and on equality smaller start wins. A simple strict comparison no longer carries the tie rule automatically if traversal order changes.

## Common mistakes and interview checks

Do not save the incoming index as the start. Do not report an inclusive end under an exclusive-end name. Do not update the best before the incoming contribution restores full width. Test ties separated by worse windows, the last-start winner, k=1 and k=n.

Explain why the witness is valid even when values are negative. Explain what changes for a latest-tie rule. Why is an equal sum harmless for the scalar answer but consequential for a location API? Why would selecting the best three witnesses independently fail the disjointness requirement of Hard 689? See the [comparison](../comparisons/maximum-sum-k-alternatives.md) and [practice route](../problem-sets/maximum-sum-k-practice.md).

## Visual explanation

![Diagram: Keep the earliest maximum witness](../diagrams/maximum-sum-k-maximum-sum-k-witness.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Observe complete candidate] --> B{First candidate?}
 B -- Yes --> C[Save valid witness]
 B -- No --> D{Sum strictly greater?}
 D -- Yes --> C
 D -- No --> E[Keep earlier best]
 C --> F[Best covers observed starts]
 E --> F
 F --> G[At end all starts covered]
```

</details>
