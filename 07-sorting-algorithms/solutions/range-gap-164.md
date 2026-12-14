# Maximum Gap, keep boundary summaries instead of sorting

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Practice](../problem-sets/bucket-contract-practice.md)

[LeetCode 164](https://leetcode.com/problems/maximum-gap/) is currently Medium. Return the greatest adjacent difference in sorted order. Native length is 1 through 100000, values are 0 through 1000000000, and the required method is `int maximumGap(int[] nums)`. The problem requires linear time and linear auxiliary space.

## Remove work the output does not need

A sorted-copy baseline finds every neighbor gap in O(n log n) comparison-sorting time and O(n) copied space. Full bucket sort with local insertion can still be quadratic, so it does not meet the required worst-case bound. I need a reason to keep only summaries.

For n at least two and range=max-min greater than zero, the n-1 sorted adjacent gaps sum to range. At least one gap is at least range/(n-1). Let width be ceil(range/(n-1)), computed with long arithmetic. Integer values in one width-sized bucket differ by at most width-1. Thus a maximum gap of at least width cannot lie inside one bucket. Only gaps from the maximum of an occupied bucket to the minimum of the next occupied bucket need inspection.

The number of buckets is floor(range/width)+1, at most n. Keep used, minimum and maximum arrays, distribute every value, then scan occupied buckets in order. Empty buckets are skipped without resetting the last occupied maximum.

## Dry run and proof detail

For `[3,6,9,1]`, min=1, max=9, range=8 and width=3. Buckets are `[1,3]`, `[6]`, `[9]`. Their summaries give gaps 6-3=3 and 9-6=3. The internal first-bucket difference is two, below width. Return three.

The lower-bound argument supplies an actual gap of at least width because integer gaps round the average upward. The internal strict width bound excludes every internal gap from beating it. Examining every consecutive occupied pair therefore includes the winning gap. No probabilistic distribution assumption is needed.

## Boundaries and cost

Return zero before dividing when n is less than two or max equals min. Widen before range subtraction and before adding n-2 for the ceiling formula. Each input visits one bucket and at most n buckets are scanned, giving O(n) worst-case time and O(n) extra storage. Native maximum answer is at most 1000000000, so the returned int is safe. Negative keys are outside this native contract, although widened offset arithmetic would still be needed in a generalized version.

The common mistakes are sorting each bucket unnecessarily, using floor instead of ceiling without changing the proof, dividing by zero on equal input, counting empty buckets as values and initializing a minimum to zero instead of tracking occupancy. This is range bucketing with extremal summaries, not a claim that full sorting became unnecessary in every problem.


![Diagram: range-gap-164](../diagrams/range-gap-164.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 3, 6, 9, 1<br/>Range 8, three sorted gaps"] --> B["Width ceil(8/3) = 3<br/>Internal differences at most 2"]
 B --> C["Bucket summaries<br/>[min 1, max 3] [min 6, max 6] [min 9, max 9]"]
 C --> D["Cross gaps: 6-3 and 9-6<br/>Both equal 3"]
 D --> E["Return 3<br/>No local sort or probability model"]
```

</details>

## Java implementation

```java
class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int min = nums[0], max = nums[0];
        for (int value : nums) { min = Math.min(min, value); max = Math.max(max, value); }
        long range = (long) max - min;
        if (range == 0) return 0;
        long width = (range + n - 2) / (n - 1);
        int count = (int) (range / width + 1);
        int[] low = new int[count], high = new int[count];
        boolean[] used = new boolean[count];
        for (int value : nums) {
            int b = (int) (((long) value - min) / width);
            if (!used[b]) { low[b] = high[b] = value; used[b] = true; }
            else { low[b] = Math.min(low[b], value); high[b] = Math.max(high[b], value); }
        }
        long best = 0;
        int previous = min;
        for (int b = 0; b < count; b++) if (used[b]) {
            best = Math.max(best, (long) low[b] - previous);
            previous = high[b];
        }
        return (int) best;
    }
}
```

Read the [main note](../notes/09-bucket-sort.md) for the complete distribution and local-sort pipeline. Local oracle checks establish behavior within the tested domains, not online judge acceptance.
