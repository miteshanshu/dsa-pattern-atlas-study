# 532. K-diff Pairs in an Array

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: unique-difference-532](../diagrams/unique-difference-532.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1,1,3,4,5; k 2"] --> B["Match 1,3 once; skip lower 1 s"]
 B --> C["Value 3 may become lower later"]
 C --> D["Match 3,5; total 2"]
 E["Singleton 1,k 0"] --> F["No distinct positions; zero pairs"]
```

</details>

[Official problem](https://leetcode.com/problems/k-diff-pairs-in-an-array/) | [Hints](../problem-sets/pair-difference-practice.md)

## Unique values still need distinct occurrences

The official problem is Medium. Length is 1..10000, values-10^7..10^7 and k 0..10^7. Count unique value pairs at absolute distance k with different indices. A repeated value contributes one zero-gap pair only if it appears at least twice. The ordinary Java method returns int.

The baseline checks every i<j and inserts canonical(min,max) into a set when its widened gap matches. Expected O(n^2) work and O(u) result state make its identity rules clear. The sorted alternative removes that set. A fixed lower value has just one target upper value, so at equality add one and retire all lower duplicates. At a too-large gap retire that lower value without counting. At a too-small gap advance right. Normalize right to left+1 after left catches up.

For [3,1,4,1,5],k 2, sorted [1,1,3,4,5] produces(1,3) once and(3,5) once. Do not globally consume value 3 after it was the upper endpoint of the first pair. The left pointer can later use it as a lower endpoint. For [1,1,1],k 0 there is one value pair, not three. For [1],k 0 there is none.

## Complete ordinary Java

```java
import java.util.Arrays;

class Solution {
    public int findPairs(int[] nums, int k) {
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
            else {
                if (gap == k) count++;
                int old = a[left];
                while (left < a.length && a[left] == old) left++;
            }
        }
        return count;
    }
}
```

The [adapter](../src/main/java/atlas/twopointers/adapters/p532/UniqueDifference532.java) has only package/class changes. The source copies nums and sorts in O(n log n), then scans in O(n). Copy storage is O(n); numeric scan state is constant. No result set is needed. All possible unique pairs at one fixed distance are at most n, so int is sufficient.

Official k is nonnegative and input nonnull. The broader checked core makes validation explicit and accepts the full int value domain. Tests compare canonical pair sets on exhaustive small and random data, and include zero, a singleton, duplicates and unchanged input. No editorial code, online verdict or personal solve claim is used.
