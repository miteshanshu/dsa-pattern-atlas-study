# Bucket Sort

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Separate coarse order from local order

I do not need to compare every pair if values tell me which ordered range they belong to. I first distribute values into coarse ranges. I then sort the values inside each range. Reading the ranges from smallest to largest finishes the order.

These are two different jobs. Distribution establishes order between buckets. Per-bucket sorting establishes order within a bucket. Neither job replaces the other. Hashing into arbitrary slots would lose the order between buckets, and concatenating unsorted buckets would leave local inversions.

Read [counting sort](07-counting-sort.md), [insertion sort](03-insertion-sort.md) and [radix sort](08-radix-sort.md) first. This source row has two mapped techniques, [Value Distribution](../patterns/value-distribution.md) and [Per-Bucket Sorting](../patterns/per-bucket-sorting.md). Each has its own recognition guide, proof and failure conditions. Later Sort by Frequency remains a separate unfinished source row.

![Diagram: 09-bucket-sort](../diagrams/09-bucket-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keys: 42, 7, 38, 7, 91, 15, 30"] --> B["Four ordered value ranges<br/>IDs: 1, 0, 1, 0, 3, 0, 1"]
 B --> C["Stable distribution<br/>[7,7,15] [42,38,30] [] [91]"]
 C --> D["Sort each range locally<br/>[7,7,15] [30,38,42] [] [91]"]
 D --> E["Concatenate ordered ranges<br/>7, 7, 15, 30, 38, 42, 91"]
```

</details>

## Start with a comparison baseline

Sorting a detached copy with insertion sort is a simple baseline. Grow a sorted prefix, shifting larger predecessors right before placing the next key. It works on arbitrary comparable keys. A reverse-ordered input needs n(n-1)/2 shifts, so its worst-case time is O(n squared). An already sorted input takes O(n). A copied result needs O(n) storage.

Bucket sort removes comparisons between values in different ordered ranges. It does not remove the possibility of expensive comparisons inside one crowded range. If reliable worst-case time matters more than exploiting a distribution, [merge sort](04-merge-sort.md) or [heap sort](06-heap-sort.md) is a better starting point.

## Fix the contracts before computing indices

The integer implementation accepts every Java int, leaves input unchanged and returns a new sorted array. `order` returns original positions in stable key order, so payloads can follow those positions. Bucket count must be 1 through 1000000, even for an empty input. Null is rejected. The cap is a resource policy of this implementation, not a theorem about bucket sort or a promise that every permitted allocation fits the available heap.

For nonempty integer input, let min and max be its observed endpoints. Use `range = (long) max - min + 1`, then map key to `((long) key - min) * bucketCount / range`. The integer range is inclusive, so max maps below bucketCount. Long arithmetic must begin before subtraction and multiplication. Full int width gives range 4294967296. With our bucket cap the numerator stays below 4.3 times 10 to the fifteenth, within long.

The normalized double method instead requires finite keys in [0,1). It rejects 1, negatives, infinities and NaN. It accepts both signed zeros and follows Double.compare, so -0.0 sorts before +0.0. The theoretical map is floor(bucketCount*x). A defensive upper clamp contains a floating-point product that rounds up to bucketCount. This repair is for rounding, not permission to accept an out-of-range key.

## Distribute without allocating a list for every record

Count each bucket's occupancy. Prefix sums turn counts into boundaries in one flat output array. Clone the boundaries as write cursors. Scan input from left to right and scatter each original position at its bucket cursor, advancing that cursor once.

This prefix-sum step only finds coarse slices. Unlike counting sort, different keys can share a slice. For `[42,7,38,7,91,15,30]` and four buckets, min is 7 and inclusive range is 85. The scattered original positions are `[1,3,5,0,2,6,4]`, giving values `[7,7,15,42,38,30,91]`. The middle slice is not sorted yet.

Now insertion-sort each slice by key. Shift only when the previous key is strictly larger. Both 7s keep their input order. The finished position order is `[1,3,5,6,2,0,4]`, giving `[7,7,15,30,38,42,91]`. The [worked ledger](../worked-examples/bucket-distribution-ledger.md) shows each boundary and local insertion.

## Why concatenation is globally sorted

The bucket index is monotone in the key. If x is less than y, bucket(x) cannot exceed bucket(y). Therefore every value from a lower-index bucket is at most every value from a higher-index bucket. Each bucket is sorted internally. Every adjacent pair in the concatenation is either inside one sorted bucket or crosses ordered bucket boundaries, so the whole result is sorted.

For stability, equal keys map to the same bucket. Left-to-right scatter preserves their order, and strict-greater insertion never moves an equal key across another equal key. Stability therefore holds for the original-position output. It is an implementation property, not something every bucket sort gets automatically.

## Java implementation

The primitive integer path and normalized-double path use the same count, scatter and local-sort structure. The trace records two snapshots, distributed and locally sorted. It does not save every insertion state. It rejects more than 64 keys or 64 buckets before allocating trace containers. Both outer and inner snapshot lists are detached and immutable. Sorting work is still occupancy-sensitive, while these two snapshots retain O(n+b) values and container references.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Ordered value ranges, stable scattering and stable insertion within each range. */
public final class DistributionBuckets {
    public static final int MAX_BUCKETS = 1_000_000;
    private DistributionBuckets() { }

    /** Returns original positions in stable key order. Input keys stay unchanged. */
    public static int[] order(int[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        int n = keys.length;
        int[] result = new int[n];
        if (n == 0) return result;
        int min = keys[0], max = keys[0];
        for (int key : keys) { min = Math.min(min, key); max = Math.max(max, key); }
        long range = (long) max - min + 1;
        int[] starts = new int[bucketCount + 1];
        for (int key : keys) starts[index(key, min, range, bucketCount) + 1]++;
        for (int b = 1; b <= bucketCount; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone();
        for (int i = 0; i < n; i++) result[next[index(keys[i], min, range, bucketCount)]++] = i;
        for (int b = 0; b < bucketCount; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                int position = result[i], j = i;
                while (j > starts[b] && keys[result[j - 1]] > keys[position]) {
                    result[j] = result[j - 1];
                    j--;
                }
                result[j] = position;
            }
        }
        return result;
    }

    public static int[] sorted(int[] keys, int bucketCount) {
        int[] positions = order(keys, bucketCount);
        int[] result = new int[keys.length];
        for (int i = 0; i < result.length; i++) result[i] = keys[positions[i]];
        return result;
    }

    /** Finite keys in [0,1). Double.compare puts negative zero before positive zero. */
    public static double[] unitSorted(double[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        for (double key : keys) {
            if (!Double.isFinite(key) || key < 0.0 || key >= 1.0)
                throw new IllegalArgumentException("finite key in [0,1) required");
        }
        int[] starts = new int[bucketCount + 1];
        for (double key : keys) starts[unitIndex(key, bucketCount) + 1]++;
        for (int b = 1; b <= bucketCount; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone();
        double[] result = new double[keys.length];
        for (double key : keys) result[next[unitIndex(key, bucketCount)]++] = key;
        for (int b = 0; b < bucketCount; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                double key = result[i];
                int j = i;
                while (j > starts[b] && Double.compare(result[j - 1], key) > 0) {
                    result[j] = result[j - 1];
                    j--;
                }
                result[j] = key;
            }
        }
        return result;
    }

    /** One distribution snapshot and one local-sort snapshot, not every insertion step. */
    public static Trace trace(int[] keys, int bucketCount) {
        Objects.requireNonNull(keys, "keys");
        checkCount(bucketCount);
        if (keys.length > 64 || bucketCount > 64)
            throw new IllegalArgumentException("trace limit is 64 keys and 64 buckets");
        List<List<Integer>> before = new ArrayList<>(), after = new ArrayList<>();
        for (int b = 0; b < bucketCount; b++) { before.add(new ArrayList<>()); after.add(new ArrayList<>()); }
        if (keys.length != 0) {
            int min = keys[0], max = keys[0];
            for (int key : keys) { min = Math.min(min, key); max = Math.max(max, key); }
            long range = (long) max - min + 1;
            for (int key : keys) before.get(index(key, min, range, bucketCount)).add(key);
            for (int position : order(keys, bucketCount))
                after.get(index(keys[position], min, range, bucketCount)).add(keys[position]);
        }
        return new Trace(before, after);
    }

    public record Trace(List<List<Integer>> distributed, List<List<Integer>> locallySorted) {
        public Trace {
            distributed = freeze(distributed);
            locallySorted = freeze(locallySorted);
        }
    }

    private static List<List<Integer>> freeze(List<List<Integer>> rows) {
        Objects.requireNonNull(rows, "rows");
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> row : rows) copy.add(List.copyOf(row));
        return List.copyOf(copy);
    }
    private static int index(int key, int min, long range, int count) {
        // Both subtraction and multiplication happen in long, including the full int range.
        return (int) (((long) key - min) * count / range);
    }
    private static int unitIndex(double key, int count) {
        // Defensive clamp contains an upper-end product rounded to count.
        return Math.min(count - 1, (int) (key * count));
    }
    private static void checkCount(int count) {
        if (count < 1 || count > MAX_BUCKETS)
            throw new IllegalArgumentException("bucketCount must be 1 to " + MAX_BUCKETS);
    }
}
```

## Time comes from occupancy, not the algorithm's name

Let b be bucket count and m_j the number of keys in bucket j. Counting, prefix sums, scattering, scanning bucket headers and assembling output cost O(n+b). Insertion work is bounded by O(sum m_j squared). Total time is O(n+b+sum m_j squared), with O(n+b) auxiliary storage including the returned positions. Even an empty input's double path initializes b counters; the integer path returns early after validating b.

For independent uniform samples in a fixed known interval with b equal-probability buckets, E[sum m_j squared] = n+n(n-1)/b. One proof expands each bucket count as a sum of membership indicators. Each individual indicator contributes probability 1/b. Each ordered pair of distinct independent keys contributes 1/b squared. Summing across b buckets gives the formula. Hence expected time is O(n+b+n squared/b). It is O(n) when b is proportional to n. The expectation is over the input model. The algorithm itself need not make random choices.

Knowing E[m_j]=n/b alone is not enough, because E[m_j squared] is not E[m_j] squared. Uneven probability mass increases collisions. The signed integer implementation derives its endpoints from the observed sample, so I do not silently transfer the fixed-interval independent-bin proof to that adaptive partition. Its unconditional guarantee is the occupancy bound. For the normalized fixed [0,1) path the standard idealized uniform model directly explains the expected bound, with finite-precision endpoints handled by the stated implementation rules.

If all values land in one bucket in decreasing order, insertion can take quadratic time. An all-equal bucket is large but strict-greater insertion makes it linear, so occupancy squared is an upper bound, not an exact operation count for every input. Too many buckets also cost time and memory even when most are empty.

## Choosing and rejecting the pattern

Use value distribution when keys have a meaningful numeric scale and a monotone coarse map. Prefer it when occupancy is likely to stay useful and auxiliary storage is acceptable. Count exact keys instead when the entire key range is small. Use radix passes when fixed-width digits are useful and stable digit composition is the real structure. Use a comparison sort when the distribution is unknown or keys have no convenient numeric projection.

Do not use remainder as a general order-preserving map. Do not divide by an observed zero range. Do not subtract signed endpoints in int. Do not drop duplicate payloads into a set. Do not call the method unconditionally linear. Do not confuse stable digit buckets with full-value range buckets.

## Practice and revision

The [practice route](../problem-sets/bucket-contract-practice.md) uses verified Height Checker 1051, Easy; Maximum Gap 164, Medium; and Contains Duplicate III 220, Hard. Only the first performs the full distribution plus local-sort pipeline. The other two deliberately show when a summary or neighbor check replaces local sorting. Their separate solutions explain those departures. These are local implementations and tests, not claims of online acceptance or personal solving history.

Before moving on, derive why max stays inside the last bucket, why equal keys remain stable, and what changes when the input distribution is concentrated. Explain the difference between O(n+b+sum m_j squared) for a specific occupancy profile and O(n) expected time under a stated model. An interview answer should name both the data assumption and the local sorting method.

## Sources and related material

[Washington State analysis](https://eecs.wsu.edu/~cook/aa/lectures/l4/node18.html) and [NTHU lecture 13](https://www.cs.nthu.edu.tw/~wkhon/random12/lecture/lecture13.pdf) support the independent uniform occupancy calculation. [Devroye's book](https://luc.devroye.org/BucketBook.pdf) explains why data distribution matters. Java 17 Double documents finite values and signed-zero ordering. The code and explanations here are original. See the [comparison](../comparisons/bucket-counting-radix.md) for selection tradeoffs.
