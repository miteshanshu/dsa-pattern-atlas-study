# 1051 Height Checker

[Official statement](https://leetcode.com/problems/height-checker/) | Easy | [Practice](../problem-sets/inversion-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Compare positions with the expected order

The output counts indices where the current height differs from the height at that position in a nondecreasing arrangement. It does not count pairs, minimum swaps or students who participate in an inversion. Duplicates are normal. For [3,2,1], the expected sequence is [1,2,3], so exactly two indices differ even though there are three inversions.

![Diagram: inversion-height-1051](../diagrams/inversion-height-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights: 1, 1, 4, 2, 1, 3"] --> B["Sort a clone<br/>1, 1, 1, 2, 3, 4"]
 B --> C["Compare equal positions<br/>Indices 2, 4 and 5 differ"]
 C --> D["Return 3 misplaced positions<br/>Input stays unchanged"]
```

</details>

The official contract permits 1 through 100 heights with values 1 through 100. There are no null or empty judge inputs to validate in this native method. The caller's array is read-only in this implementation. Clone it, sort the clone and compare values at equal indices. Increment once for each mismatch. A height equal to its expected value contributes zero, even if another occurrence of the same height could be assigned a different student identity.

## Why this works

Sorting produces the required nondecreasing multiset arrangement. At each index the task compares the original height with that arrangement's height. The loop performs exactly that comparison once. Duplicate heights do not make the expected numeric value ambiguous: every nondecreasing arrangement of the same multiset has the same value at every index. There is no need to recover which student is which.

An alternative uses 100 frequency slots to reconstruct expected heights in increasing order. The independent test oracle uses that approach. It is a separate way to obtain expected order, not another stage after sorting. The clone/sort implementation remains simple and stays close to the contrast with pair counting. It costs O(n log(n+1)) time and O(n) explicit auxiliary storage for the cloned array; the primitive sort may use additional implementation state. The comparison itself costs O(n).

```java
import java.util.Arrays;
class Solution {
    public int heightChecker(int[] heights) {
        int[] ordered = heights.clone();
        Arrays.sort(ordered);
        int mismatches = 0;
        for (int i = 0; i < heights.length; i++)
            if (heights[i] != ordered[i]) mismatches++;
        return mismatches;
    }
}
```

## Follow the official example

For [1,1,4,2,1,3], the sorted clone is [1,1,1,2,3,4]. Indices 0 and 1 match, index 2 differs, index 3 matches, and indices 4 and 5 differ. The answer is three. It is not the four strict inversions in the original array. Counting smaller elements after each position would answer another question, as the [315 solution](inversion-smaller-315.md) explains.

Sorting the original array before comparing it with itself would always report zero. Comparing original indices with sorted indices is also wrong because the task compares heights, not identity. Returning the inversion count fails on [3,2,1]. These bugs survive some already sorted examples, so keep a nontrivial counterexample.

The [standalone native class](../native/height-1051/Solution.java) compiles separately and passes 8000 seeded frequency-model comparisons. JUnit separately checks all three official examples, singleton height 100, all-equal length 100 and input ownership. For revision, explain why swapping equal-height students changes no output. Then distinguish the two misplaced positions in [3,2,1] from its three adjacent swaps needed to sort.
