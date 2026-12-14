# Separate unique-index search from duplicate membership

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

These are original local Java 17 solutions for the official domains. They compile separately because both judges call their entry class Solution. They do not call repository helpers. Official inputs satisfy the ordering premise; standalone code does not spend a linear validation scan certifying it. The checked repository wrappers do, so their total cost is different.

## 33 physical index with distinct values

Check midpoint equality first. Then low<=mid in value identifies a sorted left half. Retain its untested portion only when the target belongs to its ordered value interval. Otherwise retain the opposite side. If the left half crosses the seam, the right half is sorted and supplies the symmetric range proof.

```java
class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) return mid;
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) high = mid - 1;
                else low = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[high]) low = mid + 1;
                else high = mid - 1;
            }
        }
        return -1;
    }
}
```

The candidate interval contains every possible target position. Each failed midpoint is excluded, and the ordered-half range proof preserves the invariant. The interval halves on unsuccessful probes. Termination with no candidates proves absence. Time O(log n), auxiliary space O(1). The result is a physical index or -1, not an insertion gap.

The official examples return 4 for target 0 and -1 for target 3 in `[4,5,6,7,0,1,2]`. `[1]` with target 0 returns -1. The same loop supports no visible rotation without a special-case branch.

## 81 boolean membership with duplicates

The duplicate variant adds a tied-endpoint case after equality fails. If low,mid,high values all agree, neither endpoint contains the target. Removing them is safe, though it may reveal little order. Otherwise the sorted-half range test can still eliminate candidates.

```java
class Solution {
    public boolean search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) return true;
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low++;
                high--;
            } else if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) high = mid - 1;
                else low = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[high]) low = mid + 1;
                else high = mid - 1;
            }
        }
        return false;
    }
}
```

The invariant is membership preservation, not preservation of a particular first occurrence. When equal endpoints are removed, they are known non-target values. Ordered-half elimination uses the same endpoint ranges. The loop shrinks every time. Worst-case time O(n), auxiliary space O(1). An all-equal absent array forces repeated small trims. The official examples return true for 0 and false for 3 in `[2,5,6,0,0,1,2]`.

## Local checks and limits

Compile each Solution.java with its own harness and Java 17. Compare distinct answers to an independent physical scan across all rotations. For duplicate answers compare boolean membership and preserve the input bytes. Test official maximum lengths and value limits. Repository tests additionally check malformed rotations through checked wrappers, immutable trace ownership and full-int generic inputs. No online acceptance is claimed. Final local case totals belong in the bounded validation receipt after both isolated harnesses and clean builds pass.

![Diagram: Separate unique-index search from duplicate membership](diagrams/rotated-search-33-and-81.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["33: midpoint equality returns index"] --> N1
 N1["Ordered-half range preserves a match"] --> N2
 N2["Each unsuccessful probe halves candidates"] --> N3
 N3["81: tied endpoint values known not to match"] --> N4
 N4["Trim ties; otherwise use ordered-half logic"] --> N5
 N5["Any membership answer, not first occurrence"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Modified search](../patterns/rotated-search-modified-binary-search.md) · [Sorted half](../patterns/rotated-search-sorted-half-identification.md) · [Worked trace](../worked-examples/rotated-search-present-missing-and-ties.md) · [Comparison](../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Practice](../problem-sets/rotated-search-practice.md)
