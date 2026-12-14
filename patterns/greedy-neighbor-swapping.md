# Greedy Swapping: protect the completed prefix

[Sorting chapter](../07-sorting-algorithms/README.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

The useful clue is an output rule about each neighboring pair, with permission to rearrange values. I do not begin by sorting. I ask whether fixing the next pair can make an earlier pair invalid. If the answer is yes and I have no repair bound, a single greedy sweep is not justified.

For a valley-first non-strict wave, edge one goes up, edge two goes down, and the directions alternate. At the current upward edge, a violated relation means the left value is too large. Swapping lowers that old valley. Its left neighbor was already at least as large as the old value, so it is still large enough. At a downward edge, swapping raises an old peak and preserves its left relation. The previously completed prefix remains valid. That exchange argument is the reason greedy works.

![Diagram: Prefix repair invariant](../07-sorting-algorithms/diagrams/wave-greedy-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Completed prefix<br/>Current edge goes upward"] --> B["Left value too large?<br/>Swap the current pair"]
 B --> C["Previous valley becomes smaller<br/>Earlier downward edge stays valid"]
 C --> D["Advance once<br/>Completed prefix grows by one edge"]
```

</details>

## A usable template

Write a predicate for the current required edge. Walk its right endpoint from one onward. Swap the two values only if the edge is wrong, then advance once. Keep the alternating phase in an index-parity test, not in a flag that can accidentally flip only after swaps. The exact runnable template is `AlternatingOrder.repairInPlace`, included in the [main note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md#runnable-java-17). Its companion `trace` records each tested edge, desired direction, decision and owned array state.

For `[3,5,2,1,6,4]`, the first two edges need no swaps. Repair edge 2,3 to obtain `[3,5,1,2,6,4]`. Repair edge 3,4 to obtain `[3,5,1,6,2,4]`. The first repair lowers a valley; the second raises a peak. Each change moves the shared value in the safe direction for the preceding constraint. The final edge already holds. See the [complete ledger](../worked-examples/wave-prefix-ledger.md).

## Conditions and costs

Any non-strict wave may be returned; values may move freely; equality is accepted. Both orientations work by reversing the comparison. There are `n-1` pair checks and at most one constant-work swap per check, so time is linear in every full pass and extra state is constant. The copying baseline adds an output array and a sort. A snapshot trace is quadratic in stored values, not constant-space.

## Where it fails

A strict relation with duplicates changes feasibility. A local equality does not say where its equal copy should move. An original-index requirement forbids arbitrary swapping. A smallest-lexicographic-output requirement is stronger than merely satisfying edges. A fixed sequence with optimizable labels, such as Candy, must not reorder its ratings. A shortest sequence of swaps is also a different objective: this method returns a wave, not the smallest possible number of swaps.

For arbitrary adjacent constraints, I need a fresh exchange proof. Repairing a later inequality can break an earlier one if the shared value moves in the wrong direction. One successful example is not proof. For wave repair, exhaustive small arrays and prefix snapshots test the actual invariant rather than checking only a plausible final picture.

## Recognition, variants and practice

A parity-position contract suggests two pointers to mismatched even and odd positions, as in [922](../solutions/wave-parity-922.md). A distinct-value no-neighbor-average contract accepts a wave as one sufficient construction, as in [1968](../solutions/wave-average-1968.md). A strict duplicate-aware wave needs [rank separation](../solutions/wave-strict-324.md). Fixed labels and slopes lead to [two-direction allocation](../solutions/wave-candy-135.md), not rearrangement.

Before using this pattern, explain what one iteration fixes, why all earlier constraints survive, why the scan terminates, and which output promises remain unproved. Related: [Local Ordering](alternating-local-order.md), [comparison](../comparisons/wave-contracts-and-local-repair.md), [practice](../07-sorting-algorithms/problem-sets/wave-practice.md).


## Template implementation

This method matches the tested [AlternatingOrder class](../07-sorting-algorithms/src/main/java/atlas/sorting/AlternatingOrder.java) exactly. Its helpers and imports are defined in the full class included in the main note.

```java
    public static void repairInPlace(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (broken(values, i, evenPeaks)) swap(values, i - 1, i);
        }
    }
```
