# Kth Largest with a Bounded Min Heap

![Diagram: bounded-selection](../07-sorting-algorithms/diagrams/bounded-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["k=2; read 3 then 2: keep 2, 3"] --> B["Read 1: below threshold 2, discard"]
 B --> C["Read 5: replace 2; keep 3, 5"]
 C --> D["Read 6: replace 3; keep 5, 6"]
 D --> E["Read 4: discard; kth-largest is root 5"]
```

</details>

[LeetCode 215: Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) is Medium and free. The Java method is `public int findKthLargest(int[] nums, int k)`. Constraints are 1 <= k <= length <= 100000 and-10000 <= value <= 10000. The input is preserved. Invalid ranks are rejected before queue work.

## Start with the right rank

Sorting a copy and reading index n-k is a clear O(n log n) time, O(n) space baseline. The question asks whether sorting can be avoided. Keep at most k occurrences instead. Duplicates count: `[5,5,4]` with k 2 has answer 5, not 4.

After each processed prefix, the queue holds its largest min(k, seen) occurrences, with a size-k threshold at the root when full. While under capacity, add the new value. Once full, a value no greater than the root cannot improve the retained top k. If it is greater, discard one root occurrence and insert the new value. That exchange preserves the retained multiset property. At the end, the smallest retained occurrence is the kth largest.

## Original native-compatible implementation

```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums);
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("invalid rank");
        java.util.PriorityQueue<Integer> kept = new java.util.PriorityQueue<>();
        for (int x : nums) {
            if (kept.size() < k) kept.offer(x);
            else if (x > kept.element()) { kept.remove(); kept.offer(x); }
        }
        return kept.element();
    }
}
```

A min heap is intentional. A max heap's root is the largest survivor and would expose the wrong admission threshold. Equal incoming values may be discarded once full because exchanging equal occurrences changes no rank value. The method never deduplicates.

## Dry run and examples

For `[3,2,1,5,6,4]`, k 2, queue contents as a multiset are `{3}`, `{2,3}`, unchanged for 1, `{3,5}`, `{5,6}`, unchanged for 4. Root 5 is the answer. Heap array order inside each displayed set is not important.

The second official example `[3,2,3,1,2,4,5,5,6]`, k 4 returns 4. k 1 retains only the greatest value. k=n retains all values and returns the minimum. All equal input returns that same value for every legal rank.

## Cost and failure conditions

The queue never exceeds k values. O(log(k+1)) work per admitted/replacing value gives O(n log(k+1)) time, O(k) storage. The +1 keeps the bound meaningful at k 1. The array is not mutated. Quickselect can offer expected linear time with different mutation/worst-case tradeoffs; this lesson does not complete that later source row. A full max heap followed by k removals costs O(n+klog n), useful when in-place construction or several descending results are wanted.

Tests compare every rank on 10000 seeded arrays against a sorted-copy oracle, then check 100000 native-sized values and both official examples. Empty input and invalid ranks are contract errors, not rank answers. An online stream can retain this queue between arrivals, but each call here builds a fresh local queue.

See [construction](../patterns/bottom-up-heap-construction.md), [root extraction](../patterns/shrinking-root-extraction.md), [stone reduction](stone-reduction-1046.md) and [the comparison](../comparisons/heap-sort-and-priority-frontiers.md). Explain why a bounded min heap gives a largest-rank result before memorising the comparator.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
