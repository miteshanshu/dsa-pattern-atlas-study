# Two frequency frontiers count exactly K distinct ranges

[Chapter](../README.md) | [Repository](../../README.md)

## Current official contract

Hard 992 asks for the number of contiguous subarrays with exactly K different integers. Length is 1 through 20,000, and values and K are between one and length. Official [1,2,1,2,3],K=2 returns seven; [1,2,1,3,4],K=3 returns three. The starter returns int. Repeated occurrences are allowed, so a uniqueness set is the wrong state.

## Two simultaneous valid-start sets

Maintain positive frequencies in wide and narrow maps. After adding a value, shrink wide until at most K distinct keys remain, and narrow until at most K-1 remain. A key disappears only when its last live occurrence leaves. For fixed right, deletion preserves an at-most condition, so valid starts are suffixes beginning at leftK and leftFewer respectively.

At-most-(K-1) is contained in at-most-K. Their difference is exactly K, with starting positions [leftK, leftFewer). Add leftFewer-leftK to the result. This counts every endpoint/start pair once. In the first example the contributions by endpoint are 0,1,2,3,1, totaling seven. For K=1, narrow becomes empty after each read and leftFewer is right+1; this is safe and represents no nonempty zero-distinct range.

## Cost, bounds and mistakes

Both left pointers advance at most n times, so expected time is O(n). Maps contain O(K) live distinct keys, plus constant transient extra entries during insertion. Total uses long and checked narrowing. The largest possible count under n=20,000 is n(n+1)/2 = 200,010,000, which fits int. All-equal input with K=1 reaches that count; K greater than actual distinct count returns zero.

Do not remove a key when another occurrence remains. Do not interpret exactly K as at most K or as K positions. Do not clear the maps between right endpoints. This is separate contrast practice, not completion of the later exact-K source row.

## Complete native Java 17 class

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        Map<Integer, Integer> wide = new HashMap<>();
        Map<Integer, Integer> narrow = new HashMap<>();
        int leftK = 0, leftFewer = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            wide.merge(nums[right], 1, Integer::sum);
            narrow.merge(nums[right], 1, Integer::sum);
            while (wide.size() > k) remove(wide, nums[leftK++]);
            while (narrow.size() >= k) remove(narrow, nums[leftFewer++]);
            // Valid starts for exactly k are [leftK, leftFewer).
            total += leftFewer - leftK;
        }
        return Math.toIntExact(total);
    }

    private void remove(Map<Integer, Integer> counts, int value) {
        int remaining = counts.get(value) - 1;
        if (remaining == 0) counts.remove(value);
        else counts.put(value, remaining);
    }
}
```

[Native file](../native/exact-992/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/uniquesubstring/Exact992.java) differ only in package/class declarations. The [practice tests](../src/test/java/atlas/window/UniqueSubstringPracticeTest.java) check current examples, independent references, numeric limits and unchanged input. Local execution is not an online judge verdict.


## Visual explanation

![Diagram: Two frequency frontiers count exactly K distinct ranges](../diagrams/unique-exact-992.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Add current value to both frequency maps] --> B[Repair wide to at most K]
 B --> C[Repair narrow to at most K minus one]
 C --> D[Exactly K starts are between the two left boundaries]
 D --> E[Add leftFewer minus leftK]
 E --> F[Continue at next right]

```

</details>

[Editable diagram source](../diagrams/unique-exact-992.mmd).
