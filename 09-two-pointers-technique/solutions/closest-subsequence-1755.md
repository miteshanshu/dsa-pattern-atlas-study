# Closest Subsequence Sum

![Diagram: closest-subsequence-1755](../diagrams/closest-subsequence-1755.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Enumerate both half-sum lists including zero] --> B[Sort both lists]
 B --> C[Probe smallest left and largest right sum]
 C --> D[Record absolute error]
 D --> E{Equal to goal?}
 E -->|Yes| F[Zero is globally optimal]
 E -->|No| G{Below goal?}
 G -->|Yes| H[Retire left row]
 G -->|No| I[Retire right column]
```

</details>

[Editable source](../diagrams/closest-subsequence-1755.mmd).

Hard | [LeetCode 1755](https://leetcode.com/problems/closest-subsequence-sum/) | [Practice](../problem-sets/sorted-pair-practice.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Contract and why the direct search is too large

The native method is int minAbsDifference(int[] nums, int goal). It accepts up to 40 signed numbers, each between -10^7 and 10^7, and a goal between -10^9 and 10^9. Choose any subsequence, including none, and minimize abs(sum-goal). The order of selected items is inherited from the array, but only their sum affects this objective.

The direct baseline enumerates all 2^n subsets. A straightforward mask rescan costs O(n&#42;2^n) time and O(1) working state; a recursive include/exclude traversal carries the running sum and visits O(2^n) states with O(n) stack depth. Forty items make either complete enumeration too large for this problem. Negative values rule out a simple shrink-when-too-large window. This is not a contiguous-subarray problem.

## Split all choices into two lists

Split at n/2. Enumerate every sum from each half separately, retaining zero for choosing nothing. Every full-array subset decomposes into exactly one pair of half-subsets. Conversely, each such pair selects a legal full-array subset. The Cartesian product of the two sum lists therefore represents every possible answer. Equal sums may repeat, which is harmless for minimizing error.

The helper starts with a length-one used prefix containing zero. For each new value, preserve all old sums and append oldSum+value. Each previous subset now has its exclude and include choices exactly once. The fixed result array has length 1 shifted by the half length; the official maximum half length is 20, so that shift and capacity are safe. This helper is not an unrestricted arbitrary-length subset enumerator.

## Scan a nearest-error boundary

Sort both sum arrays. Start left at the smallest left sum and right at the largest right sum. Record abs(leftSum+rightSum-goal) before moving. If the sum equals goal, zero is optimal. If it is below goal, every remaining smaller right sum makes this fixed left choice no closer. The current probe has already represented the best remaining candidate in that row, so retire left. Above goal, mirror the argument and retire right.

The invariant is that best covers every candidate in retired rows or columns. The current probe dominates the other remaining candidates of the endpoint being retired. Thus the update plus retirement preserves the invariant. At termination one list is exhausted, so every cross-list candidate is covered. This proof handles absence of an exact hit and does not assume a unique answer.

These are independent arrays, so the guard is left<leftSums.length and right>=0. Reusing left<right would drop valid combinations. See the [domain comparison](../comparisons/one-array-versus-cross-list-pairs.md).

## Original native solution

```java
import java.util.Arrays;

class Solution {
    public int minAbsDifference(int[] nums, int goal) {
        int middle = nums.length / 2;
        long[] leftSums = sums(nums, 0, middle);
        long[] rightSums = sums(nums, middle, nums.length);
        Arrays.sort(leftSums);
        Arrays.sort(rightSums);
        int left = 0, right = rightSums.length - 1;
        long best = Math.abs((long) goal);
        while (left < leftSums.length && right >= 0) {
            long sum = leftSums[left] + rightSums[right];
            best = Math.min(best, Math.abs(sum - goal));
            if (sum == goal) return 0;
            if (sum < goal) left++;
            else right--;
        }
        return Math.toIntExact(best);
    }

    private long[] sums(int[] nums, int start, int end) {
        long[] result = new long[1 << (end - start)];
        int used = 1;
        for (int i = start; i < end; i++) {
            for (int j = 0; j < used; j++) result[used + j] = result[j] + nums[i];
            used *= 2;
        }
        return result;
    }
}
```

[Native assembly](../judge/closest-subsequence-1755/Solution.java) compiles with Arrays only. [Exact packaged adapter](../src/main/java/atlas/twopointers/adapters/sortedpair/ClosestSubsequence1755.java) preserves the full code except package and class name. All arrays are local to a call, and the input is never sorted or mutated.

## Dry run with no exact answer

For [7,-9,15,-2], goal -5, the halves are [7,-9] and [15,-2]. Their sorted subset sums are [-9,-2,0,7] and [-2,0,13,15]. Start with -9+15=6, error 11, then decrease right. The next sum is -9+13=4, error 9. Then -9+0=-9, error 4, so increase left. Next -2+0=-2 has error 3, so decrease right. Now -2+-2=-4 has error 1. The next possible left values with right=-2 give -2 and 5, neither better. The final answer is one, corresponding to subset [7,-9,-2].

For [1,2,3], goal -7, the empty subsequence gives error seven and every positive addition makes it worse. Keeping zero in each half and initializing best to abs(goal) make that legal choice explicit. The initialization is a valid answer, not a sentinel that might leak through.

## Complexity and arithmetic

Let L=2^floor(n/2) and R=2^ceil(n/2). Iterative doubling creates the lists in O(L+R) time and O(L+R) storage. Sorting costs O(L log L+R log R), and the final walk costs O(L+R). Total O(n&#42;2^ceil(n/2)) time and O(2^ceil(n/2)) auxiliary space. The algorithm is exponential in original n. A first exact scan hit does not erase enumeration and sorting costs already paid.

Long half sums and long error arithmetic avoid narrow addition or subtraction before widening. Official complete subset sums have magnitude at most 4&#42;10^8, and the error can reach 1.4&#42;10^9. The empty choice guarantees the optimum is at most abs(goal), at most 10^9, so the returned best fits int. Math.toIntExact expresses that final bound. This reasoning depends on the verified official domain; do not claim safety for arbitrary long sum arrays.

## Tests and revision

All three official examples pass. Thirty thousand short random inputs are compared with a separate full-subset mask oracle, not another meet-in-the-middle implementation. Forty-element all-positive, all-negative and alternating extreme arrays exercise capacity, arithmetic, nearest misses and repeated calls. Input bytes remain unchanged. Tests are local, not an online verdict.

Explain why empty sums occur in both lists, why duplicate sums need not be removed for this objective, why the minimum error must be saved before retirement and why original n is not the scan length. If the problem instead asked for the number of subsequences producing a sum, repeated half-sum occurrences would carry multiplicity and this minimum-only algorithm would not answer it.
