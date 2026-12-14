# 11: a shorter wall has no better remaining partner

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[Container With Most Water](https://leetcode.com/problems/container-with-most-water/) is Medium 11. Choose two fixed unit-spaced vertical lines with nonnegative integer heights. The area is their distance times the smaller height. The official constraints are 2 through 100000 lines and heights 0 through 10000. The Java method returns int.

## Baseline and movement proof

Enumerating every pair is O(n squared) time and O(1) extra space. The convergence method starts with maximum width. Record the current area before moving. If the left wall is shorter or tied, any nearer right partner gives a smaller width and no limiting height above that left wall. None of those remaining pairs using left can beat the current pair. Retire left. If right is shorter, the symmetric argument retires right.

The invariant is that every retired pair is evaluated or dominated by a recorded pair. It does not say the next pair must improve the answer. On equal heights either endpoint is safe; this implementation moves left. The unresolved gap shrinks by one, so the scan takes O(n) time and O(1) auxiliary space. A validation pass rejects negative heights and adds O(n) time without changing that bound. No height or position is changed.

## Dry run

For [1, 8, 6, 2, 5, 4, 8, 3, 7], the first area is 8 at 0, 8. Retire the height 1 wall. At 1, 8, width 7 and limiting height 7 give 49. Retire the right wall 7. Later areas 18 and 40 do not beat 49. At the tied 8 walls on 1, 6, retire left; the later areas 24, 6, 10, 4 also fail to improve. [1, 1] returns 1. Both official examples pass explicitly.

## Arithmetic and boundaries

Multiply after widening to long, then use Math.toIntExact at the return boundary. Official maximum area is at most 99999*10000=999990000, which fitsint. The exact conversion also detects overflow for inputs outside the official constraint instead of silently wrapping. The general [OppositeEnds core](../src/main/java/atlas/twopointers/OppositeEnds.java) returns long and supports all nonnegative int heights. Empty and singleton arrays return 0 as extensions; null and negative heights are rejected.

Sorting heights is wrong because widths depend on original indices. Moving the taller wall can discard the useful partner without retiring the shorter wall's dominated family. Keeping the shorter wall while reducing width cannot improve that wall's best remaining area. This is unrelated to whether the numeric values are sorted.

## Local evidence and transfer

The native class compiles by itself with the official maxArea signature. It passes 30000 random all-pairs oracle queries, both official examples, the largest official uniform array and an overflow-detection extension. JUnit runs a mechanical packaged adapter. No online verdict is claimed. The [comparison](../comparisons/convergence-or-window.md) separates this rectangle objective from [rainwater 42](rain-42.md), which sums per-position contributions. Return to the [practice route](../problem-sets/convergence-practice.md) and state the dominance proof without saying that the next area always grows.

## Visual contract

![Diagram: container-11](../diagrams/container-11.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Evaluate current widest remaining pair] --> B[Update best area]
 B --> C{Left height no greater?}
 C -->|Yes| D[All nearer partners with left are dominated]
 C -->|No| E[All nearer partners with right are dominated]
 D --> F[Increment left]
 E --> G[Decrement right]
 F --> H{Two indices remain?}
 G --> H
 H -->|Yes| A
 H -->|No| I[Return best]
```

</details>

[Editable diagram](../diagrams/container-11.mmd)

## Exact native Java 17 class

```java
class Solution {
    public int maxArea(int[] height) {
        java.util.Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = height.length - 1;
        long best = 0;
        while (left < right) {
            best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
            if (height[left] <= height[right]) left++;
            else right--;
        }
        return Math.toIntExact(best);
    }
}
```
