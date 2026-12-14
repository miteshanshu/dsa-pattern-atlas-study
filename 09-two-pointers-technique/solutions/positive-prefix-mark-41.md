# First Missing Positive, filter first and then mark presence

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## A useful partition is not the complete answer

[41 First Missing Positive](https://leetcode.com/problems/first-missing-positive/) is currently Hard. Required time is O(n), auxiliary space O(1). Length is 1 to 100000 and values span signed ints. Sorting a clone gives an O(n log n) baseline. A set gives expected linear time with linear storage. Neither meets both requested bounds. The earlier [home-index implementation](../../08-hashing/native/set-missing-41/Solution.java) stays unchanged. This separate method uses a positive prefix and sign marks.

Binary partition moves positives into [0,m), nonpositives outside. Positive values may be duplicated or much larger than m. Their order is irrelevant. Filtering alone cannot say what value is missing; it creates a safe marking area.

## Why the candidate domain is short

m positive occurrences cannot fill all m+1 candidates from 1 through m+1. The answer is therefore at most m+1. Candidate v in 1 through m maps to prefix cell v-1. Since every original prefix value is positive, a negative sign can record that its candidate appeared.

An earlier marker may negate a cell before it is scanned. Recover that cell's original magnitude. If the magnitude is at most m, negate the corresponding marker only if still positive. Duplicates must not toggle marks back. Values above m cannot fill a missing smaller candidate and are ignored. No zero or MIN_VALUE entered the positive prefix, so recovering the magnitude is safe. Applying Math.abs indiscriminately to the original array would not have that promise.

## Complete standalone native Java

```java
class Solution {
    public int firstMissingPositive(int[] nums) {
        int left = 0, right = nums.length;
        while (left < right) {
            if (nums[left] > 0) left++;
            else {
                int saved = nums[left];
                nums[left] = nums[--right];
                nums[right] = saved;
            }
        }
        int positives = left;
        for (int i = 0; i < positives; i++) {
            // Only initially positive values enter this prefix, never MIN_VALUE or zero.
            int value = nums[i] < 0 ? -nums[i] : nums[i];
            if (value <= positives && nums[value - 1] > 0) nums[value - 1] = -nums[value - 1];
        }
        for (int i = 0; i < positives; i++) if (nums[i] > 0) return i + 1;
        return positives + 1;
    }
}
```

This ordinary instance class compiles alone. Its [adapter](../src/main/java/atlas/twopointers/adapters/PositivePrefix41.java) changes only package and outer class. The method mutates input and does not preserve a final occurrence multiset after marking; signs intentionally encode metadata. The partition phase is a permutation, the complete algorithm has another postcondition. It trusts official size limits, so m+1 fits an int.

## Walk through both phases

For [3,4,-1,1], filtering swaps -1 with 1, leaving [3,4,1,-1], m=3. Scan position 0, magnitude 3, mark index 2: [3,4,-1,-1]. Position 1 has magnitude 4>m, ignore it. Position 2 has magnitude 1, mark index 0: [-3,4,-1,-1]. First positive prefix cell is index 1, so candidate 2 is missing.

For [1,2,0], m=2 and both markers become negative, answer 3. For [7,8,9,11,12], every value is positive but none marks indices 0 through 4, so answer 1. For [MIN_VALUE,0,-3], m=0, so answer 1 without negating MIN_VALUE.

## Correctness and costs

After marking, cell v-1 is negative exactly when original positive candidate v<=m appeared. The first unmarked candidate is the least missing. If all are marked, the m+1 bound gives the answer. Filtering discards no relevant positive, so this certificate refers to original input.

Filtering, marking and searching are consecutive linear phases, not nested loops. Total time O(n), auxiliary space O(1). There is no input-sized buffer or recursion. Empty local input returns 1 as an extension, while official input is nonempty.

The [tests](../src/test/java/atlas/twopointers/PartitionApplicationsTest.java) enumerate arrays through length six from seven keys including MIN_VALUE and MAX_VALUE against an independent set. Large consecutive input, duplicates and nonpositive input exercise different marking outcomes. Independent native execution is local evidence, not online acceptance. Return to [practice](../problem-sets/partition-contract-practice.md) and explain why presence is not a rank certificate.

![Diagram: positive prefix mark 41](../diagrams/positive-prefix-mark-41.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["PHASE 1: binary filter<br/>positive prefix [0,m)<br/>ignore nonpositive suffix"] --> B["Original prefix values all >0<br/>No zero or MIN_VALUE"]
 B --> C["PHASE 2: recover magnitude v<br/>if v<=m, mark cell v-1<br/>negative once, never toggle"]
 C --> D["PHASE 3: first positive cell i<br/>candidate i+1 is missing"]
 D --> E["If none remains positive<br/>return m+1<br/>m occurrences cannot fill m+1 candidates"]
```

</details>

[Editable diagram](../diagrams/positive-prefix-mark-41.mmd) | [SVG](../diagrams/positive-prefix-mark-41.svg)
