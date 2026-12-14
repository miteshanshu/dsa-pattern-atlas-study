# Bucket Assignment and Pruning

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A backtracking search that opens a fixed number of buckets and puts one item into a bucket at a time, undoing the placement when the branch dies. The question is whether the items fill every bucket exactly. The pattern is the one behind splitting a list into k equal sums, packing tasks into the fewest sessions of a fixed length, and any search where the answer is a set of groups of equal total.

## When to use it

Use it when the number of groups is small, the group total is fixed by the sum of the items, and an item fits or does not fit a bucket at the moment it is placed. Do not use it when the groups have to be returned in a stated order, because the walk finds one split and not all of them, and do not use it when the items are few enough for a table over subsets to answer the same question without an undo.

[Editable diagram](diagrams/bucket-assignment-and-pruning.svg)

![Diagram: The pattern](diagrams/bucket-assignment-and-pruning.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Total divides by k"] --> B["Open k buckets"]
 B --> C["Place the next item"]
 C --> D["Dead end: undo"]
 D --> E["Every item placed: yes"]
```

</details>

## Template implementation

The template is a standalone class. It checks the three preconditions, sorts a copy of the items from largest to smallest, and then walks the buckets with the three pruning rules: skip a bucket whose sum was already tried at the same call, give up on the remaining buckets once an empty one has failed, and stop at the first split found. A reader swaps the rules for another set and keeps the walk, the undo and the check at the start.

```java
import java.util.Arrays;

/**
 * Splitting a list into k groups of equal sum by bucket assignment, standalone: each number is placed in one bucket,
 * a bucket that would pass the target is refused, and the walk is pruned by sorting from largest to smallest, by
 * skipping a bucket whose sum was already tried at the same call, and by giving up on the remaining buckets once an
 * empty one has failed. A reader swaps the pruning for another rule and keeps the walk and the undo.
 */
public final class KPartitionTemplate {
    private KPartitionTemplate() { }

    public static boolean canSplit(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 1 || k > nums.length) {
            return false;
        }
        int sum = 0;
        for (int value : nums) {
            sum += value;
        }
        if (sum % k != 0) {
            return false;
        }
        int target = sum / k;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        if (sorted[0] > target) {
            return false;
        }
        return place(sorted, 0, new int[k], target);
    }

    private static boolean place(int[] nums, int index, int[] buckets, int target) {
        if (index == nums.length) {
            return true;
        }
        int tried = -1;
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] == tried) {
                continue;
            }
            tried = buckets[b];
            if (buckets[b] + nums[index] > target) {
                continue;
            }
            buckets[b] += nums[index];
            if (place(nums, index + 1, buckets, target)) {
                return true;
            }
            buckets[b] -= nums[index];
            if (buckets[b] == 0) {
                break;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canSplit(new int[]{4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println(canSplit(new int[]{4, 4, 4, 4, 4, 4, 4}, 4));
    }
}
```

## The three mistakes

- Forgetting that the total has to divide by k, so the walk searches for a target that no set of buckets can reach.
- Skipping a bucket by its contents instead of its sum, which is not a symmetry and can hide a split that exists.
- Treating the pruning as a guarantee, when it only cuts branches that cannot beat one already tried and the walk stays exponential.

## Where it appears

The pattern is the row's own technique, so the [Partition to K Equal Sum Subsets lesson](../13-backtracking/notes/19-partition-to-k-equal-sum-subsets.md) in chapter 13 is the worked example. The [invariant](../13-backtracking/explanations/bucket-assignment-invariant.md) and [contract](../13-backtracking/explanations/bucket-assignment-contract.md) pages of that lesson argue the two properties this template depends on, the [comparison](../13-backtracking/comparisons/bucket-assignment-forms.md) page puts the plain walk, the pruned walk and two references side by side, and the [ledger](../13-backtracking/worked-examples/bucket-assignment-ledger.md) walks one list twice, once in each order.
