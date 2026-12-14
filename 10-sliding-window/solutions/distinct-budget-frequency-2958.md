# Frequency 2958 caps copies of every value

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Contract and contrast

Official Medium [Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/) allows n 1 through 100000, values 1 through 1000000000, and 1 <= K <= n. Every value may occur at most K times. This is not an at-most-K distinct problem: many different values can all fit when each occurs once.

## Baseline and optimized proof

A per-start map can extend until some frequency exceeds K, with expected quadratic worst-case work. In the optimized scan, the old window is valid. Adding one value changes only its own frequency. Therefore only the incoming value can newly violate the cap. Expire left copies until its count is at most K; other counts only decrease. Remove zero keys to keep state equal to live support.

Every expired start had too many incoming copies and cannot become valid merely through right extension. The first valid start gives the longest valid suffix, so comparing suffix lengths is enough. The incoming count never becomes null inside the while condition under official K>=1: repair stops with at least one incoming copy still present. Do not silently widen that native contract to K 0 without changing the loop.

Official examples return 6 for [1, 2, 3, 1, 2, 3, 1, 2], K 2; 2 for alternating 1 and 2 with K 1; and 4 for seven 5 s with K 4. In the last example, expire only enough old 5 s to keep four copies.

## Costs and limits

Expected time O(n); each position enters and leaves at most once. There may be n types, so auxiliary map space isO(n), notO(K). With K 1, an all-distinct array keeps every key. Input is read-only. Avoid direct addressing up to 1000000000. Official K is positive; the reusable distinct-budget API's zero policy is a different contract.

## Original ordinary Java class

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            int incoming = nums[right];
            counts.put(incoming, counts.getOrDefault(incoming, 0) + 1);
            while (counts.get(incoming) > k) {
                int old = nums[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

The matching packaged adapter and independent checks use the same method body. These are local validations, not an online verdict. Return to the [practice route](../problem-sets/distinct-budget-practice.md).

## Visual explanation

![Diagram: Frequency 2958 caps copies of every value](../diagrams/distinct-budget-frequency-2958.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before expansion every key fits its copy cap"] --> B
 B["Only incoming key gains a copy"] --> C
 C["Expire while incoming copies exceed K"] --> D
 D["Other counts only decrease"] --> E
 E["Retain longest valid suffix length"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-frequency-2958.mmd).
