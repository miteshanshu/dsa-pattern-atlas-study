# 209: shortest positive range

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified model and baseline

[Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) is Medium. The full official statement gives 1<=n<=100000, 1<=nums[i]<=10000 and 1<=target<=10^9. Return the minimum nonempty sufficient length or 0. Its three examples return 2, 1, 0. The follow-up asks an O(n log n) solution as well.

Enumerating every start and end with a running total costs O(n squared) time. Positive values let each start stop at its first sufficient end, but there can still be quadratic work. Direct window shares the right frontier instead.

## Correctness

After adding right, record every sufficient range before removing left. A retired start has already produced a range no longer than any future range from it. When the remainder becomes insufficient, removing positive values cannot repair it, so later starts ending here fail too. Every optimum is inspected now or beaten by a previously recorded range. The minimum update preserves the answer.

## Original native Java 17

```java
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, best = 0;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                int length = right - left + 1;
                if (best == 0 || length < best) best = length;
                sum -= nums[left++];
            }
        }
        return best;
    }
}
```

## Cost and mistakes

Right enters n values and left removes at most n, giving O(n) time and O(1) auxiliary space in this native implementation. It does not copy or mutate input. The checked teaching core has different ownership and validation costs. Long accumulation makes the numeric choice explicit even though the official maximum total is 10^9.

Do not shrink only once, use > instead of >=, or return an unconverted sentinel. This class trusts positive official values and target, not the wider target-zero API. See the [prefix lower-bound alternative](../patterns/target-prefix-lower-bound.md) for the follow-up and its duplicate-prefix-safe wider contract. Local official examples and independent range enumeration are checked. No online verdict is claimed.

[Practice route](../problem-sets/target-sum-practice.md) | [Source lesson](../notes/12-smallest-subarray-with-sum-target.md)

## Visual explanation

![Diagram: 209: shortest positive range](../diagrams/target-minimum-209.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Positive input and target"] --> B
 B["Add right into long sum"] --> C
 C["Record every sufficient length"] --> D
 D["Remove left and test again"] --> E
 E["Keep smallest length"] --> F
 F["Return 0 if no range was seen"]
```

</details>

[Diagram source](../diagrams/target-minimum-209.mmd) | [Sliding Window](../README.md)
