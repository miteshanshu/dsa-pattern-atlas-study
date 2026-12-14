# Select values after counting frequencies

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## The largest value is not the most frequent value

[LeetCode 347](https://leetcode.com/problems/top-k-frequent-elements/) is Medium in the checked official statement. It asks for the k most frequent distinct values, in any order, and guarantees a unique answer. Up to 100000 input values lie between -10000 and 10000. The follow-up asks for better than O(n log n) time.

Read [frequency counting](../patterns/frequency-array.md), [Quickselect](../07-sorting-algorithms/notes/15-quickselect.md) and [three-region partitioning](../patterns/three-region-rank-partition.md). The counting guide is a prerequisite link, not a claim that the later hashing source rows are now complete. Partitioning the raw numeric values would solve a different problem.

![Diagram: rank-347](../07-sorting-algorithms/diagrams/rank-347.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1, 1, 1, 2, 2, 3"] --> B["Count distinct records<br/>Value 1:3, value 2:2, value 3:1"]
 B --> C["d equals 3, k equals 2<br/>Frequency target d-k equals 1"]
 C --> D["Keep two largest-frequency payloads<br/>Return values 1 and 2 in any order"]
```

</details>

## Reduce first, select second

Count each value into a map. Turn its d entries into records `[value, frequency]`. Selection now works on d records using the frequency field as key. The target ascending position is `d-k`, because the answer is the largest k frequencies. Swaps move each entire record, preserving the association between value and count.

A baseline sorts the d records by count after O(n) counting work, giving O(n + d log(d+1)) time. A size-k heap gives O(n + d log(k+1)). Buckets indexed by frequency give an alternative O(n+d) time and O(n+d) storage because counts are bounded by n. The selection solution uses expected O(n+d) time under expected constant-time map operations and uniform random pivots, with O(d²) worst-case partition work plus counting. Hash-map guarantees are a separate consideration, so the expected bound is not an unconditional worst-case claim.

## Complete native Java

```java
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        java.util.Map<Integer, Integer> counts = new java.util.HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        if (k < 1 || k > counts.size()) throw new IllegalArgumentException("invalid count");
        int[][] entries = new int[counts.size()][2];
        int out = 0;
        for (java.util.Map.Entry<Integer, Integer> e : counts.entrySet()) {
            entries[out++] = new int[]{e.getKey(), e.getValue()};
        }
        int target = entries.length - k, lo = 0, hi = entries.length;
        while (lo < hi && k < entries.length) {
            int pivot = entries[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)][1];
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                if (entries[i][1] < pivot) swap(entries, lt++, i++);
                else if (entries[i][1] > pivot) swap(entries, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else break;
        }
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) answer[i] = entries[target + i][0];
        return answer;
    }
    private static void swap(int[][] a, int i, int j) { int[] e = a[i]; a[i] = a[j]; a[j] = e; }
}
```

The [native class](../07-sorting-algorithms/native/quick-frequency-347/Solution.java) matches the official signature; its [adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/nativeadapters/QuickFrequency347.java) changes only package/class naming. It does not mutate nums. The map and reduced records use O(d) auxiliary space; the result uses O(k). Map iteration and selection do not promise output order.

## Dry run and proof

For `[1, 1, 1, 2, 2, 3]`, counts are `{1: 3, 2: 2, 3: 1}`. With k = 2, d = 3 and target = 1. Sorting just for the oracle would arrange frequencies `[1, 2, 3]`. Selection only needs a boundary at frequency 2. The suffix payloads are values 2 and 1, which may be returned as `[2, 1]` or `[1, 2]`.

After selection, every suffix record has frequency at least every prefix record. The suffix contains exactly k records and each record represents a different original value. Therefore it is a valid top-k frequency set. Equal frequencies inside the answer are harmless. The official unique-answer condition rules out a tied choice straddling the boundary. The generalized implementation still returns a valid exact-size choice if such a boundary tie is supplied.

Check all three current official examples, a single distinct value, k = d, negative values and equal frequencies. Invalid k is rejected after counting but before any selection effect; nums is never changed. The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/RankSelectionTest.java) compare distinct output values and their sorted frequency multiset with the largest k counts. This avoids wrongly rejecting an allowed tie choice in generalized random cases. Isolated native compilation adds 8000 cases. Explain why target uses d-k instead of n-k and why three repeated copies of one value do not become three answer records. [Practice set](../07-sorting-algorithms/problem-sets/quickselect-practice.md).
