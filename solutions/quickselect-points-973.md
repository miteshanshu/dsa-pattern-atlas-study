# Select whole points by squared distance

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Keep the record with its key

[LeetCode 973](https://leetcode.com/problems/k-closest-points-to-origin/) is Medium in the checked official statement. It asks for k points nearest the origin, in any order. Coordinates lie between -10000 and 10000, and the answer is unique except for order. The method returns points, not their distances.

Read [Quickselect](../07-sorting-algorithms/notes/15-quickselect.md), [rank intervals](../patterns/one-active-rank-interval.md) and arrays first. The library's scalar selection shows the interval proof. Here each swap moves a complete point row. Comparing only a sorted distance array and then using its positions in the unsorted point array would mix up payloads.

![Diagram: rank-973](../07-sorting-algorithms/diagrams/rank-973.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Points: 1,3 and -2,2<br/>Need one nearest"] --> B["Squared keys: 10 and 8<br/>Swap whole records by key"]
 B --> C["Select ascending rank zero"]
 C --> D["Copy exactly one point<br/>Return -2,2 without input aliasing"]
```

</details>

## Derive the key and the boundary

Squared distance is `x*x + y*y`. Square root preserves order for nonnegative inputs, so calculating it would not change which points are nearest. Widen before multiplication. The code uses long arithmetic and explicitly checks the official coordinate domain; it does not claim support for every pair of signed-int coordinates, whose combined squares could exceed long's range.

Sorting points by this key is an O(n log(n+1)) baseline. A size-k max-heap keeps the k smallest keys in O(n log(k+1)) time with O(k) retained records. Selection instead partitions the finite array around a distance pivot until rank `k-1` lies in an equal band. Copy the first k records, not all records at most the boundary distance, because a generalized tied boundary may contain too many.

The implementation clones the outer array before rearrangement, reads original coordinate rows without modifying them and clones every returned row. This preserves input values and avoids result aliasing. It uses O(n+k) allocated storage including working outer references and the returned coordinates. When k = n, it skips partitioning but still validates and copies.

## Complete native Java

```java
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        java.util.Objects.requireNonNull(points, "points");
        if (k < 1 || k > points.length) throw new IllegalArgumentException("invalid count");
        // Own the outer array. Coordinates are read, never changed; result rows are cloned.
        int[][] work = points.clone();
        for (int[] point : work) {
            if (point == null || point.length != 2) throw new IllegalArgumentException("invalid point");
            if (point[0] < -10000 || point[0] > 10000 || point[1] < -10000 || point[1] > 10000)
                throw new IllegalArgumentException("coordinate outside problem domain");
        }
        int lo = 0, hi = work.length, target = k - 1;
        while (lo < hi && k < work.length) {
            long pivot = squared(work[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)]);
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                long score = squared(work[i]);
                if (score < pivot) swap(work, lt++, i++);
                else if (score > pivot) swap(work, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else break;
        }
        int[][] answer = new int[k][];
        for (int i = 0; i < k; i++) answer[i] = work[i].clone();
        return answer;
    }
    private static long squared(int[] p) { return (long) p[0] * p[0] + (long) p[1] * p[1]; }
    private static void swap(int[][] a, int i, int j) { int[] p = a[i]; a[i] = a[j]; a[j] = p; }
}
```

The [native class](../07-sorting-algorithms/native/quick-points-973/Solution.java) and [package/class-only adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/nativeadapters/QuickPoints973.java) have the checked official signature.

## Trace, correctness and boundaries

For `[[1, 3], [-2, 2]]`, the scores are 10 and 8. With k = 1, target is 0. Pivot score 10 partitions the score-8 point to its left, so target stays left. The selected prefix is `[[-2, 2]]`. For `[[3, 3], [5, -1], [-2, 4]]`, scores 18, 26 and 20 make the nearest two `[3, 3]` and `[-2, 4]`, in either order.

The partition inequalities use score rather than coordinates, and each payload moves with its score source. Once the boundary is selected, every prefix score is at most every suffix score. That is exactly the nearest-k condition. Sorting within the prefix is unnecessary. Expected time is O(n) under uniform random pivots, worst O(n²), plus O(n) validation and O(k) output copying.

Reject null, invalid k, malformed rows and coordinates outside the declared domain. Equal distances and duplicate point records work for a generalized exact-k contract even when the official unique-answer condition excludes an ambiguous boundary. The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/RankSelectionTest.java) compare score multisets, not one arbitrary order, and check that changing an output row does not change input. Both official examples and 8000 isolated native cases are covered. Explain why long multiplication must happen before addition and why returning every tied record is not exact-k. [Practice set](../07-sorting-algorithms/problem-sets/quickselect-practice.md).
