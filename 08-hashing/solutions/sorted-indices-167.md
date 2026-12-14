# 167 Two Sum II - Input Array Is Sorted

![Diagram: sorted indices 167 elimination](../diagrams/sorted-indices-167-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1, 2, 3, 8<br/>Target 5"] --> B["Boundaries 1 plus 8 = 9<br/>Too large: discard 8"]
 B --> C["Boundaries 1 plus 3 = 4<br/>Too small: discard 1"]
 C --> D["Boundaries 2 plus 3 = 5<br/>Distinct positions match"]
 D --> E["Return one-based indices 2 and 3"]
```

</details>

[Official problem](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | [Practice](../problem-sets/two-sum-practice.md) | [Main note](../notes/05-two-sum.md) | [Repository](../../README.md)

The current Medium statement supplies a nondecreasing array, promises exactly one answer and requires constant extra space. Return one-based indices with the first smaller than the second. A hash map can find a witness but does not satisfy the requested memory bound. Sorting is unnecessary because the required order already exists.

## From pair enumeration to boundary elimination

A baseline checks every distinct pair, O(n^2) time and O(1) extra state. The sorted property lets a failed comparison remove several candidates at once. Start left at 0 and right at length minus one, with left strictly smaller than right.

If their sum is below target, every value paired with the current left within the remaining interval is at most numbers[right]. None can reach target. Removing left therefore cannot discard a solution. If the sum exceeds target, every partner for current right is at least numbers[left], so none can reduce it enough. Remove right. Equality gives a valid distinct-position pair.

The invariant is that any remaining valid pair lies inside the closed interval. Each failed comparison reduces its length by one. The loop terminates when a pair is found or fewer than two positions remain. This proves both correctness and O(n) scan work. The arithmetic is widened before addition and returned coordinates are incremented once.

For [2,3,4], target 6, the first boundary sum is 2+4=6 and the zero-based positions are (0,2), so return [1,3]. For [-1,0], target -1, return [1,2]. With [1,2,3,8], target 5, the first sum is 9, so right moves left. The next sum is 4, so left moves right. Now 2+3=5.

## Contract boundaries

The method assumes sorted input and does not add an O(n) prescan to validate it. An unsorted caller can get a missing or wrong result, so the precondition matters. It does not mutate input or allocate a value/index copy. Auxiliary space and result space are O(1). It refuses null and throws when no pair exists, which is outside the official one-answer promise.

Duplicate values can be used at different positions, but the same position cannot be used twice. Negative values do not break the proof because nondecreasing order, not positivity, supports elimination. Keeping left<=right would incorrectly allow one-element matches. Returning left and right without adding one would violate the output contract.

The native class separately compiled and passed 30000 sorted witness checks with unchanged input, in addition to JUnit official and boundary cases. The adapter is mechanically identical except for package and class names. No online acceptance is claimed.

Revision: prove the two elimination cases separately and explain why an unsorted input has neither guarantee.

## Complete Java implementation

```java
import java.util.Objects;
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Objects.requireNonNull(numbers, "numbers");
        int left=0,right=numbers.length-1;
        while (left<right) {
            long sum = (long)numbers[left]+numbers[right];
            if (sum<target) left++;
            else if (sum>target) right--;
            else return new int[]{left+1,right+1};
        }
        throw new IllegalArgumentException("no pair in sorted input");
    }
}
```
