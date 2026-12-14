# 2006. Count Number of Pairs With Absolute Difference K

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: count-difference-2006](../diagrams/count-difference-2006.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1,1,2,2; k 1"] --> B["Lower run 2; upper run 2"]
 B --> C["2 times 2 equals 4 index pairs"]
 C --> D["Advance both runs; no reverse count"]
```

</details>

[Official problem](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/) | [Hints](../problem-sets/pair-difference-practice.md)

## Positive distance and index multiplicity

The official problem is Easy. Length is 1..200, values 1..100 and k 1..99. Count i<j with absolute gap k, not unique values. The Java method returns int. A quadratic nested-pair baseline checks each pair once in O(n^2) time and O(1) state. It is a useful oracle at these small limits.

Sorting a copy preserves the count of unordered occurrence pairs. Start left 0,right 1. At a too-small gap advance right; at a too-large gap advance left. At equality the positive k ensures different values, so find both complete run ends. A run of p lower copies and q upper copies contributes p&#42;q choices. Advance both runs. The smaller value fixes the pair orientation, so no pair is counted in reverse.

For [1,2,2,1],k 1, sorting gives [1,1,2,2]. The two ones and two twos contribute 2&#42;2=4. A set would return 1 and lose the requested index multiplicity. The maximum answer is 200&#42;199/2=19900, within int. Run products are also safe under these limits. Subtraction is widened anyway.

## Complete ordinary Java

```java
import java.util.Arrays;

class Solution {
    public int countKDifference(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int left = 0, right = 1, count = 0;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            if (gap < k) right++;
            else if (gap > k) left++;
            else {
                int lEnd = left + 1, rEnd = right + 1;
                while (lEnd < a.length && a[lEnd] == a[left]) lEnd++;
                while (rEnd < a.length && a[rEnd] == a[right]) rEnd++;
                count += (lEnd - left) * (rEnd - right);
                left = lEnd;
                right = rEnd;
            }
        }
        return count;
    }
}
```

The [exact adapter](../src/main/java/atlas/twopointers/adapters/p2006/CountDifference2006.java) differs only in package and outer class. The sorted implementation costs O(n log n) time and O(n) copy storage; it leaves nums unchanged. The [older hashing solution](../../08-hashing/solutions/difference-pairs-2006.md) is an expected-linear alternative, not replaced by this one.

k 0 is outside the official contract. Extending this exact run-product method to zero would multiply a run by itself and count self/reverse pairs. The broader [core](../src/main/java/atlas/twopointers/PairDifferences.java) has a separate choose-two branch. Null and out-of-range inputs are not promised by this ordinary judge class. Local tests use independent original-index pairs and check no caller writes, including duplicate-heavy cases. No online verdict is claimed.
