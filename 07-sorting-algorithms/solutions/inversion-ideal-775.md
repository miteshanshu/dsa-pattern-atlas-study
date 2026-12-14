# 775 Global and Local Inversions

[Official statement](https://leetcode.com/problems/global-and-local-inversions/) | Medium | [Practice](../problem-sets/inversion-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Remove the part both counts share

A local inversion is an adjacent pair with a larger value first. Every local inversion is also global. Therefore equal totals mean that no extra global inversion exists at distance at least two. The task asks whether such a nonlocal pair exists, not how many total inversions there are.

The native contract is a permutation of 0 through n-1, with length 1 through 100000. This implementation scans without changing it. For a current right endpoint j, the possible nonlocal left endpoints are 0 through j-2. Track their maximum. If that maximum is greater than nums [j], one forbidden pair exists and the answer is false.

![Diagram: inversion-ideal-775](../diagrams/inversion-ideal-775.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["At right endpoint j<br/>Extend maximum with a at j-2"]
 space
 B["Maximum covers positions 0 through j-2<br/>Adjacent position j-1 stays excluded"]
 space
 C["Maximum greater than a at j<br/>A nonlocal inversion exists: false"]
 space
 D["No such pair at any endpoint<br/>Global equals local: true"]
```

</details>

## Keep the boundary exact

Start right at 2. Before comparing, extend olderMaximum with nums [right-2]. On the first iteration it contains exactly nums [0]. On the next it contains the maximum of nums [0] and nums [1]. Inductively it is the maximum of the complete permitted prefix 0 through right-2. No other values enter it.

If the maximum exceeds nums [right], its position and right form a nonlocal inversion. If it does not, no earlier permitted value exceeds nums [right]. Checking every possible right endpoint therefore detects every nonlocal inversion. Lengths one and two have no possible nonlocal pair, so the empty loop correctly returns true.

Do not include nums [right-1] in the maximum: that would reject allowed local inversions such as [1,0,2]. Do not update after the comparison: the prefix would be one element short and could miss a pair. Initialize with Integer.MIN_VALUE rather than zero if describing this scan as a general signed-array property. The official permutation is nonnegative, but the chosen initialization makes the actual comparison meaning clear.

```java
class Solution {
    public boolean isIdealPermutation(int[] nums) {
        int olderMaximum = Integer.MIN_VALUE;
        for (int right = 2; right < nums.length; right++) {
            olderMaximum = Math.max(olderMaximum, nums[right - 2]);
            if (olderMaximum > nums[right]) return false;
        }
        return true;
    }
}
```

## Dry run and alternatives

For [1,2,0], right starts at 2 and olderMaximum becomes 1. Since 1>0, positions 0 and 2 form a nonlocal inversion and the result is false. For [1,0,2], the same prefix maximum 1 does not exceed 2, so the result is true. Its one local inversion is already included among global inversions.

A direct reference counts every original pair globally and every adjacent pair locally, then compares the totals. That takes quadratic time and is useful as an independent oracle. Merge counting reduces the global total to O(n log(n+1)) time, but still computes more than the yes/no property needs. The prefix scan takes O(n) time and O(1) auxiliary storage with no sorting or allocation.

A permutation-specific displacement criterion is another route, but it needs its own proof and domain assumptions. It is not a required second stage after this scan. The prefix-maximum proof above directly answers the absence of nonlocal inversions and does not depend on silently importing that criterion.

The [standalone class](../native/ideal-775/Solution.java) passes 8000 seeded independent global/local enumerations. JUnit separately checks both official examples, length 100000 identity, adjacent-swapped blocks and a permutation containing a far inversion. For revision, explain why local inversions may exist in a true answer. Compare this existence question with the exact long total in the [main note](../notes/14-count-inversions.md).
