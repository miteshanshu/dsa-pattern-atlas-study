# A recursive search is also a return-value contract

[Main guide](../06-searching-algorithms/notes/04-recursive-binary-search.md)

The useful recognition cue is a sorted random-access range where one comparison excludes a whole side, and the requested answer is any matching index. Recursion represents the reduced candidate interval as the next call's arguments. It does not change the data or create a new local coordinate system.


![Diagram: A recursive search is also a return-value contract](diagrams/recursive-binary-search-return-propagation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Call promises index or absence"]
    N1["Check empty before array access"]
    N2["Compare only a live midpoint"]
    N3["Discard side proved impossible"]
    N4["Exclude tested midpoint"]
    N5["Return child result unchanged"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
```

</details>

## What a call promises its caller

For the closed helper, assume its interval is valid or empty and lies inside the original selected range. Promise to return a matching original index inside that interval, or `-1` exactly when the interval has no target. This promise is small enough to prove by induction. The parent does not need to inspect the child's path. It needs to forward the answer.

An empty call returns `-1` before choosing middle. An equal middle returns its own index. A smaller middle returns the right child's answer, and a larger middle returns the left child's answer. Writing a child invocation as a statement and later returning a fixed failure is wrong even if the child itself works. Return propagation is part of correctness, not a syntax detail.

## Preserve the invariant, then shrink the variant

The invariant concerns possible answers: every still-possible target remains in the live interval. The variant concerns termination: the interval's element count strictly decreases. These are different obligations. A smaller interval may discard the actual answer. An answer-preserving interval that never changes may loop forever.

For a live closed interval of length `m`, middle splits it into at most `floor(m/2)` positions on either unequal branch. The midpoint itself has been disproved, so keeping it is unnecessary. Sortedness proves discarded values cannot equal target. Together these arguments give a correct terminating child.

## Do not add work the contract does not require

Exact matching may stop on any equal occurrence. First/last occurrence needs a different invariant and continuation rule. Returning the smallest displayed value is not an index answer. A comparator over a changing array invalidates the elimination argument. A linked structure may not offer constant-time middle access. A one-time unsorted query may be better served by a scan.

No slice is needed: bounds refer into the same stable array. The public API accepts an empty range but rejects reversed public bounds. The internal closed representation deliberately permits `low > high` as its failure base. Do not run the public range validator again on that internal closed pair as if it were a public half-open range.


## Template implementation

The compiled [ordinary 704 class](../06-searching-algorithms/judge/recursive-binary-search-704/Solution.java) is a complete closed-interval template for this exact-match contract. Its sorted-input precondition is supplied by that practice task. For a generic selected range, use the library API instead of changing its public signature without changing its contract.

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

For `[-1,0,3,5,9,12]` and target nine, call `[0,5]` probes index two, value three. Only `[3,5]` remains. It probes index four and returns four. The waiting root returns four unchanged. For target two, `[0,5]` selects `[0,1]`, then `[1,1]`, then the empty child `[2,1]`; every caller returns -1. The [frame trace](../worked-examples/recursive-binary-search-frame-unwinding.md) separates probes from empty calls.

The recursive pattern needs O(log n) search work and O(log n) active frames on nonempty input. The [comparison](../comparisons/recursive-binary-search-calls-probes-and-iteration.md) explains why iteration can use O(1) auxiliary space while a checked wrapper adds linear work. The half-open variant changes the empty base and child endpoints, not the any-match goal. [Verified practice and hints](../problem-sets/recursive-binary-search-practice.md) lead to the separate [solution](../solutions/recursive-binary-search-704.md). Boundary-search variants remain later source rows, not a claim of completed coverage here.
