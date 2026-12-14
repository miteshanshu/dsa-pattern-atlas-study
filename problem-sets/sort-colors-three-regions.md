# Sort Colors 75 with promised categories

## Verified task and pattern fit

[Sort Colors](https://leetcode.com/problems/sort-colors/) is free Medium 75. The complete official statement and Java signature were checked on 23 November 2026. The array length is 1..300 and each value is 0,1 or 2. Rearrange the same array in color order without using the library sort. The follow-up asks for one pass and constant extra space. The return type is void, not a newly sorted array.

The category precondition is already guaranteed by the task. That makes the promised-domain classification helper appropriate for the literal follow-up. A general-purpose checked wrapper is useful elsewhere but adds a validation scan. Read [the source note](../04-arrays/notes/20-sort-0s-1s-and-2s.md), [Dutch National Flag](../patterns/dutch-national-flag-regions.md) and [Three Pointers](../patterns/three-pointers-classification.md).

## Increasing hints

First separate the three output groups from the unknown items. Next keep the zero prefix and two suffix final, with ones between low and scan. Finally inspect scan. Zero swaps left and advances low/scan. One advances scan. Two swaps right and decreases high while scan stays. Justify the replacement category before moving a boundary.

![Diagram: sort colors three regions](diagrams/sort-colors-three-regions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2,0,2,1,1,0"] --> B["Move first 2 to back<br/>0,0,2,1,1,2"]
 B --> C["Classify two front 0s<br/>low=2 scan=2 high=4"]
 C --> D["Move next 2 to back<br/>0,0,1,1,2,2<br/>scan stays 2"]
 D --> E["Classify both 1s<br/>scan=4 high=3"]
 E --> F["Done<br/>equal interval is indices 2 and 3"]
```

</details>

## Separate solution and dry run

Counting then rewriting is a correct linear baseline for scalar categories but uses two phases. DNF reduces the unknown region by one on every branch. On [2,0,2,1,1,0], the first high swap gives [0,0,2,1,1,2]. Processing both zeros makes low=scan=2. The next high swap produces [0,0,1,1,2,2], high=3 and scan still 2. Processing both ones ends at scan=4. Six classifications are sufficient, even though a scan position was reused. Four swap calls include the two zero self swaps.

The invariant proves all known groups correct, and swaps preserve their multiplicities. high-scan+1 proves exactly n iterations. Constant pointers and a fixed result record give O(1) extra words. It is not stable for hypothetical labels, but official int colors do not require that property.

## Runnable instance adapter

Compile this ordinary-instance adapter with [ThreeRegionPartition](../04-arrays/src/main/java/atlas/arrays/ThreeRegionPartition.java). It is dependency-explicit, not a standalone paste that magically contains the helper. The source note contains the exact full helper class. The ignored fixed-size Result does not change the official void signature.

```java
package atlas.arrays.adapters.sortcolorsregions;

import atlas.arrays.ThreeRegionPartition;

/** Ordinary-instance adapter. Compile with the linked atlas helper. */
public class Solution {
  public void sortColors(int[] nums) {
    ThreeRegionPartition.sortColorsPromised(nums);
  }
}
```

## Examples, edge cases and common bugs

Both official examples are compiled tests: [2,0,2,1,1,0] becomes [0,0,1,1,2,2], and [2,0,1] becomes [0,1,2]. Exhaustive ternary inputs through length 8 compare with an independent sorted oracle and exact group/count checks. Missing colors, all equal and length 300 are tested. Empty input is an additional helper extension, not an official example. No online submission or acceptance is claimed.

The minimal skip bug [1,2,0] explains why scan cannot advance after the high swap. scan<high loses a final unknown. Treating every other value as two silently accepts invalid input, so this helper explicitly throws on a broken promised domain, without claiming unchanged input after failure. Return to [Arrays](../04-arrays/README.md), [comparison](../comparisons/counting-vs-three-region-partition.md) or [root](../README.md).
