# Solution: Frequency of the Most Frequent Element (1838)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1838: the frequency of an element is the number of times it occurs in an array. Given an integer array `nums` and an integer `k`, one operation chooses an index and increments that element by 1. Return the maximum possible frequency of an element after at most `k` operations. Official limits: `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^5` and `1 <= k <= 10^5`.

![Diagram: Solution: Frequency of the Most Frequent Element (1838)](../diagrams/window-feasibility-solution-1838.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy, build prefix sums"] --> B
 B["Guess a group size L"] --> C
 C["Window ending at r: raise L values to a at r"] --> D
 D["Some r within k: yes, try larger"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-solution-1838.mmd).

## Approach

Sort a copy of the array. To make a group of `L` values equal with only increments, the target must be the largest value in the group, and the cheapest group for a given target `a[r]` is the `L` values ending at `r` in the sorted order, the ones closest below it. Their cost is `a[r] * L` minus the sum of the window, and prefix sums give that sum in one subtraction. If a group of size `L` ending at `r` costs at most `k`, then a group of size `L - 1` ending at `r` costs less, since the dropped value was the one furthest below the target. So a group size that fits is monotone in the size, and the search over the size applies. For one size, scan every `r` and ask whether some window costs at most `k`. The answer is at least 1, because a single value costs nothing.

## Native code

```java
import java.util.Arrays;

/** Standalone solution: the largest frequency after at most k increments, by binary search on the group size over the sorted values. */
public final class MostFrequentWindow {
    public int maxFrequency(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            boolean fits = false;
            for (int end = mid - 1; end < n && !fits; end++) {
                long raise = (long) a[end] * mid - (pre[end + 1] - pre[end + 1 - mid]);
                fits = raise <= k;
            }
            if (fits) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
```

## Complexity

Time O(n log n): the sort and at most 17 searches over the size, each a scan of O(n). Space O(n) for the sorted copy and the prefix sums. The raise cost can reach `10^5 * 10^5 = 10^10`, so it is a `long`. The input array is left unsorted, and the test checks that.

## What was tested

The native class returns 3, 2 and 1 on the three official examples. It matches a direct count on 2000 random arrays of length 1 to 12 with values up to 4 or 30 and `k` up to 40, in `WindowFeasibilityPracticeTest`. That check, for each target, sorts the costs of the smaller values and takes the cheapest while they fit, so it does not use the search or a window. The same file runs 100000 equal values with `k = 1` and checks the answer 100000. The separate harness (seed 1020, 30000 cases) printed `ok 30000 seed 1020`. The saved official data has no Java method template, so `maxFrequency` follows the problem title and was not run against an online judge.

## Mistakes to avoid

Choosing a target that is not the largest value in the group. Increments only go up, so the largest value is the target. Using a window that does not end at the target, which can cost more. Forgetting the answer is at least 1. Using `int` for `a[end] * mid`, which can reach 10^10. Sorting the caller array in place. Starting the search at 0 when a group of one value is always free.

## A dry run on 1 4 8 13 with k = 5

Official example 2 answers 2. The array is already sorted, and the prefix sums are `0 1 5 13 26`. The range of group sizes is 1 to 4.

- **Ask 3.** The upper middle of 1 and 4 is 3. The group ending at 8 is `1 4 8` and costs `8*3 - 13 = 11`. The group ending at 13 is `4 8 13` and costs `13*3 - 25 = 14`. Both are above 5, so the answer is no and `hi` becomes 2.
- **Ask 2.** The upper middle of 1 and 2 is 2. The group ending at 4 costs `4*2 - 5 = 3`, the one ending at 8 costs `16 - 12 = 4`, and the one ending at 13 costs `26 - 21 = 5`. All three are at most 5, so the answer is yes and `lo` becomes 2.

The range is 2 to 2 and the answer is 2. For example 1, `1 2 4` with `k = 5`, size 2 costs 1 and 2, and size 3 costs `12 - 7 = 5`, which fits, so the answer is 3.

## Why the cheapest group ends at the target

Fix the target value `a[r]` and a group size `L`. Every other member must be a value at most `a[r]`, and raising a member costs the gap to `a[r]`. The `L - 1` cheapest members are the ones with the smallest gaps, which are the values just before `r` in sorted order. So the cheapest group is the window that ends at `r`. Checking every `r` covers every possible target. With equal values the gap is 0 and the window simply includes them.
