# Kth Largest, select one side without a fixed pivot

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## An occurrence rank, not a distinct key

[215 Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) is currently Medium. Length is 1 to 100000, 1<=k<=length, keys -10000 to 10000. Duplicates count separately. A sorted copy gives an O(n log n) reference but sorts more than needed. A size-k heap offers O(n log(k+1)) work and O(k) storage. This solution uses iterative split selection with mutation.

The earlier [three-way native solution](../../07-sorting-algorithms/native/quick-rank-215/Solution.java) stays unchanged. This implementation practises a Hoare border rather than a finished equal interval. Read the [split proof](../patterns/hoare-split-progress.md) before copying the updates.

## Keep one absolute target

The kth largest is zero-based ascending rank n-k. The fourth largest in [3,2,3,1,2,4,5,5,6] is 4, not 3. Keep wanted absolute throughout. Discarding a left side does not change that representation.

Move a uniformly sampled active occurrence to the first slot and copy its value. Two strict scans exchange misplaced stops until crossing. The cut starts a nonempty right group. Every left value is <= every right value. If wanted<cut discard the right side, otherwise discard the left. Both intervals shrink. A singleton contains the target. No cut cell is declared fixed.

## Complete ordinary instance implementation

```java
import java.util.concurrent.ThreadLocalRandom;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        int wanted = nums.length - k;
        int from = 0, to = nums.length;
        while (to - from > 1) {
            int chosen = ThreadLocalRandom.current().nextInt(from, to);
            swap(nums, from, chosen);
            int pivot = nums[from];
            int left = from - 1, right = to;
            while (true) {
                do { left++; } while (nums[left] < pivot);
                do { right--; } while (nums[right] > pivot);
                if (left >= right) break;
                swap(nums, left, right);
            }
            int cut = right + 1;
            if (wanted < cut) to = cut;
            else from = cut;
        }
        return nums[from];
    }
    private void swap(int[] a, int i, int j) {
        int saved = a[i]; a[i] = a[j]; a[j] = saved;
    }
}
```

The class compiles independently. Its [adapter](../src/main/java/atlas/twopointers/adapters/HoareSelection215.java) differs only by package and outer class. It trusts nonempty input and valid k. The [library version](../src/main/java/atlas/twopointers/PartitionContracts.java) validates rank/range and accepts a Random for repeatability. Neither promises stable or fully sorted output.

## A possible random trace

For [3,2,1,5,6,4], k=2 gives wanted=4. Suppose the first sampled pivot is the initial 3. Exchange 3 with 1, leaving [1,2,3,5,6,4], cut=2. Keep [2,6). If its first 3 is next chosen, it is the smallest there and cut=3. Keep [3,6). Pivot 5 exchanges with 4, giving [1,2,3,4,6,5], cut=4. Keep [4,6). Pivot 6 then exchanges with 5, cut=5. Keep [4,5), answer 5. This describes one possible sampling sequence, not every run. The selected value is deterministic, intermediate layouts are not.

On equal input both scans stop on equality and move next iteration, producing near-half splits. Uniform random actual-occurrence sampling gives expected O(n) total time, with O(n^2) worst case. Auxiliary algorithm space is O(1), with no recursive stack. A linear single partition does not establish worst-case linear selection.

## Mistakes and local tests

Deduplicating changes the rank. Using cut+1 drops an unfinalized cell. Reading pivot through its old array index changes it during swaps. Non-strict comparisons can bypass equality sentinels. Copying a last-cell pivot without installing it at the first position can leave the active interval unchanged in this scheme.

The [application tests](../src/test/java/atlas/twopointers/PartitionApplicationsTest.java) compare every k on seeded arrays to an independent sort and require multiset preservation. [Core tests](../src/test/java/atlas/twopointers/PartitionContractsTest.java) also check selected-range sentinels and short rank certificates. Local checks do not imply online acceptance. Return to [practice](../problem-sets/partition-contract-practice.md).

![Diagram: hoare select 215](../diagrams/hoare-select-215.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["wanted=length-k<br/>Active interval [from,to)"] --> B["At LOOP TEST<br/>If one cell: RETURN its value<br/>Otherwise partition as below"]
 B --> C["Sample actual active occurrence<br/>Move it to FIRST slot<br/>Hoare split gives strict cut"]
 C --> D["Choose exactly ONE update<br/>wanted < cut: set to=cut<br/>OR wanted >= cut: set from=cut"]
 D --> E["Target rank stays absolute<br/>Active length strictly decreases<br/>Return to LOOP TEST"]
```

</details>

[Editable diagram](../diagrams/hoare-select-215.mmd) | [SVG](../diagrams/hoare-select-215.svg)
