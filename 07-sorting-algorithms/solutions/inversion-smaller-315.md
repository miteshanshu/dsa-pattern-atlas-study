# 315 Count of Smaller Numbers After Self

[Official statement](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | [Practice](../problem-sets/inversion-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Keep the original owner of every count

The main inversion counter returns one total. Here every original position needs its own number of strictly smaller values to its right. Sorting just the values and returning counts in sorted order loses the requested ownership. Sort an array of original indices instead. Compare nums [order [position]], but add each result to counts [originalIndex]. The input values never move.

The official input has length 1 through 100000 and values from -10000 through 10000. Return List<Integer>. A position's answer is at most n-1, so each entry fits int. Their sum can exceed int for a sufficiently large descending sequence, which is why the main library's total uses long. The native method does not sum those entries into int.

![Diagram: inversion-smaller-315](../diagrams/inversion-smaller-315.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Compare value-sorted index halves<br/>Keep every original index"]
 space
 B["Right strictly smaller: move right<br/>Increase movedFromRight"]
 space
 C["Left no greater: move left<br/>Add movedFromRight at its original index"]
 space
 D["Repeat either case until drained<br/>Equal values choose left first"]
 space
 E["Return counts in original order<br/>5, 2, 6, 1 gives 2, 1, 1, 0"]
```

</details>

## Count smaller right occurrences already emitted

After recursively sorting the two index halves by their values, merge them. Keep movedFromRight, initially zero. Whenever the next right value is strictly smaller than the next left value, emit that right original index and increment movedFromRight. Whenever the next left value is no greater, add movedFromRight to its original answer and emit it.

Why are all those moved right values valid contributions? They came from a later original interval and were moved before the current left value only because they were strictly smaller. Why are no other right values missing? The unconsumed right suffix is sorted and its first value is now at least the selected left value. The rest cannot be smaller either. Thus movedFromRight is exactly this split's contribution for that left occurrence.

A left tie must win before the equal right occurrence increments movedFromRight. With [-1,-1], the answer is [0,0], not [1,0]. Duplicates still represent separate smaller occurrences when values differ, so a set is not a replacement for the right counter. Recursive child counts and this cross contribution refer to disjoint original pairs, so adding them preserves exact per-origin totals.

```java
import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] order = new int[n], buffer = new int[n], counts = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        sort(nums, order, buffer, counts, 0, n);
        List<Integer> answer = new ArrayList<>(n);
        for (int count : counts) answer.add(count);
        return answer;
    }
    private void sort(int[] values, int[] order, int[] buffer, int[] counts, int lo, int hi) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        sort(values, order, buffer, counts, lo, mid);
        sort(values, order, buffer, counts, mid, hi);
        int left = lo, right = mid, out = lo, movedFromRight = 0;
        while (left < mid || right < hi) {
            if (right == hi || (left < mid && values[order[left]] <= values[order[right]])) {
                counts[order[left]] += movedFromRight;
                buffer[out++] = order[left++];
            } else {
                buffer[out++] = order[right++];
                movedFromRight++;
            }
        }
        System.arraycopy(buffer, lo, order, lo, hi - lo);
    }
}
```

## Follow [5,2,6,1]

The left child contributes one smaller value after 5, namely 2. The right child contributes one after 6, namely 1. Their value-sorted index halves represent [2,5] and [1,6]. At the parent merge, right 1 moves first, so movedFromRight becomes one. Left 2 then receives one; left 5 also receives one. Right 6 is drained. Restoring original positions gives [2,1,1,0]. The sum is four, matching the four strict inversion pairs, but each entry still needs its own check.

The implementation reuses one index buffer. Each depth merges a total of nindices; O(log(n+1)) depths give O(n log(n+1)) time. Three int arrays and the returned boxed list take O(n) storage, with O(log(n+1)) recursion frames. There is no coordinate compression. A Fenwick tree over compressed values is a separate alternative, not a stage needed after indexed merging.

## Boundaries and checks

Singleton input returns [0]. All equal values return zero at every position. A high-value block followed by a low-value block gives every earlier high occurrence the size of the low block and every low occurrence zero. No subtraction comparator is used, and the caller's array remains unchanged.

The [standalone class](../native/smaller-315/Solution.java) compiles independently and passes 8000 seeded quadratic per-position checks. JUnit separately covers all three official examples, length 100000 equal values and two extreme-value blocks. Library tests additionally verify that each result sum equals its independently counted strict inversion total. No online acceptance is claimed. For revision, explain why moving an equal right value early would corrupt several later left answers, and why original indices must survive even though working positions change.
