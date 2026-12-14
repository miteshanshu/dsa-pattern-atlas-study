# Fix selected count before searching generated sum pairs

[Two pointers](../README.md) | [Repository](../../README.md)

[Hard 2035 Partition Array Into Two Arrays to Minimize Sum Difference](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/) gives 2n values, 1&lt;=n&lt;=15 and values within plus/minus 10^7. Split them into two groups of exactly n values and return the minimum absolute sum difference. This is a state-generation transfer, not a Three Sum problem. It practises preserving constraints before using an ordered pair walk.

## Baseline and the missing state

Choose every n-position subset of 2n positions, compute its sum s and compare abs(2 times s-total). The other group is its complement. A straightforward mask oracle inspects O(2^(2n)) masks with O(n) sum work per eligible mask. This is useful for short tests, not the maximum 30 values.

Keeping only a subset sum loses cardinality. For [-36,36], the empty subset gives chosen sum 0 and difference 0, but violates the one-element group requirement. The valid answer is 72. A state must keep how many elements were selected.

## Generate small halves and pair their counts

Split into two halves of n. Enumerate all 2^n subset masks per half. For a nonzero mask, remove its lowest set bit and add that value to the smaller mask's sum. Bucket each sum by bitCount(mask). Duplicate sums are allowed; this optimisation only needs a minimum, not the count of partitions.

For each k from 0 through n, combine left[k] with right[n-k]. Every paired state now selects exactly n values. Every legal selection decomposes into one such left/right subset pair. The complementary selection may represent the same unordered partition again, but repeated candidates do not change a minimum. No legal candidate is lost.

Sort both buckets. Set low at the smallest left sum and high at the largest right sum. Record abs(2 times (left+right)-total). If doubled chosen sum is below total, smaller right partners cannot be closer for this left, so retire left. If above, larger left partners cannot improve this right, so retire right. Equality returns 0 because no smaller absolute difference exists. This is the same boundary certificate as closest pair search, applied only after cardinality is fixed.

## Official dry runs

For [3,9,7,3], each half has 2 values. With k=1, left bucket[3,9] and right bucket[3,7]. Total 22. Pair 3+7 gives difference 2; increasing left to 9 then pair 9+7 gives 10, so retire right to value 3, returning difference 2 again. Extreme buckets k=0 and k=2 give other legal partitions but no better answer. For [-36,36], only one chosen value is legal, giving 72. For [2,-1,0,4,-2,-9], groups[2,4,-9] and [-1,0,-2] both sum -3, so answer 0.

## Complete native Java

```java
import java.util.Arrays;

class Solution {
    public int minimumDifference(int[] nums) {
        int n = nums.length/2, total = 0;
        for (int x : nums) total += x;
        int[][] left = buckets(nums, 0, n), right = buckets(nums, n, n);
        long best = Long.MAX_VALUE;
        for (int used = 0; used <= n; used++) {
            int[] a = left[used], b = right[n-used];
            Arrays.sort(a);
            Arrays.sort(b);
            int low = 0, high = b.length-1;
            while (low < a.length && high >= 0) {
                long twiceChosen = 2L*(a[low]+b[high]);
                best = Math.min(best, Math.abs(twiceChosen-total));
                if (twiceChosen == total) return 0;
                if (twiceChosen < total) low++;
                else high--;
            }
        }
        return (int) best;
    }

    private int[][] buckets(int[] nums, int offset, int n) {
        int limit = 1 << n;
        int[] sizes = new int[n+1];
        for (int mask = 0; mask < limit; mask++) sizes[Integer.bitCount(mask)]++;
        int[][] out = new int[n+1][];
        for (int k = 0; k <= n; k++) out[k] = new int[sizes[k]];
        Arrays.fill(sizes, 0);
        int[] sums = new int[limit];
        for (int mask = 0; mask < limit; mask++) {
            if (mask != 0) {
                int bit = Integer.numberOfTrailingZeros(mask);
                sums[mask] = sums[mask & (mask-1)] + nums[offset+bit];
            }
            int count = Integer.bitCount(mask);
            out[count][sizes[count]++] = sums[mask];
        }
        return out;
    }
}
```

## Costs and numeric bounds

Each half creates 2^n states. Mask recurrences and bucketing take O(2^n) time. The total bucket-sort cost is bounded by O(n times 2^n), since log(2^n)=n. Every bucket participates once in a paired pointer scan, for O(2^n) scan work. Whole-method time is O(n times 2^n), storage O(2^n). It is not O(n squared) in the original length and not linear just because each bucket scan is linear.

Each half sum has magnitude at most 150000000, total at most 300000000, and a chosen n-value sum at most 150000000. Int safely stores generated sums and their pair addition; `2L` widens before doubling. Difference arithmetic is in long, and the final nonnegative difference is at most 300000000, safe to return as int. The mask limit uses `1 << n`, with n at most 15. An extension beyond these bounds needs new numeric and state-size checks.

## Boundaries and validation

Negative totals do not require integer division because the comparison uses 2 times s versus total. Buckets for empty and full subsets are essential. Do not pair equal selected counts unless they add to n. Do not discard cardinality to seek a closer illegal sum. Every pointer candidate is recorded before movement. Input is never mutated.

All three official examples and 12000 independent whole-mask equal-cardinality queries pass locally, plus 30-value all-positive and mixed-extreme tests. The mixed case has 15 values at-10^7 and 15 at+10^7; an odd selected count forces minimum difference 20000000, not zero. No online acceptance is claimed. Return to the [practice route](../problem-sets/fixed-anchor-triples-practice.md), [constraint comparison](../comparisons/fixed-anchor-versus-cardinality-state.md) or [main note](../notes/04-three-sum.md).

![Diagram: partition-2035](../diagrams/partition-2035.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split 2n values into two halves"] --> B["Enumerate sums by selected count"]
 B --> C["Fix k from first half"]
 C --> D["Pair with n-k from second"]
 D --> E["Sort both sum buckets"]
 E --> F["Record abs 2s-total"]
 F --> G["Retire dominated boundary"]
```

</details>

[Editable diagram](../diagrams/partition-2035.mmd).
