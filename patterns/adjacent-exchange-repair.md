# Repair one inversion without moving an equal key

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Repair one inversion without moving an equal key](diagrams/adjacent-exchange-repair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2A 1B 2C 1D"] --> B["Swap 2A with 1B
Equal keys never swap"]
 B --> C["1B 2A 2C 1D"]
 C --> D["Swap 2C with 1D"]
 D --> E["1B 2A 1D 2C"]
 E --> F["Next pass swaps 2A with 1D"]
 F --> G["1B 1D 2A 2C
Equal-key identity order kept"]
```

</details>

[Editable diagram](diagrams/adjacent-exchange-repair.mmd) | [SVG](diagrams/adjacent-exchange-repair.svg)

The recognition clue is a legal move that exchanges neighboring positions. A strict out-of-order pair can be repaired without changing how either value is ordered relative to a third position. This is the useful unit of work, but not yet a complete sorting schedule.

## Preconditions and what one swap proves

Keys need a consistent order. The implementation compares Java ints directly, never by subtracting them. For [3,1,2], exchanging positions 0 and 1 produces [1,3,2]. The 3/1 inversion disappears. The 3/2 inversion still exists, while 1/2 stays ordered.

This argument fails for arbitrary positions. Swapping the first and last values in [3,2,1] removes three inversions at once. The exact one-per-repair fact belongs to inverted adjacent swaps.

## Template implementation and full schedule

```java
                if (expected[j] > expected[j + 1]) {
                    int value = expected[j];
                    expected[j] = expected[j + 1];
                    expected[j + 1] = value;
                    lastExchange = j;
                }
```

This exact inner block from the tested1051 standalone repairs one pair and records the last exchanged index. Here expected is the working array, j is a valid pair index and lastExchange belongs to the current pass. This is not a standalone sort. The [complete library](../07-sorting-algorithms/src/main/java/atlas/sorting/AdjacentBubble.java) supplies valid indices and a [repeated-pass schedule](repeated-sorting-passes.md). One comparison is O(1) time and state. A whole sort can still take quadratic work.

## Tagged ties show stability

Take [2A,1B,2C,1D], comparing only keys. The first pass swaps 2A/1B, keeps 2A/2C, then swaps 2C/1D. State is [1B,2A,1D,2C]. The next pass swaps 2A/1D, giving [1B,1D,2A,2C]. B remains before D and A before C.

Strict > never swaps equals. Two identities can pass each other only when they become neighbors and swap. Therefore equal-key order survives. Using >= would let equal identities cross. The stableItems tests compare exact original reference order, not only keys.

## Count the required adjacent moves

Each strict adjacent repair removes one inversion. A sorted array has none, so starting with d inversions gives exactly d swaps. Any adjacent-swap route to globally sorted order needs at least d swaps because one move cannot remove more than one inversion. Bubble minimizes these swaps, but may waste comparisons looking for them.

[3,2,1] has three inversions, 3/2, 3/1 and 2/1. Only positions 0 and 2 differ from sorted order, so its mismatch count is two. [Height Checker](../solutions/height-checker-1051.md) wants mismatches. [HackerRank](../solutions/hackerrank-ctci-bubble-sort.md) wants swaps. These are different outputs.

## When the target changes

An adjacent-swap operation does not automatically mean sort everything. [1703](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/) wants any k ones together. [1,1,0,1] with k=2 already needs zero moves, although global sorting has an inversion. That Hard problem needs a different target and later position/median reasoning.

When only d is requested for large inputs, count inversions faster instead of simulating all moves. If an actual sequence of d swaps is required, writing it already costs Omega(d). [Compare work and swap counts](../comparisons/bubble-work-and-swap-count.md) before choosing.

## Revision

Explain why adjacency matters in the proof. Give an equal-key failure for >=. Distinguish mismatch count from inversion count. State the final target before interpreting an adjacent-swap budget. Return to the [source note](../07-sorting-algorithms/notes/01-bubble-sort.md) for the full implementation and costs.
