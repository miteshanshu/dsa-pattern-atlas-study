# Repeat a pass while its active range is unresolved

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Repeat a pass while its active range is unresolved](diagrams/repeated-sorting-passes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 1 2 4 5
Bound 4"] --> B["Swap 3 with 1
Swap 3 with 2"]
 B --> C["Keep 3 then 4
Keep 4 then 5"]
 C --> D["1 2 3 4 5
Last swapped pair starts at 1"]
 D --> E["Positions 2 through 4 final
Next bound is 1"]
 E --> F["Compare only 1 with 2
No swaps and stop"]
```

</details>

[Editable diagram](diagrams/repeated-sorting-passes.mmd) | [SVG](diagrams/repeated-sorting-passes.svg)

Local repair becomes sorting only after I choose a schedule. Bubble sort uses complete left-to-right passes. A maximum travels right through repeated comparisons, letting each pass certify a final suffix.

## Read the boundary

bound is the inclusive rightmost active position. Compare j with j+1 only while j < bound. Before each comparison, values[j] holds a maximum of the original active prefix through j. The comparison moves a maximum to j+1. At the end, position bound is final.

The fixed baseline decreases bound by one after every pass, even without swaps. It makes n(n-1)/2 comparisons on every input. A linear best-case claim is wrong for that version.

## Template implementation, early exit and last exchange

A flag can stop after a whole pass makes no swap. Every adjacent pair is then ordered. Last-exchange tracking also skips the suffix certified by the pass. Save the left index of the final swapped pair; the next bound is that index.

```java
        int bound = expected.length - 1;
        while (bound > 0) {
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                if (expected[j] > expected[j + 1]) {
                    int value = expected[j];
                    expected[j] = expected[j + 1];
                    expected[j + 1] = value;
                    lastExchange = j;
                }
            }
            bound = lastExchange;
        }
```

This exact core is compiled inside the [1051 standalone](../07-sorting-algorithms/judge/height-checker-1051/Solution.java), where expected is a nonnull working copy. The [full library](../07-sorting-algorithms/src/main/java/atlas/sorting/AdjacentBubble.java) uses the same schedule, rejects null, returns counts and separately supports snapshot tracing. The core mutates the array and uses constant extra state.

## Skip a larger suffix

For [3,1,2,4,5], bound starts at 4. Swap 3/1, swap 3/2, keep 3/4, keep 4/5. The state is [1,2,3,4,5], and the last swapped pair started at 1. Positions 2 through 4 are final, so the next bound is 1, not 3. One final 1/2 comparison ends the sort. Five comparisons, two swaps, two passes.

No extra sortedness scan was needed. The algorithm reused information from comparisons it already made. [The worked trace](../worked-examples/bubble-last-exchange.md) contrasts this with a run needing all three passes.

## Direction matters

[2,3,4,5,6,1] moves 1 left one place each pass. The loop has already left its next leftward pair behind. Fifteen comparisons are needed despite only five swaps. [6,1,2,3,4,5] compares 6 again after every move right, reaching the end in one pass. A confirming pass gives nine comparisons total.

Sorted input with at least two values takes one pass and n-1 comparisons. Reverse distinct input takes n-1 passes and n(n-1)/2 comparisons. Empty and singleton inputs take none. Each pass reduces bound, so at most n-1 passes occur. Uniform random distinct permutations have quadratic expected work because expected swaps alone are quadratic.

## Variants and failure conditions

A right-to-left variant settles a minimum at the front. Its boundary and invariant must face the other direction. A cocktail variant alternates directions. Neither change permits an unsupported efficient-general-sort claim. Do not use a prefix invariant to explain this left-to-right suffix implementation.

Early exit on one unchanged pair is wrong. [1,3,2] starts with an ordered pair but is not sorted. One pass is insufficient for [3,2,1]. Reset lastExchange every pass, preserve strict >, and never access j+1 when j==bound.

## Practice and revision

[HackerRank](../solutions/hackerrank-ctci-bubble-sort.md) supplies its own full-pass loop and asks for swap-count output. [1051](../solutions/height-checker-1051.md) uses a sorted copy with small limits. [912](https://leetcode.com/problems/sort-an-array/) explicitly requires O(n log n), so bubble is not a complete fit.

Explain why the position after the last swap is final. State what a complete no-swap pass certifies. Derive the comparison bound and the small-last counterexample to broad adaptivity claims. Return to the [source note](../07-sorting-algorithms/notes/01-bubble-sort.md).
