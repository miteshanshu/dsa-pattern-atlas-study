# The boundary and the final answer are separate steps

[Practice](../problem-sets/upper-bound-practice.md) · [Main note](../06-searching-algorithms/notes/06-upper-bound.md) · [Repository](../README.md)

These original standalone classes compile in separate judge directories without repository imports. Official constraints supply the promised domains. The [checked adapter](../06-searching-algorithms/src/main/java/atlas/searching/UpperBoundJudge.java) separately validates them. Local harnesses are not online acceptance evidence.


![Diagram: The boundary and the final answer are separate steps](diagrams/upper-bound-744-34-and-1385.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read each task's result contract"] --> B["744: strict boundary then explicit wrap"]
 B --> C["34: lower membership then strict right edge"]
 C --> D["1385: sort private copy of second array"]
 D --> E["Find first integer at least x minus d"]
 E --> F["End or beyond x plus d means far"]
 F --> G["Independent local oracle and ownership checks"]
```

</details>

## 744 successor and explicit wrap

Low starts zero, high is length. Greater middle is retained as high; equal or smaller middle is discarded with its prefix. At convergence return that letter, or first letter only if boundary equals end. Official nonempty input makes the fallback safe.

```java
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0, high = letters.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (letters[middle] > target) high = middle;
            else low = middle + 1;
        }
        return letters[low == letters.length ? 0 : low];
    }
}
```

Search takes logarithmic time and constant space. Checked adapter validation walks the input, so the wrapper's total cost is linear. Duplicates do not change the strict comparison.

## 34 membership before the right edge

The helper's strict flag controls equality. False keeps equality for lower; true discards equality for upper. Compute lower and verify it exists and equals target. Only then return upper minus one as the final equal index.

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = boundary(nums, target, false);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        return new int[]{first, boundary(nums, target, true) - 1};
    }
    private int boundary(int[] nums, int target, boolean strict) {
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] > target || (!strict && nums[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

For eights in [5,7,7,8,8,10], lower is 3 and upper 5, so return [3,4]. For six, lower 1 contains seven and absence is returned. Empty input returns boundary 0 and short-circuit length checking prevents a read. Two logarithmic searches remain logarithmic, with constant extra storage beyond the fixed pair. The checked adapter adds linear validation, not part of the official algorithm's search bound.

## 1385 one candidate decides a closed interval

Sort a private arr2 copy once. For each x compute before as `(long)x-d-1`. The first value greater than before is the first possible integer in [x-d, x+d]. If it is end or beyond the right edge, earlier values are below the left edge and later values are above the right edge. Therefore no forbidden value exists. Otherwise x is not far.

```java
import java.util.Arrays;

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] sorted = arr2.clone();
        Arrays.sort(sorted);
        int far = 0;
        for (int value : arr1) {
            long before = (long) value - d - 1;
            int low = 0, high = sorted.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (sorted[middle] > before) high = middle;
                else low = middle + 1;
            }
            if (low == sorted.length || sorted[low] > (long) value + d) far++;
        }
        return far;
    }
}
```

For x = 4, d = 2, sorted [1,8,9,10], the forbidden interval is [2,6]. First greater than 1 is 8, beyond 6, so four is far. For x = 8, the interval [6,10] contains candidate 8, so it is not far. Repeated arr1 values are separate elements and counted separately.

For positive official sizes p, q, total time is O(q log q+p log(q+1)). A private copy takes O(q) space and bounds the smaller sorting-stack use. The pairwise baseline costs O(pq) time and constant space. Both are practical at these limits; no claim says binary search wins every elapsed-time comparison. A sorted-copy two-pointer sweep is another approach with its own preprocessing cost.

## Numeric and ownership reasoning

Widen x before subtraction. Official small values are safe in int arithmetic, but the shown long expression also handles generalized int x and nonnegative int d without threshold overflow. The integer predecessor trick does not generalize to arbitrary real values. Neither input changes; every returned pair is freshly allocated.

Standalone harnesses pass 50858, 14017 and 40007 cases respectively, comparing independent linear or nested-loop outputs and input preservation. JUnit adds invalid-domain checks and exhaustive boundary traces. The official statements linked in [practice](../problem-sets/upper-bound-practice.md) are the source for contracts and examples.
