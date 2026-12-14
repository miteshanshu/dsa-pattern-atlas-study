# Kth largest by a three-way rank boundary

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Count duplicate positions

[LeetCode 215](https://leetcode.com/problems/kth-largest-element-in-an-array/) is Medium in the checked official statement. It asks for kth largest in sorted order, not kth distinct. For `[3, 2, 3, 1, 2, 4, 5, 5, 6]` with k = 4, ascending rank is 9 - 4 = 5 and the answer is 4. The two 5s occupy two positions.

Read [Quickselect](../07-sorting-algorithms/notes/15-quickselect.md) and its [equal-band proof](../patterns/three-region-rank-partition.md) first. The existing [heap adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/boundedselection/Solution.java) stays unchanged. This new native class is an alternative implementation, not a replacement or a second processing stage.

![Diagram: rank-215](../07-sorting-algorithms/diagrams/rank-215.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n equals 6, kth largest k equals 2"] --> B["Ascending target is 6 minus 2<br/>Index 4"]
 B --> C["Partition and keep target interval"]
 C --> D["Equal band contains index 4<br/>Return 5"]
```

</details>

## Baseline and selection

Sorting a clone takes O(n log(n+1)) time plus copy storage and returns `sorted[n-k]`. A size-k min-heap takes O(n log(k+1)) time and O(k) space and handles a stream. For a fixed mutable array, selection avoids establishing a full order.

Convert target to `nums.length - k`. Choose a uniform random index in `[lo, hi)` and copy its value as pivot. Partition into values below, equal to and above pivot. If target is below the equal band, keep the left side. If target is at or beyond the band's exclusive end, keep the right side. Otherwise return the value at target. The target remains absolute.

The equal band occupies its final sorted ranks even though both strict sides are unsorted. Each continuation discards a nonempty band, so the interval shrinks. This proves termination and rank correctness without assuming balanced pivots. Randomization affects time, not which rank is correct.

## Complete native Java

```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("invalid rank");
        int target = nums.length - k, lo = 0, hi = nums.length;
        while (lo < hi) {
            int pivot = nums[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)];
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                if (nums[i] < pivot) swap(nums, lt++, i++);
                else if (nums[i] > pivot) swap(nums, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else return nums[target];
        }
        throw new AssertionError();
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }
}
```

The [package-free class](../07-sorting-algorithms/native/quick-rank-215/Solution.java) matches the official method signature. Its [adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/nativeadapters/QuickRank215.java) changes only package/class naming for JUnit. It mutates nums. The reusable library offers a preserving wrapper when mutation is not allowed.

## Dry run and costs

For `[3, 2, 1, 5, 6, 4]`, k = 2 means target 4. An illustrative pivot 4 gives regions with values `{3, 2, 1}`, `{4}` and `{5, 6}`. Target 4 lies in the right interval. A later pivot 5 places an equal band containing index 4, so return 5. Exact swap order and pivot choices may vary. The rank argument does not depend on that order.

Expected time is O(n) under uniform pivot choices; worst time is O(n²). The iterative method has O(1) auxiliary state and no recursive target calls. Do not report O(log n) time from the shrinking interval, since each partition scans that interval. Check null, invalid k before mutation, all equal values, ordered arrays, k = 1 and k = n. Direct comparisons avoid an overflowing subtraction comparator.

The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/RankSelectionTest.java) include both official examples and random sort-oracle checks. An isolated native compilation adds 8000 cases. Revision questions are why target is n-k rather than k-1, why duplicates count and why random pivots do not remove the worst case. [Practice set](../07-sorting-algorithms/problem-sets/quickselect-practice.md).
