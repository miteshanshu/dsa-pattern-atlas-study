# Count Smaller Values with Stable Value Partitions

![Diagram: 05-smaller-right-stable](../07-sorting-algorithms/diagrams/05-smaller-right-stable.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Active indices remain in original order"] --> B["Pick a pivot from their values"]
 B --> C["Scan right to left; count less and equal keys seen"]
 C --> D["Equal gets less count; greater gets less plus equal"]
 D --> E["Stable scatter into less, equal, greater index groups"]
 E --> F["Recur on less and greater; equal group finished"]
```

</details>

[LeetCode 315 Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) is Hard and free. It asks for one count per original position. Length 1 to 100000, values-10000 to 10000. The Java starter returns `List<Integer>`, even though the prose calls the result an integer array.

## Start with the pair definition

For every i, scan j>i and count `nums[j]<nums[i]`. That direct oracle takes O(n squared) time and O(n) output space. It makes the strict comparison and right-side condition explicit. A numeric sort of the original input loses those positions. An unstable in-place quicksort partition loses the original order inside its children too, so it cannot be dropped into this solution.

Instead carry an index array initially 0,1,...,n-1. Each active range keeps its indices in original order. Split by values, but scatter stably into an auxiliary index buffer. This is a different storage tradeoff from the ordinary quicksort lesson.

## Why cross-group pairs can be counted now

Choose pivot v from the active values. Scan the active indices right to left. Keep lessToRight and equalToRight for active occurrences already seen.

* A value below v adds one to lessToRight. Its same-group contribution is deferred to its child.
* A value equal to v receives lessToRight. Equal values never count one another, so only strict-lower occurrences matter. Then increase equalToRight.
* A value above v receives lessToRight+equalToRight. Both lower groups are strictly below it. Greater-group contributions are deferred to its child.

For every pair of unequal values, consider the first partition that separates them. The larger value receives exactly one contribution if and only if the smaller value is to its right in original-index order. Stable scatter preserves that order within each child, so later scans keep the right-side meaning. Equal-key pairs are never counted. Thus no pair is omitted or counted twice.

## Original native implementation

```java
package atlas.sorting.adapters.smallerrightpartition;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] order = new int[n], buffer = new int[n], counts = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        split(nums, order, buffer, counts, 0, n, new Random(315));
        List<Integer> result = new ArrayList<>(n);
        for (int count : counts) result.add(count);
        return result;
    }
    private void split(int[] a, int[] order, int[] buffer, int[] counts,
                       int lo, int hi, Random random) {
        while (hi - lo > 1) {
            int pivot = a[order[lo + random.nextInt(hi - lo)]];
            int less = 0, equal = 0, lessToRight = 0, equalToRight = 0;
            for (int k = hi - 1; k >= lo; k--) {
                int index = order[k];
                if (a[index] < pivot) { less++; lessToRight++; }
                else if (a[index] == pivot) {
                    counts[index] += lessToRight; equal++; equalToRight++;
                } else counts[index] += lessToRight + equalToRight;
            }
            int left = lo, middle = lo + less, right = middle + equal;
            // Stable scatter keeps the original-index order inside each child.
            for (int k = lo; k < hi; k++) {
                int index = order[k];
                if (a[index] < pivot) buffer[left++] = index;
                else if (a[index] == pivot) buffer[middle++] = index;
                else buffer[right++] = index;
            }
            System.arraycopy(buffer, lo, order, lo, hi - lo);
            int equalStart = lo + less, greaterStart = equalStart + equal;
            if (less < hi - greaterStart) {
                split(a, order, buffer, counts, lo, equalStart, random);
                lo = greaterStart;
            } else {
                split(a, order, buffer, counts, greaterStart, hi, random);
                hi = equalStart;
            }
        }
    }
}
```

Remove the package line for the native ordinary-instance starter. Keep the standard-library imports. There are no repository dependencies. The input values are read-only; only index arrays move. The reusable buffer serves every range. The deterministic seed reproduces one randomized policy execution, not an adversarial worst-case guarantee.

## Dry run that keeps positions visible

For `[5,2,6,1]`, label indices `[0,1,2,3]`. Suppose a partition chooses 2. Scanning right to left sees 1 first, so lessToRight becomes 1. The 6 at index 2 receives 1. The 2 at index 1 receives 1 and increases equalToRight to 1. The 5 at index 0 receives 2. Counts now `[2,1,1,0]`.

Stable groups are less `[3]`, equal `[1]`, greater `[0,2]`. The greater child retains original order 0 before 2. It checks the pair 5,6 and adds nothing. The equal group is finished. This is an illustrative valid pivot path, not a claim that the adapter's fixed seed chooses 2 first. Tests compare final answers, not a fabricated trace.

For `[2,1]`, the larger value must receive the smaller right-side contribution regardless of whether the pivot is 1 or 2. If the pivot is 1 and the greater branch forgets equalToRight, that pair is lost. For `[-1,-1]`, neither equal value counts the other, giving `[0,0]`.

## Complexity and alternatives

Each partition scans once to count categories and contributions, scans again to scatter, then copies that range back. That is O(m) time on m active indices. Uniform random pivots give expected O(n log n) time; unlucky splits still give O(n squared). Duplicate keys can finish together. Recursing only on the smaller child and iterating on the larger bounds stack by O(log n). Two index arrays, counts and the returned list use O(n) storage. This is not the in-place ordinary quicksort's space claim.

A merge-counting solution can give deterministic O(n log n) time with stable index tracking. A Fenwick tree with compressed ranks can count smaller values while scanning original positions right to left. Those are useful alternatives, not automatic completion of their later source rows. If the application requires a deterministic time guarantee, this randomized partition variant is not the strongest choice.

Counts fit int under the native bound because each is at most n-1. Comparisons do not subtract values. A different task asking for the sum of all pairs could require long. That is not the return type of this task.

## Mistakes, hints and checks

Do not sort nums in place before saving positions. Do not replace stable scatter with arbitrary swaps. Do not count equal values as smaller. Do not count only lessToRight for a greater value. Do not reset previously accumulated contributions when entering a child.

Hint 1 is to keep original indices. Hint 2 is to classify by values without changing their order within a child. Hint 3 is to count every pair at its first separating partition. Try the two-element and duplicate-only examples before larger ones.

Local tests compare all ternary arrays through length 9 against the direct quadratic oracle,1500 seeded full-signed arrays, all three official examples, signed extrema,100000 values against an independent fixed-domain frequency oracle and 100000 equal values. They also check that the input remains unchanged. No online acceptance is claimed.

See [partition guide](../patterns/four-region-partitioning.md), [divide and conquer](../patterns/partition-divide-and-conquer.md) and [practice](../problem-sets/quick-partition-practice.md). The [official statement](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) fixes the native contract. [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html) supports the expected partition-tree argument; the index-aware counting proof and implementation above are original.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
