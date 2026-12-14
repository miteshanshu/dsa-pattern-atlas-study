# 1248 counts odd occurrences, not odd types

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Official contract and recognition

[1248. Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) is Medium. A nice subarray has exactly K odd numbers. Bounds are n at most 50,000, positive values at most 100,000 and positive K at most n. Repeated odd values count repeatedly. The native assumes official inputs; no online verdict is claimed.

## Baseline and transformation

Fix a start and extend the end while maintaining the number of odd occurrences. Add one for each equality. This is O(n squared) time and O(1) extra memory. Odd contributions are zero or one, so the number in a range cannot increase when its prefix is removed. An at-most-odd window has a safe discard proof. Subtract atMost(K-1) from atMost(K).

For a fixed right, after repair, all starts from left through right have at most the limit. Earlier starts were discarded with too many odd occurrences and cannot become valid by extending right. Add right-left+1. Even incoming values can create several new valid ranges without changing the odd count.

## Original native implementation

```java
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return Math.toIntExact(atMost(nums, k) - atMost(nums, k - 1));
    }

    private long atMost(int[] nums, int limit) {
        if (limit < 0) return 0;
        int left = 0, odd = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            odd += nums[right] & 1;
            while (odd > limit) odd -= nums[left++] & 1;
            total += right - left + 1;
        }
        return total;
    }
}
```

The [native file](../native/odd-subarrays-1248/Solution.java) compiles separately. The [packaged adapter](../src/main/java/atlas/window/practice/exactdistinct/OddSubarrays1248.java) matches after package/class changes. The [tests](../src/test/java/atlas/window/ExactDistinctPracticeTest.java) recount parity in every candidate range.

## Dry run and correctness

For [1, 1, 2, 1, 1], K 3, the odd-count sequence is 1, 1, 0, 1, 1. At-most-three contributions are 1, 2, 3, 4, 4, totaling 14. At-most-two contributions are 1, 2, 3, 3, 3, totaling 12. Difference two counts the ranges starting 0 and ending 3, and starting 1 and ending 4. The unchanged set partition isolates equality; the parity-window proof justifies computing the cumulative counts this way.

## Cost and edge cases

Each index enters and leaves once per helper call. Two calls take O(n) time and O(1) auxiliary space. All-even arrays contribute zero for official positive K. Long totals safely handle counts and Math.toIntExact checks the final result. The official maximum of 50,000 permits at most 1,250,025,000 nonempty ranges, fitting int. The private helper returns zero for negative limits. This does not widen the public official contract.

## Common mistakes and revision

Do not count distinct odd values with a map. Do not move left only once when excess odd occurrences remain. Keep zero-valued contributions from even numbers; they still create positional ranges. Explain why [2, 2, 2, 1, 2, 2, 1, 2, 2, 2] with K 2 gives 16 through four starts and four ends. Compare [binary sums](binary-sum-930.md), where zero weights cause the same multiplicity effect.

## Visual explanation

![Diagram: 1248 counts odd occurrences, not odd types](../diagrams/odd-subarrays-1248.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Value parity: odd one, even zero"] --> B["Maintain odd occurrence total"]
 B --> C["Count at most K odd"]
 B --> D["Count at most K-1 odd"]
 C --> E["Subtract cumulative counts"]
 D --> E
 E --> F["Same odd value twice still contributes twice"]
```

</details>
