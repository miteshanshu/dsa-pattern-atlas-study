# Keep a peak behind each adjacent comparison

[Searching chapter](../06-searching-algorithms/README.md) · [Source lesson](../06-searching-algorithms/notes/11-find-peak-element.md) · [Repository](../README.md)

This pattern searches for any strict local peak in a random-access array whose adjacent values are unequal. It keeps an interval with an uphill entrance on the left and a downhill exit on the right. A midpoint comparison chooses which boundary to replace.

![Diagram: Keep a peak behind each adjacent comparison](diagrams/binary-search-on-adjacent-comparisons.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Trusted input: adjacent values unequal"] --> N1
 N1["Inclusive interval has rising left boundary"] --> N2
 N2["Interval has falling right boundary"] --> N3
 N3["Compare a[mid] and a[mid+1]"] --> N4
 N4["Rising: keep [mid+1,high]"] --> N5
 N5["Falling: keep [low,mid], not mid-1"] --> N6
 N6["Replacement edge supplies new boundary"] --> N7
 N7["Other boundary remains unchanged"] --> N8
 N8["One index left: strict peak certified"]
```

</details>

## Recognition and required structure

The task asks for one local answer, not every answer or the global maximum. Comparing `a[mid]` and `a[mid+1]` gives a direction where a peak is guaranteed to survive. Missing array neighbours act as negative infinity. A strict mountain is a useful special case, but general input can rise and fall many times.

Equal values at different nonadjacent indices are allowed. Equality between adjacent values is excluded for the strict version. A caller that cannot promise this needs a checked linear validation pass or a different algorithm and definition.

## Template implementation

The implementation is [PeakElement.index](../06-searching-algorithms/src/main/java/atlas/searching/PeakElement.java). Its loop has inclusive bounds and the condition `low < high`.

On a rising edge, set `low=mid+1`. On a falling edge, set `high=mid`. Return the common index when the interval shrinks to one element. Midpoint calculation uses `low+(high-low)/2`; input values are compared without subtraction.

This exact standalone template matches the independently compiled 162 submission. It relies on the official nonempty adjacent-unequal input promise.

```java
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < nums[mid + 1]) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
```

## Why either half contains an answer

Maintain `low==0 || a[low-1]<a[low]`, together with `high==n-1 || a[high]>a[high+1]`. Consider a maximum within the interval. Its internal neighbours are smaller because no adjacent values can tie. Its external neighbour, if any, is smaller by the boundary invariant. Therefore a strict peak exists inside.

A rise across `mid,mid+1` supplies the new left boundary of the right interval. A fall supplies the new right boundary of the left interval. The unchanged boundary remains valid. This is stronger than saying any isolated subarray has a peak under its own artificial endpoints. The answer must be a peak relative to the original array.

## Trace a nonmonotone slope

For `[1,9,1,2,3,2]`, upward signs are true,false,true,true,false. Search intervals are `[0,5]`, `[3,5]`, `[3,4]`, `[4,4]`. Index 4 is a peak even though index 1 is higher. Both are valid answers.

The search is not a request for the first true or first false slope. A lower-bound template needs a monotone predicate for its boundary guarantee. Similar loop syntax does not make these guarantees interchangeable.

## Costs and variants

Constant-time adjacent reads and at-most-half intervals give `O(log n)` time and `O(1)` auxiliary space. A trace adds `O(log n)` retained records. Checking every adjacent pair first makes the total `O(n)`. Recursion can express the same interval choice but adds `O(log n)` stack space; the implementation here uses a loop.

A strict mountain has exactly one interior peak and monotone slope signs. A weak-peak variant uses non-strict comparisons and allows plateaus, but that result is not necessarily a strict peak. A two-dimensional peak needs a new proof about the eliminated region. This one-dimensional neighbour argument is not a general matrix algorithm.

## Failure conditions and alternatives

`[1,2,2,1]` defeats the strict precondition. The unchecked loop returns index 1, which is not a strict peak. A direct strict-neighbour scan correctly reports no strict peak. For an arbitrary-array global maximum, scan all values. For the first strict peak, scan from the left. For all peaks, inspect the entire array.

For a known mountain, use the same core but enforce its stronger contract in a checked adapter if validation is needed. For an exact value in sorted data, use ordinary binary search. For a rotated minimum, use the [pivot comparison lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md), whose invariant is different.

## Mistakes worth tracing

`high=mid-1` can discard the only peak at `mid` in this interval form. `low=mid` can fail to progress on two elements. Mixing `low<=high` with `high=mid` loops at a singleton. Finite sentinels fail at integer extremes. Sorting first changes adjacency and solves a different problem.

Practice the two [verified problems](../problem-sets/peak-element-practice.md). Rebuild the proof from the two boundary inequalities before memorising the update rules.
