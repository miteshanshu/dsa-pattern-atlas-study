# 643, Maximum Average Subarray I

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Contract and recognition

[Official Easy problem](https://leetcode.com/problems/maximum-average-subarray-i/) asks for a maximum average over exactly k consecutive elements. It permits negative values, uses 1<=k<=n<=100,000 and values within +/-10,000. Return double with calculation error below 1e-5. The native method is `findMaxAverage(int[] nums, int k)`.

All candidate denominators equal the same positive k. If one sum is larger, its average is larger. I therefore compare integer sums and divide only after finding the best one. This would not directly rank averages of different lengths.

## Rebuild first, then remove the repeated work

A baseline loops over starts 0 through n-k, adds k elements for each start and keeps the largest sum. It is correct because it visits every permitted block. Its time is Theta((n-k+1)&#42;k) and its working storage is O(1). A maximum-only answer does not require storing every block sum.

Adjacent candidates share k-1 contributions. Build the first sum once and initialize best from that real block. Each slide subtracts one outgoing value and adds one incoming value. Updating best after each completed slide keeps the maximum among the blocks observed so far.

## Correctness

Initialization gives the exact first block sum. Removing the old left contribution and adding the incoming contribution gives the exact next block sum. Starts advance once through n-k, so every candidate is inspected. After each observation, best is the maximum of all sums seen so far. At exhaustion it is the maximum candidate sum. Dividing by positive k preserves the same maximizing candidate and produces the requested average.

## Native Java 17

The method checks null and fitting positive width. The official numerical domain is the problem contract, not a promise to validate every judge constraint at runtime. The [packaged adapter](../src/main/java/atlas/window/adapters/p643/MaximumAverage643.java) changes only package and class declarations from this [ordinary judge file](../native/average-643/Solution.java).

```java
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k <= 0 || k > nums.length) throw new IllegalArgumentException("invalid width");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        long best = sum;
        for (int right = k; right < nums.length; right++) {
            sum -= nums[right - k];
            sum += nums[right];
            best = Math.max(best, sum);
        }
        return (double) best / k;
    }
}
```

## Complete dry run

For [1,12,-5,-6,50,3], k=4, the first sum is 2. It initializes best to 2. Remove 1 and add 50 to get 51, so best becomes 51. Remove 12 and add 3 to get 42, leaving best 51. There are three candidates, matching n-k+1. The return is 51.0/4=12.75.

For [-5,-3], k=1, initialization gives -5 and the slide gives -3. The result is -3.0. A default best of zero would return an impossible average. For [5], k=1, there is one observation and the result is 5.0.

## Costs and common mistakes

Initialization costs k additions and sliding costs n-k constant-time updates. Total time is Theta(n) for fitting width. Numeric working storage is O(1) and the scalar return needs O(1) output space. Input is unchanged. This method does not allocate the O(n-k+1) sum array returned by the general teaching template.

Use `(double) best / k`, not integer division assigned into double afterward. Avoid int subtraction before widening. Do not omit the first initialized block or inspect a partial warmup block. Negative values do not call for shrinking the width.

The separate native file was compiled and checked locally against independently rebuilt sums. The [practice tests](../src/test/java/atlas/window/FixedWindowPracticeTest.java) include the official examples and signed boundaries. No online acceptance is claimed. For revision, explain why fixed denominator matters and why a long accumulator does not fix an already-overflowed int subexpression. Continue with [1343](average-threshold-1343.md) to change the reduction from max to count.

## Visual reasoning

![Diagram: 643, Maximum Average Subarray I](../diagrams/average-643.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1,12,-5,-6]<br/>sum 2, best 2"] -->|remove 1, add 50| B["[12,-5,-6,50]<br/>sum 51, best 51"]
 B -->|remove 12, add 3| C["[-5,-6,50,3]<br/>sum 42, best 51"]
 C --> D["Same positive denominator 4<br/>return 51.0 / 4 = 12.75"]
```

</details>

[Editable diagram](../diagrams/average-643.mmd).
