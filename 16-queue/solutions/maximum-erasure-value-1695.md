[Queue](../README.md) | [Repository root](../../README.md)

# 1695. Maximum Erasure Value

## What the problem asks

An array of positive values is given, and one stretch of it is erased whose values are all distinct. The score is the sum of that stretch, and the question is the largest score possible.

The official contract is at https://leetcode.com/problems/maximum-erasure-value/ and its examples answer `17` and `8`.

## Three hints, in order

- The stretch is a window, and its values must be distinct.
- A repeat is the only thing that can break the rule, so the left edge moves only when a repeat arrives.
- With positive values, the best window ending at a position is the longest one, so a running sum and a set are enough.

## The solution

```java
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int best = 0;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            while (seen.contains(nums[right])) {
                seen.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
            seen.add(nums[right]);
            sum += nums[right];
            best = Math.max(best, sum);
        }
        return best;
    }
```

The left edge only moves forward, so each value enters the set once and leaves it once, which is why the whole pass is linear even though the shrink is a loop.

## What it costs

- One pass over the array, with each index moved at most once at each end.
- A set of at most the window's distinct values.
- No sorting and no prefix table, because the sum is carried along.

## What the tests check

- Both official examples.
- A single value, an array of distinct values and an array where every value repeats.


![Diagram: slide, shrink, record](../diagrams/sw-solution-1695.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slide the right end"]
 A --> B["Shrink the left end"]
 B --> C["Track the best sum"]
```

</details>
