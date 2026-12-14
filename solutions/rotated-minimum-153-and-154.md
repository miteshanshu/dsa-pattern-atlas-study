# Original solutions for 153 and 154

[Practice](../problem-sets/rotated-minimum-practice.md) · [Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Repository](../README.md)

Both judge methods return a value. The internal index is a means of finding it. The 153 loop relies on uniqueness; the 154 loop preserves a minimum occurrence through equal-copy elimination. These implementations and explanations are original. No online acceptance is claimed.

![Diagram: Original solutions for 153 and 154](diagrams/rotated-minimum-153-and-154.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["153: compare middle with right"] --> N1
 N1["Greater moves low beyond midpoint"] --> N2
 N2["Otherwise keep midpoint with high"] --> N3
 N3["154 adds an equal-copy branch"] --> N4
 N4["Equality removes high only"] --> N5
 N5["Return minimum value; do not promise duplicate split"]
```

</details>

## 153. Keep the unique minimum

[Official 153](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) guarantees nonempty length<=5000, values-5000..5000 and a rotation of strictly increasing values. If mid exceeds high, the cut follows mid. Otherwise keep the midpoint and every earlier candidate. Every update shrinks a nonempty interval while retaining the unique minimum. At low==high return that value. Time O(log n), space O(1), no mutation.

The loop on `[3,4,5,1,2]` moves `[0,4]` to `[3,4]` to `[3,3]`, returning 1. An unrotated array still converges to 0. There is no target equality test and no high=mid-1 branch.

Exact standalone [153 source](../06-searching-algorithms/judge/find-minimum-rotated-153/Solution.java):

```java
// The judge guarantees nonempty input and the official sorted-rotation domain.
class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) low = mid + 1;
            else high = mid;
        }
        return nums[low];
    }
}
```

## 154. Keep an answer when equality hides the cut

[Official 154](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) allows duplicates with the same nonempty length/value bounds. Greater and smaller comparisons still select a safe interval. Equality says nothing about which half holds a smaller value. Remove only high, because mid retains an equal copy if high was a minimum.

On `[2,2,2,0,1]`, mid 2 holds 2>1, so low 3. Mid 3 holds 0<1, so high 3. Return 0. On an all-equal array, the loop takes n-1 iterations. Time is O(n) worst case, O(1) ordinary auxiliary space. Strict comparisons can still make large cuts, but there is no distribution-free logarithmic average claim.

Exact standalone [154 source](../06-searching-algorithms/judge/find-minimum-rotated-154/Solution.java):

```java
// The judge guarantees nonempty input and the official sorted-rotation domain.
class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) low = mid + 1;
            else if (nums[mid] < nums[high]) high = mid;
            else high--;
        }
        return nums[low];
    }
}
```

## Why these are not the checked adapters

The generic [library](../06-searching-algorithms/src/main/java/atlas/searching/RotatedMinimum.java) admits empty arrays and all int values. Empty index=-1, and value methods return an empty OptionalInt. Null throws. The [local official adapters](../06-searching-algorithms/src/main/java/atlas/searching/RotatedMinimumJudge.java) scan the domain and rotated-order condition first, so they take linear total time. They are useful for validation, not substitutes for the required logarithmic 153 judge method.

The standalone files assume valid official input. Each is compiled independently with a small harness so their shared class name Solution cannot collide. The same official signatures are retained. Tests use all five official examples, maximum domains, exhaustive small rotations and independent scan results. No implementation is copied from an editorial.

## The subtle returned-index trap

The 154 code returns only the value. If adapted to return low, it gives a minimum occurrence. In `[1,1,1,2,1]`, that occurrence is 0 while the strict drop is 4. Splitting there for a later binary search would be unsafe. The distinct 153 minimum is unique and can be a sorted split. [The witness guide](../explanations/rotated-minimum-witness-and-split.md) explains why this stronger property does not transfer.

## Read the proof against the code

low<high keeps mid strictly before high. low=mid+1 advances. high=mid keeps the candidate while shrinking. high-- removes one endpoint only. These assignments never write input. A separate trace records old and new endpoints for structural tests and uses extra storage that the judge code does not allocate. [The worked example](../worked-examples/rotated-minimum-candidate-interval.md) matches the compiled demo.
