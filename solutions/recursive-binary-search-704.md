# A direct recursive 704 submission with returned child results

[Practice](../problem-sets/recursive-binary-search-practice.md) · [Main guide](../06-searching-algorithms/notes/04-recursive-binary-search.md)

The ordinary class below uses the official valid-input promises. It does not scan for order first. The private helper owns inclusive bounds and returns an original index. Its empty test precedes midpoint access. Every unequal branch returns exactly one smaller child, and every parent forwards that result.

```java
class Solution {
    public int search(int[] nums, int target) {
        return find(nums, 0, nums.length - 1, target);
    }
    private int find(int[] nums, int low, int high, int target) {
        if (low > high) return -1;
        int middle = low + (high - low) / 2;
        if (nums[middle] == target) return middle;
        if (nums[middle] < target) return find(nums, middle + 1, high, target);
        return find(nums, low, middle - 1, target);
    }
}
```

The [standalone file](../06-searching-algorithms/judge/recursive-binary-search-704/Solution.java) compiles by itself with Java 17 and no package or project dependency. This is separate from the [checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/RecursiveBinarySearchJudge.java), whose full domain scan is O(n). Do not paste the checked wrapper when the expected search-time argument assumes input validation is already supplied by the task.


![Diagram: A direct recursive 704 submission with returned child results](diagrams/recursive-binary-search-704.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Official valid sorted distinct input"]
    N1["Public search calls closed helper"]
    N2["Empty base precedes midpoint access"]
    N3["Equality returns midpoint index"]
    N4["Unequal case excludes midpoint"]
    N5["Caller returns child result"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
```

</details>

## Derive the answer rather than memorize the code

Suppose a match exists in closed `[low,high]`. If the middle value is smaller than target, no element at or left of middle can match. Only `[middle+1,high]` remains. The larger-middle case is symmetric. Equality produces a correct index, and an empty interval proves absence. Induction over strictly decreasing interval length carries the returned result through all waiting calls.

For length `n>0`, worst-case probes are `floor(log2(n))+1`. A miss also invokes the empty base once. Time is O(log n), recursive stack O(log n); no slices are created. The official domain is nonempty, but the helper must still support an empty child after an unsuccessful singleton comparison.

For target nine in `[-1,0,3,5,9,12]`, root middle two contains three, so the right child owns `[3,5]`; middle four contains nine and returns four. For target two, root middle two is too large, `[0,1]` probes -1 then `[1,1]` probes zero, and `[2,1]` returns -1. All callers return the same -1.

Removing `return` from a child invocation loses its answer. Keeping middle in an unequal child can fail on a singleton. Computing `(low+high)/2` can overflow for large legal endpoints even if the official task's short arrays do not expose it. Returning a first occurrence is unnecessary here because official values are distinct; the broader generic library promises only any-match.

Standalone exhaustive and maximum-domain checks pass locally. No submission or online accepted result is claimed.
