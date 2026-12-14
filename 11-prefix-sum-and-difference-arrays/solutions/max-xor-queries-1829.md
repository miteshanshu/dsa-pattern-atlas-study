# Solution: Maximum XOR for Each Query (1829)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1829](../diagrams/xork-solution-1829.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["total = XOR of the whole array"] --> B
 B["k = total ^ full mask"] --> C
 C["Remove the last value by XORing it out"] --> D
 D["Repeat for each query"]
```

</details>


## Problem and contract

[Problem 1829](https://leetcode.com/problems/maximum-xor-for-each-query/) gives a sorted array `nums` of non-negative integers below `2^maximumBit` and asks, `n` times: find `k < 2^maximumBit` that maximizes the XOR of the current array with `k`, then remove the last value. Official examples: `[0,1,1,3]` with `maximumBit = 2` gives `[0,3,2,3]`, `[2,3,4,7]` with `3` gives `[5,2,6,5]`, and `[0,1,2,2,5,7]` with `3` gives `[4,3,6,4,6,7]`. Official constraints: `1 <= n <= 10^5`, `1 <= maximumBit <= 20`.

## Approach

Every value is below `2^maximumBit`, so the running XOR `total` is too, and the best possible `total ^ k` is the full mask `2^maximumBit - 1`. That best is always reachable with `k = total ^ mask`, which is itself below `2^maximumBit`. Removing the last value needs no rescan: XOR is its own inverse, so folding the removed value into `total` takes it out. One pass answers every query from the end.

## Native code

```java
/** Standalone solution: for each query, the k below 2^maximumBit that maximizes the running XOR, removed from the end by the self-inverse. */
public final class MaxXorQueries {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int mask = (1 << maximumBit) - 1;
        int total = 0;
        for (int v : nums) total ^= v;
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            answer[i] = total ^ mask;
            total ^= nums[nums.length - 1 - i];
        }
        return answer;
    }
}
```

## Complexity

O(n) time, O(1) extra space beyond the answer.

## What was tested

The official examples above. Against a brute force over every `k` on 3000 random sorted arrays with small `maximumBit`, on 30,000 independently checked cases from a separate harness, and on a full-length sorted array of 100,000 values with `maximumBit = 20` against the main class.

## Mistakes to avoid

- Rebuilding the total after every removal, which turns the answer quadratic.
- Searching for the best `k`; the full mask is always reachable, so `k = total ^ mask` is the answer.
- Forgetting that the removed value comes out with one more XOR, not with subtraction.

## A dry run on 0 1 1 3 with maximumBit 2

`total = 3`, mask `3`. Answer `3 ^ 3 = 0`, fold out `3`: `total = 0`. Answer `0 ^ 3 = 3`, fold out `1`: `total = 1`. Answer `1 ^ 3 = 2`, fold out `1`: `total = 0`. Answer `0 ^ 3 = 3`. The official `[0, 3, 2, 3]`.
