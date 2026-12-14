# Radix Coordinates and Prior Reverse Pairs

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Preserve the index condition separately

[Official Hard 493](https://leetcode.com/problems/reverse-pairs/) counts i<j with nums[i]>2*nums[j], for up to 50000 full-width signed integers. Sorting the original input destroys the index condition. Radix supplies a sorted coordinate copy, not the answer by itself.

![Diagram: radix-ranked-pairs-493](../07-sorting-algorithms/diagrams/radix-ranked-pairs-493.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original arrivals: 1, 3, 2, 3, 1"] --> B["Detached coordinates: 1, 1, 2, 3, 3"]
 B --> C["Before last 1: prior multiset 1, 3, 2, 3"]
 C --> D["Threshold 2; earlier values at most 2: two"]
 D --> E["Four earlier minus two gives two valid pairs"]
 E --> F["Insert current 1 only after querying"]
```

</details>

The direct oracle examines all earlier/later pairs in O(n squared). A merge-based count gives O(n log n) and is taught in the earlier merge-sort practice. This original route uses radix-sorted coordinates plus a one-based frequency tree over prior arrivals. Its total complexity remains O(n log n). A fast initial sort does not remove the logarithmic binary searches and frequency updates.

## Maintain exactly the earlier values

Process j from left to right. Before its query, the tree stores one occurrence for every earlier input position and none for j or later positions. Find the first sorted coordinate strictly greater than `2L*nums[j]`, an upper bound. Its zero-based position equals the number of coordinates <= that threshold. Query that many coordinate slots to count earlier values at most the threshold. There are j earlier positions in total, so j minus that prefix count is exactly the number that satisfy strict greater-than.

Only after counting, insert nums[j]. Find its first equal coordinate with lower bound and update that one-based slot. Coordinates need not be deduplicated: all equal values update their first equal slot, and every threshold prefix either includes that entire equal run or excludes it. Unused duplicate coordinate slots remain zero. Deduplication could save slots but is not needed for correctness.

The tree query repeatedly removes the lowest set bit from a prefix length and adds the stored blocks. An update repeatedly adds the lowest set bit to reach containing blocks. Slot 0 is excluded from updates so the loop always advances. The library uses a tree of length n+1, enough for coordinates 1..n.

## A strict threshold trace

For `[1,3,2,3,1]`, sorted coordinates are `[1,1,2,3,3]`. At the last 1, earlier values are 1, 3, 2, 3. The widened threshold is 2. Three coordinates are <=2, and the tree prefix counts two earlier occurrences, 1 and 2. There are four earlier positions, so this arrival contributes 4-2=2. Earlier arrivals contribute zero, giving the official answer 2.

Equal negative values are different from equal positive values: -1>2*(-1) is true. 50000 copies of -1 produce 50000*49999/2=1249975000 pairs, which fits int under the official n bound. Full-width values require `2L*value`; multiplying in int before converting to long is too late.

## Complete native class

```java
class Solution {
    public int reversePairs(int[] nums) {
        int[] indices = order(nums), sorted = new int[nums.length];
        for (int i = 0; i < sorted.length; i++) sorted[i] = nums[indices[i]];
        int[] tree = new int[nums.length + 1];
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            int low = 0, high = sorted.length;
            long threshold = 2L * nums[i];
            // Upper bound: count sorted coordinates <= twice the current value.
            while (low < high) { int mid = low + (high - low) / 2; if (sorted[mid] <= threshold) low = mid + 1; else high = mid; }
            int atMost = 0;
            for (int p = low; p > 0; p -= p & -p) atMost += tree[p];
            result += i - atMost;
            low = 0; high = sorted.length;
            while (low < high) { int mid = low + (high - low) / 2; if (sorted[mid] < nums[i]) low = mid + 1; else high = mid; }
            for (int p = low + 1; p < tree.length; p += p & -p) tree[p]++;
        }
        return result;
    }
    private int[] order(int[] keys) {
        int[] indices = new int[keys.length], buffer = new int[keys.length];
        for (int i = 0; i < indices.length; i++) indices[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            int[] cursor = new int[256];
            for (int i : indices) cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int i : indices) buffer[cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++] = i;
            int[] swap = indices; indices = buffer; buffer = swap;
        }
        return indices;
    }
}
```

## Correctness and complexity

Stable radix order provides all coordinate values in signed numeric order without changing original arrivals. At each j, upper bound selects exactly values <=2*nums[j]. The tree invariant counts exactly prior occurrences at those coordinates. Subtracting from j leaves exactly prior values above the threshold. Inserting after the query reestablishes the invariant for j+1. Each valid pair is counted once, at its later endpoint.

Radix preprocessing costs O(4(n+256)). Each arrival performs two binary searches and one prefix query/update, each O(log n). Total time is O(n log n+256), live storage O(n+256). No quadratic pair list is built. This extension does not mark the later Count Inversions source row complete and is not itself a linear radix-only solution.

Two official examples, 15000 seeded tied/full-width arrays and the 50000-negative boundary pass independent quadratic or closed-form checks. The [repository adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/radixpairs/Solution.java) and native standalone have identical method bodies and compile separately. No online acceptance is claimed. Return to [practice](../problem-sets/radix-stable-digits-practice.md).
