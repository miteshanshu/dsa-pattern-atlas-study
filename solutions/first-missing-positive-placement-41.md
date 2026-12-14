# Place valid positive values without a minimum scan

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Place valid positive values without a minimum scan](diagrams/first-missing-positive-placement-41.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 4 -1 1"] --> B["Place 3 at index 2
-1 4 3 1"]
 B --> C["Place 4 at index 3
-1 1 3 4"]
 C --> D["Place 1 at index 0
1 -1 3 4"]
 D --> E["First mismatch at index 1
Return missing value 2"]
```

</details>

[Editable diagram](diagrams/first-missing-positive-placement-41.mmd) | [SVG](diagrams/first-missing-positive-placement-41.svg)

[Official Hard 41](https://leetcode.com/problems/first-missing-positive/) requires O(n) time and O(1) auxiliary space. n is 1 through 100000 and values span all signed 32-bit ints. The exact starter is `public int firstMissingPositive(int[] nums)` in `class Solution`. This is a separate value-to-index placement extension. Ordinary selection sorting does not meet its bound. No online acceptance is claimed.

## Baselines and the useful observation

Testing 1,2,... against every array element is quadratic. A HashSet gives expected linear time but linear extra space. Sorting then finding a gap is too slow for the stated linear requirement. I need to use the array itself without fully sorting arbitrary values.

Among n entries, if every value 1 through n appears then the answer is n+1; otherwise the answer is one of those n values. Thus only 1..n need homes. Give valid value v the destination v-1. Ignore nonpositive and oversized values. If the destination already contains v, do not swap. That guard handles duplicates and guarantees progress.

## Exact original native Java

```java
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int value = nums[i];
                nums[i] = nums[value - 1];
                nums[value - 1] = value;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
```

## Progress proof and trace

Every successful swap places a valid value v into its own slot v-1, which did not already contain v. It cannot displace a correctly placed different value because a correct value at that slot would itself be v. A correct home is never lost. There are at most n homes, so across every while loop combined there are at most n successful swaps. Failed range or duplicate tests only advance the outer scan. Total placement time is O(n), not O(n^2) merely because a while loop is nested inside a for loop.

For [3,4,-1,1], i=0 places 3 at index 2, giving [-1,4,3,1]. -1 is invalid, so advance. i=1 places 4 at index 3, giving [-1,1,3,4]. The new value 1 at i=1 still needs a home, so stay at i=1 and exchange it with index 0, giving [1,-1,3,4]. The remaining valid homes already match. The final scan finds nums[1]!=2 and returns 2.

After placement, any present v in 1..n has a correct home. If a copy was stopped by the duplicate guard, its home was already occupied by v. Therefore the first mismatching index i names the smallest missing positive i+1. If all n homes match, return n+1.

## Boundaries and safe indexing

The test order matters. Evaluate nums[i]>=1 and nums[i]<=n before nums[nums[i]-1]. This avoids negative and oversized indices, including Integer.MIN_VALUE and Integer.MAX_VALUE. Only then subtract 1. For [1,1], the second 1 sees an equal destination and stops instead of swapping forever. For all negatives return 1. For [1,2,0] return 3. The maximum possible answer n+1 fits int under n<=100000.

The function mutates nums, uses only a few local ints, and returns one int. Time is O(n), auxiliary space O(1). It is not stable and does not preserve irrelevant input order. Null and empty arrays are outside the official input contract, so no extra judge promise is inferred from incidental behavior. An independent presence-set oracle is used only in tests, not in the submitted method's auxiliary-space claim.

See [practice](../problem-sets/selection-sort-practice.md) for progressive hints and [distant placement](../patterns/distant-swap-placement.md) for the distinction between a safe known destination and selection's scanned minimum. This complete extension does not mark any later cyclic-placement source row reviewed.
