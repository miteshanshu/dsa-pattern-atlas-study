# 42: settle water only when the limiting wall is certified

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) is Hard 42. Sum the water held above unit-width bars with nonnegative heights. This is not the maximum container rectangle. Official length is 1 through 20000 and each height is 0 through 100000. The Java method returns int.

## Begin with each position separately

For position i, find the maximum height from the left through i and from i through the right. Its trapped depth is min(leftMaximum, rightMaximum)-height[i]. These maxima include the position itself, so the contribution is never negative. Rescanning both sides for every i takes O(n squared) time and O(1) auxiliary space. Precomputing both maximum arrays reduces time to O(n), with O(n) extra space.

The selected method keeps left, right, leftMax, rightMax and an accumulated total. Initially the pointers are the two boundary bars and their maxima are their own heights. Boundary bars trap no water, so their contributions are already settled. If leftMax<=rightMax, move left one position inward, update leftMax, and add leftMax-height[left]. Otherwise move right, update rightMax, and add rightMax-height[right].

## Why one contribution is final

The retained left maximum is the actual maximum over the processed prefix and the retained right maximum is over the processed suffix. If leftMax<=rightMax, the processed suffix contains a real wall at least as high as the old leftMax. The next left bar is either no higher than old leftMax, in which case old leftMax is its limiting left wall and a sufficient right wall is certified, or it sets a new left maximum, in which case that position holds 0. Either way its contribution is final. Unknown middle bars cannot lower a certified boundary. The argument is symmetric on the right.

Each iteration settles one previously unresolved index. When the pointers meet, the final position is handled exactly once and all contributions are counted. The boundaries contribute 0, so inputs with fewer than 3 bars return 0. The gap shrinks every iteration, giving O(n) time and O(1) auxiliary space, including a separate nonnegative-height validation pass. The input is never changed.

## Dry run

On [4, 2, 0, 3, 2, 5], leftMax 4<=rightMax 5, so settle indices 1 through 5 from the left. Their contributions are 2, 4, 1, 2, 0, total 9. A new bar higher than the current left maximum raises that maximum but contributes 0. On [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1], the total is 6. Both official examples pass explicitly. A flat array, an increasing array and a decreasing array hold 0; equal boundary walls around zeros hold their height times the interior width.

## Contracts, arithmetic and mistakes

The native method accumulates in long and returns Math.toIntExact(total). Under official constraints, the total is at most 19998*100000=1999800000, within int. Larger out-of-contract totals throw rather than wrap. Null is rejected, negative heights are rejected, and the input is unchanged. No stack or maximum arrays are allocated by this implementation.

Do not add container area instead of per-index depth. Do not decide using a maximum that has not been updated for the moved-to bar. Do not claim O(n) because the loop has two pointers if a rescanning helper still runs inside it. Current-height comparisons can support another valid formulation, but its proof must match its state; this implementation compares running maxima directly.

## Checks and revision

The ordinary native class passes 30000 random queries against independent per-index rescanning, both official examples, a 20000 bar maximum-wall case, and overflow/negative-height extensions. The JUnit adapter uses the same implementation body. Local checks are not an online verdict. The [comparison](../comparisons/convergence-or-window.md) relates this proof to the [convergence pattern](../patterns/left-right-convergence.md). Return to the [practice route](../problem-sets/convergence-practice.md) and explain why the known opposite maximum is enough to settle exactly one next position.

## Visual contract

![Diagram: rain-42](../diagrams/rain-42.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Keep both processed maxima] --> B{leftMax at most rightMax?}
 B -->|Yes| C[Move left inward]
 C --> D[Update leftMax and settle left depth]
 B -->|No| E[Move right inward]
 E --> F[Update rightMax and settle right depth]
 D --> G{Pointers still apart?}
 F --> G
 G -->|Yes| A
 G -->|No| H[All depths settled once]
```

</details>

[Editable diagram](../diagrams/rain-42.mmd)

## Exact native Java 17 class

```java
class Solution {
    public int trap(int[] height) {
        java.util.Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
        if (height.length < 3) return 0;
        int left = 0, right = height.length - 1;
        int leftMax = height[left], rightMax = height[right];
        long total = 0;
        while (left < right) {
            if (leftMax <= rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                total += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                total += rightMax - height[right];
            }
        }
        return Math.toIntExact(total);
    }
}
```
