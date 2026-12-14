# Count Pairs Whose Sum is Less than Target

![Diagram: count-below-2824](../diagrams/count-below-2824.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Copy the list and sort occurrence values] --> B{Endpoint sum below target?}
 B -->|Yes| C[Add right minus left and retire left]
 B -->|No including equality| D[Retire right without adding]
 C --> E[Stop when fewer than two positions remain]
 D --> E
```

</details>

[Editable source](../diagrams/count-below-2824.mmd).

Easy | [LeetCode 2824](https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/) | [Practice](../problem-sets/sorted-pair-practice.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Contract and recognition

The native Java method is int countPairs(List<Integer> nums, int target). The statement gives 1 to 50 occurrences and values/target between -50 and 50. It counts pairs with i<j and sum strictly below target, not equal to it. For [-1,1,2,3,1], target 2, the result is three. There is no sorted-input promise and no original-position output.

I can enumerate i and j directly in O(n^2) time and constant state if the input offers constant-time indexing. A linked list's get would add another factor if used naively, so the native optimized solution reads it once through iteration into a primitive array. This also accepts an unmodifiable list. The copy is protective, not a hidden in-place mutation.

## Sort occurrence values, then charge rows

Sorting permutes the occurrences. Every original unordered pair maps to exactly one pair of positions in the sorted order. Its values and sum are unchanged. This is why counting survives sorting even with duplicates. It would not justify returning sorted positions as original positions.

After sorting, left and right bound uncharged pairs. If their sum is below target, all right-left partners for left qualify. Add them and advance left. Otherwise no pair ending at right can qualify, so decrease right. Equality is rejected. Rows charged after different left positions are disjoint; rejected columns contribute nothing. The [boundary pattern](../patterns/sorted-pair-boundaries.md) proves completion and termination.

## Original native solution

```java
import java.util.Arrays;
import java.util.List;

class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int[] sorted = new int[nums.size()];
        int used = 0;
        for (int value : nums) sorted[used++] = value;
        Arrays.sort(sorted);
        int left = 0, right = sorted.length - 1, count = 0;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum < target) {
                count += right - left;
                left++;
            } else right--;
        }
        return count;
    }
}
```

[Native assembly](../judge/count-below-2824/Solution.java) compiles separately with ordinary Java List and Arrays imports. [Exact packaged adapter](../src/main/java/atlas/twopointers/adapters/sortedpair/CountBelow2824.java) changes only its package and class name for JUnit.

## Dry run

Copy and sort the first official example to [-1,1,1,2,3]. With target 2, -1+3=2 fails, so retire 3. Now -1+2=1 qualifies, and all three partners between positions 1 and 3 qualify with -1. Add three. The next smallest value 1 cannot pair with 2 or the other 1 under a strict target of 2. Result three. The two equal ones are different occurrences and both were counted.

## Complexity and checks

Copy takes O(n) time/storage. Primitive sorting takes O(n log n) time under the Java 17 implementation used here; the scan takes O(n) time. Total O(n log n) time and O(n) auxiliary space, including the protective copy and sorting needs. The official maximum number of pairs is 50&#42;49/2=1225, so int count is enough for this native problem. The general library uses long for much larger inputs. Sum addition is widened before evaluation.

All 30000 independent small random queries compare with direct pair enumeration. Both official examples pass. Tests include repeated calls and unmodifiable linked-list inputs. Empty input is outside the official domain; the ordinary loop extension would return zero. Duplicate skipping, using <= and sorting the caller's list are common contract mistakes. These are local checks, not an online verdict.
