# 1 Two Sum

![Diagram: pair indices 1 prefix](../diagrams/pair-indices-1-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 3, 2, 4; target 6"] --> B["Index 0: need 3<br/>Empty map, then store 3 at 0"]
 B --> C["Index 1: need 4<br/>Absent, then store 2 at 1"]
 C --> D["Index 2: need 2<br/>Found earlier index 1"]
 D --> E["Return 1 and 2<br/>Do not return the values"]
```

</details>

[Official problem](https://leetcode.com/problems/two-sum/) | [Practice](../problem-sets/two-sum-practice.md) | [Main note](../notes/05-two-sum.md) | [Repository](../../README.md)

The current Easy problem gives an unsorted int array and a target, guarantees exactly one solution and forbids reusing one element. Return original positions, not values. The current value and target bounds are plus or minus one billion, so their difference fits int. The implementation widens anyway to support its explicitly tested wider int domain without false wrapped matches.

## Baseline and repeated work

Check every pair of different positions with a long sum. There are at most n(n-1)/2 comparisons, giving O(n^2) worst-case time and O(1) auxiliary state. The repeated work is searching for a particular partner value after fixing one endpoint. Sorting a value/index copy is another valid O(n log n)-time, O(n)-space alternative, but sorting bare values would lose original indices.

## Prefix lookup

Before right, first stores only earlier indices, with the first index retained for each value. Compute needed as long. If it fits int, ask the map for that key. A present index is necessarily different from right. If absent, store the current value with putIfAbsent and continue.

Every valid pair has a later position. When that position is reached, its earlier partner is already in first, so the pair is found. A successful answer is sound because the lookup key is the exact mathematical complement and the earlier index lies in the prefix. If the scan ends without an answer, none exists under the wider library behavior.

For [3,2,4], target 6, index 0 asks for 3 before storing 3. It cannot match itself. Index 1 asks for 4 and stores 2. Index 2 asks for 2 and finds index 1, so the result is [1,2]. For [3,3], target 6, the second 3 finds the first and returns [0,1].

## Cost and edge cases

Expected time is O(n) under well-dispersed hashing; the map retains at most n keys, so space is O(n). This is not an unconditional worst-case linear-time guarantee. Null is refused. A missing answer throws rather than inventing indices; official inputs guarantee an answer. Input is never changed. Null map results are checked before unboxing. Zero is a valid index, not a missing marker.

Tests cover official examples, duplicate positions, no answer, extreme arithmetic and thousands of independently checked witnesses. The standalone class separately compiled and passed 30000 valid-pair checks. It is an original implementation, not a personal online acceptance claim. Its package adapter changes only package and class names.

Revision: explain why query precedes insertion, why the map needs indices rather than membership alone, and why widening must happen before subtraction.

## Complete Java implementation

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> first = new HashMap<>();
        for (int right=0;right<nums.length;right++) {
            long needed = (long)target - nums[right];
            if (needed>=Integer.MIN_VALUE && needed<=Integer.MAX_VALUE) {
                Integer left = first.get((int)needed);
                if (left!=null) return new int[]{left,right};
            }
            first.putIfAbsent(nums[right],right);
        }
        throw new IllegalArgumentException("no pair");
    }
}
```
