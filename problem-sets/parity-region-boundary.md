# Sort Array By Parity 905 through a known prefix

## Verified task and why this transfer fits

[Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) is free Easy 905. Complete official statement and Java signature were checked on 23 November 2026. Length is 1..5000, values are 0..5000, and any even-before-odd array is accepted. The task does not ask for increasing numerical order or stable within-group order. It returns an int array.

This is a binary classification relative of the [three-color note](../04-arrays/notes/20-sort-0s-1s-and-2s.md), not evidence that every partition needs three pointers. Nor does solving it complete the later source row Rearrange by Sign / Parity. Each source row requires its own review.

## Increasing hints

First describe a prefix that is known even. Then scan every remaining item once. When an even value appears, put it in the first odd position and extend the even prefix. The displaced value is already known odd when that position is behind scan. When both positions coincide, a self swap is harmless.

![Diagram: parity region boundary](diagrams/parity-region-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3,1,2,4<br/>firstOdd=0"] --> B["Skip odd 3 and odd 1<br/>scan reaches 2"]
 B --> C["Even 2 swaps to firstOdd<br/>2,1,3,4<br/>firstOdd=1"]
 C --> D["Even 4 swaps to firstOdd<br/>2,4,3,1<br/>firstOdd=2"]
 D --> E["First two values are even<br/>remaining values are odd"]
```

</details>

## Separate explanation and alternatives

A fresh-output baseline could scan for evens and then odds, retaining stable encounter order but using linear output storage. The in-place method instead keeps [0,firstOdd) even, [firstOdd,scan) odd and [scan,n) unknown. For an odd value, only scan advances. For an even value, swap into firstOdd and grow both boundaries. The variant n-scan falls every iteration. Swaps preserve every value, so grouping does not lose duplicates.

For [3,1,2,4], firstOdd stays 0 while scan passes 3 and 1. The even 2 swaps with 3, giving [2,1,3,4], firstOdd=1. The even 4 swaps with 1, giving [2,4,3,1]. The odd values reversed, which is allowed. Another valid output would also pass, so tests should check grouping and multiset rather than one incidental permutation when testing general correctness.

## Compiled method and adapter

The exact method belongs inside [ThreeRegionPartition](../04-arrays/src/main/java/atlas/arrays/ThreeRegionPartition.java), which supplies its private swap helper and imports java.util.Objects. It returns the same array reference. Null is rejected; empty and signed-int values are helper extensions. The bit test handles negative odds too, whereas value%2==1 misses negative odd values in Java.

```java
  public static int[] evensFirst(int[] values) {
    Objects.requireNonNull(values, "values");
    int firstOdd = 0;
    for (int scan = 0; scan < values.length; scan++) {
      // Works for negative odd numbers too; remainder == 1 would not.
      if ((values[scan] & 1) == 0) swap(values, firstOdd++, scan);
    }
    return values;
  }
```
```java
package atlas.arrays.adapters.parityregions;

import atlas.arrays.ThreeRegionPartition;

/** Ordinary-instance adapter. Compile with the linked atlas helper. */
public class Solution {
  public int[] sortArrayByParity(int[] nums) {
    return ThreeRegionPartition.evensFirst(nums);
  }
}
```

## Complexity, boundaries and evidence

A single forward scan takes O(n) best and worst-case time and O(1) auxiliary words. No stability is promised, and the same array is returned. Zero and Integer.MIN_VALUE are even. Negative odd numbers remain in the odd group under the extended helper contract. There is no arithmetic sum or subtraction that can overflow.

Both official examples pass the ordinary-instance adapter: [3,1,2,4] produces the allowed [2,4,3,1], and [0] stays [0]. Six hundred seeded full-int cases check every group condition, multiset and returned-reference identity. Explicit signed extremes and negative odds are tested. No online acceptance or personal solved-history claim is made.

Can this method sort arbitrary values? No. Are all returned valid outputs the same? No. Why can scan advance after an even swap? Its replacement was known odd, or it was a self swap. Compare that with the unknown replacement after DNF's high swap. Return to [Three Pointers](../patterns/three-pointers-classification.md), [Arrays](../04-arrays/README.md) or [root](../README.md).
