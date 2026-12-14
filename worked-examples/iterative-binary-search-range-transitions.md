# Follow each range update in original coordinates

[Repository](../README.md) · [Iterative search](../06-searching-algorithms/notes/03-iterative-binary-search.md)

Use array [99,-8,-3,0,5,12,-99] and range [1,6). The outside values deliberately break whole-array order. The selected range remains sorted. A successful answer must be an original index from 1 through 5.

## A miss is a completed proof

Target 4 is absent. Closed candidates begin [1,5]. middle 3 stores 0, which is too small. Every selected index 1..3 is too small, so next bounds are [4,5]. middle 4 stores 5, which is too large. Every selected index 4..5 is too large, so next bounds are [4,3]. The guard fails and returns -1.

![Diagram: Absent-target transitions](diagrams/iterative-binary-search-range-transitions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["Original range indices 1 through 5
Values -8,-3,0,5,12
Target 4"] --> B["low 1, high 5
middle 3 stores 0"]
 B --> C["0 is too small
low becomes 4"]
 C --> D["low 4, high 5
middle 4 stores 5"]
 D --> E["5 is too large
high becomes 3"]
 E --> F["low 4 exceeds high 3
No candidates remain
Return minus one"]
```

</details>

The final low 4 is an insertion coordinate, not evidence of equality. Our exact-match method must not return it. No element was skipped without a reason: indices 1..3 were ruled out by 0<4, and 4..5 by 5>4. The [tests](../06-searching-algorithms/src/test/java/atlas/searching/IterativeBinarySearchTest.java) pin these exact Step values and assert transition continuity over exhaustive cases.

## A hit preserves the caller's coordinates

For target 12, probes are (1,5,3,0),(4,5,4,5),(5,5,5,12). The answer 5 is the original array index. It is neither a value nor the selected-range offset 4. FOUND records unchanged after bounds because the search ends rather than performing a third movement.

For target 99, no search may leave [1,6) merely because 99 is present at index 0. Both library loops return -1. Similarly, outside value -99 at index 6 cannot become a matching result. The checked wrapper validates only adjacent selected values and accepts this input.

## Empty, singleton and two-cell cases

Range [3,3) is empty although a [3] exists. Closed bounds 3,2 skip the body; half-open bounds 3,3 also skip it. Even target 0 returns -1. This tests range semantics rather than array emptiness alone.

Range [3,4) contains only 0. Closed bounds 3,3 probe middle 3. Target 0 returns 3; target 1 sets low 4 and ends. Half-open bounds 3,4 use middle 3 and end at 4,4 after the same failure. An exclusive endpoint does not mean the only actual element is ignored.

For array [1,3], closed target 3 probes middle 0 then 1. Half-open target 3 probes middle 1 immediately. Both return 1, but they need not have equal probe counts. On [2,2], closed returns 0 and half-open returns 1. Their any-match outputs both satisfy the contract.

## Input and trace ownership

[The demo](../06-searching-algorithms/src/main/java/atlas/searching/IterativeBinarySearchDemo.java) prints the successful and failed closed traces, a half-open hit for -8 at index 1, and -1 for an empty selected range. Nothing modifies the input. A recorded value remains unchanged if the caller edits the array after the method returns. That does not permit concurrent mutation during the search.

The core uses constant auxiliary storage and logarithmic probes. Saving a trace adds one record per probe and a copied immutable list. Tracing is useful for explanation and debugging, but its allocation belongs in the complexity claim.

Before revising the code, reproduce the absent-target proof and identify the exact failing update in low=middle on a two-element range. A successful sample alone will not expose that nontermination bug.
