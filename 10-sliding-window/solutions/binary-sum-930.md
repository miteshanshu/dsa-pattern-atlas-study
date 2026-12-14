# 930 keeps zero-sum windows instead of discarding them

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Official contract and recognition

[930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/) is Medium. Count nonempty contiguous ranges with sum goal. Bounds are n at most 30,000, values zero or one, and goal zero through n. The native assumes this binary domain. It is not a general signed-sum algorithm. No online verdict is claimed.

## Baseline and optimized choice

The baseline fixes a start and extends an end, maintaining the sum and counting equality. It costs O(n squared) time with O(1) extra memory. Because every value is nonnegative, an over-budget start cannot become valid on extension. Removing a prefix cannot increase its sum. Count all suffixes under each threshold, then subtract atMost(goal-1) from atMost(goal). The count partition and safe-discard proof are separate steps.

## Original native implementation

```java
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return Math.toIntExact(atMost(nums, goal) - atMost(nums, goal - 1));
    }

    private long atMost(int[] nums, int limit) {
        if (limit < 0) return 0;
        int left = 0, sum = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > limit) sum -= nums[left++];
            total += right - left + 1;
        }
        return total;
    }
}
```

The [native source](../native/binary-sum-930/Solution.java) compiles independently. Its [adapter](../src/main/java/atlas/window/practice/exactdistinct/BinarySum930.java) differs only in package/class declaration. The [tests](../src/test/java/atlas/window/ExactDistinctPracticeTest.java) sum every positional range independently, including zero goals.

## Dry run

For [1, 0, 1, 0, 1], goal 2, at-most-two contributions are 1, 2, 3, 4, 4, totaling 14. At-most-one contributions are 1, 2, 2, 3, 2, totaling 10. Difference four counts exactly-sum-two ranges. At the last read, dropping the first 1 is sufficient for at most two; at most one must also pass the zero and next 1.

For [0, 0, 0, 0, 0] and goal zero, atMost(0) adds 1, 2, 3, 4, 5. atMost(-1) returns zero. The answer is 15. Returning zero for every limit less than or equal to zero would erase this entire case.

## Correctness and costs

After repair, every suffix starting at or after left has sum at most the threshold. Any earlier discarded start had excess nonnegative sum and extension cannot reduce it. The contribution therefore counts precisely the valid starts at that right. Subtracting nested cumulative sets leaves exact equality. Each pointer advances at most n times, giving O(n) time for two calls and O(1) auxiliary space. Totals use long and final conversion is checked. At official maximum n, at most 450,015,000 nonempty ranges fit int.

## Failures, alternatives and revision

For [2, -2] and at-most-sum zero, discarding the first 2 loses a start that later becomes valid. Use a different method for signed sums, such as a suitable prefix-frequency exact counter. This practice does not complete later source rows on exact sums. Explain why zeros create multiple starts without increasing sum, and why the negative-limit guard must be strict. Compare [odd budgets](odd-subarrays-1248.md) and the [counting choices](../comparisons/exact-distinct-counting-choices.md).

## Visual explanation

![Diagram: 930 keeps zero-sum windows instead of discarding them](../diagrams/binary-sum-930.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Binary nonnegative values"] --> B["At most goal"]
 A --> C["At most goal-1"]
 B --> D["Count every valid suffix"]
 C --> D
 D --> E["Subtract for exact sum"]
 E --> F["goal zero keeps all-zero ranges"]
 F --> G["Only negative limit returns zero immediately"]
```

</details>
