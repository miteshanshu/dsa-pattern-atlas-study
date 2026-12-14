# Two endpoints do not imply the same invariant

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## Converging candidate search

Sorted pair search keeps all not-yet-eliminated candidate pairs inside [left, right]. The sum comparison discards a whole row or column. O(n) time needs nondecreasing values. The input need not be positive; signed values work because ordering, not positivity, proves the inequalities. Sorting changes indices unless they are retained explicitly.

Container area also converges but does not sort values. A shorter nonnegative wall cannot improve with a nearer partner after its widest remaining pair is recorded. Its invariant is dominance by the best recorded area, not a monotone sum predicate. It uses O(n) time and O(1) space. The [container solution](../solutions/container-11.md) proves that distinction.

## Symmetric transformations

Reversal pairs exact destination positions. Swapping both ends settles both. No comparison of their values is needed. Exact palindrome checking compares symmetric positions and can reject on a mismatch. These use O(n) worst-case time and O(1) extra space, but only reversal mutates the input. A char-array reversal operates on UTF-16 code units; arbitrary text may need code-point or grapheme handling instead. The official 344 problem restricts its input to printable ASCII.

## Same-direction readers and windows

A read-write compaction keeps an already-final prefix and an unread suffix. Both indices generally move forward. A sliding window keeps a contiguous input range, adds at one boundary and removes at the other, and needs a reason that shrinking can restore a useful condition. An arbitrary signed sum has no such monotonicity. Both are later source rows, not completed by mentioning them here.

An unsorted pair query asking for original indices fits the [HashMap complement lookup](../../08-hashing/notes/05-two-sum.md), with expected O(n) time and O(n) state. A sorted two-pointer query can use O(1) state, but sorting first adds O(n log n) time and may change the output contract. The [equal-prefix-state lesson](../../08-hashing/notes/19-count-equal-prefix-states.md) counts contiguous ranges using earlier prefix frequencies, not endpoint pairs.

## Container area is not trapped water

Container 11 chooses two walls and scores one rectangle. Rainwater 42 adds the per-position depth under the lower of the maximum wall on each side. The hard practice solution keeps two running maxima. When leftMax <= rightMax, the next left position has a certified right wall at least leftMax high. Its contribution is fixed by the updated left maximum. This settles one position rather than discarding a family of container candidates. Both scans converge and take O(n) time, but their state and proof differ.

For rainwater, the per-position rescanning baseline takes O(n squared) time and constant extra space. Prefix/suffix maximum arrays take O(n) time and O(n) extra space. The convergence method takes O(n) time and O(1) extra space. Output totals use long internally; the official int method converts exactly after accumulation. Read the [rainwater solution](../solutions/rain-42.md) and [practice hints](../problem-sets/convergence-practice.md), then explain which boundary is known before each position becomes final.

## Choosing safely

Ask what an output item represents: a reordered position, a symmetric equality, a pair of indices, a rectangle, a per-position water contribution or a contiguous range. Then name the data condition that allows retirement. A pointer diagram without that condition is only a picture. The [convergence pattern](../patterns/left-right-convergence.md) and [compiled ledger](../worked-examples/convergence-ledger.md) keep the proof tied to the implementation.

## Visual contract

![Diagram: convergence-or-window](../diagrams/convergence-or-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph S[Symmetry]
 A[Exact destinations or equalities] --> B[Settle both endpoints]
 end
 subgraph P[Pair search]
 C[Sorted values] --> D[Eliminate one candidate row or column]
 end
 subgraph CT[Container]
 E[Nonnegative fixed heights] --> F[Retire a dominated wall]
 end
 subgraph R[Rain depth]
 G[Known side maxima] --> H[Settle one contribution]
 end
 subgraph W[Sliding window]
 I[Contiguous aggregate] --> J[Find a validity rule]
 end
 B ~~~ C
 D ~~~ E
 F ~~~ G
 H ~~~ I
```

</details>

[Editable diagram](../diagrams/convergence-or-window.mmd)
