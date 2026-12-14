# Contiguous Array

[LeetCode 525](https://leetcode.com/problems/contiguous-array/), Medium. Official complete statement and Java entry checked on 23 November 2026. Given a binary array, return the maximum contiguous length containing equally many zeros and ones. Length is 1 through 100000 and each item is zero or one. The ordinary Java judge entry is `public int findMaxLength(int[] nums)`.

[Source note](../04-arrays/notes/14-longest-subarray.md) | [Arrays chapter](../04-arrays/README.md) | [Earliest-prefix pattern](../patterns/earliest-prefix-boundary.md)

## What is being optimized

For [0,1], the whole length two qualifies. For [0,1,0], either first two or last two qualify, so the answer is two rather than three. For [0,1,1,1,1,1,0,0,0], the final three ones and three zeros make length six. These are the three official examples. The answer is a length, not a count of balanced ranges and not a total number of equal-value pairs.

A valid binary array of odd length cannot itself be balanced, but it may contain a shorter balanced range. All-zero and all-one arrays have answer zero. Contiguity forbids rearranging values or selecting separated positions to manufacture equality.

## Hints before the solution

First count zeros and ones in one chosen range. What quantity is zero exactly when those counts agree?

Next assign minus one to a zero and plus one to a one. This is a way to interpret values, not permission to mutate the input. A balanced range now has transformed sum zero.

Finally ask when two boundary prefixes have the same transformed sum. To maximize the distance between those boundaries, which occurrence of the earlier prefix should be retained?

## Baseline, count balance for every range

For each start, extend the last index and add minus one for zero or plus one for one. The live balance equals ones minus zeros in that range. On balance zero, compare its length with best. Every nonempty contiguous range appears once, and equality is exactly the requested property, proving correctness.

There are n(n+1)/2 extensions, so time is Theta(n^2). Extra live algorithm state is O(1). Checking the whole binary domain costs an additional O(n), dominated by that enumeration for growing inputs. This baseline is useful for small correctness cases, not the official maximum length.

## Optimized, remember the first balance boundary

Define balance at boundary r using the first r values. A range has equal counts exactly when its end balance equals its start balance, because their difference is ones minus zeros inside the range.

Record balance zero at boundary zero. Read one value, update balance, and look up its earliest earlier boundary. The distance is the longest balanced range ending here. Store the current boundary only if that balance is new. The map uses boundary indices, so after item i the ending boundary is i+1.

Before each item, the map holds the earliest boundary for every balance already seen and best covers all earlier ends. Equal balances give exactly the valid new ranges. The earliest boundary dominates later occurrences for length, so checking just it loses no better candidate. Querying before recording preserves a strictly earlier start. After insertion, the invariant holds for the next item. At the end all ends have been considered.


![Diagram: balanced earliest prefix](diagrams/balanced-earliest-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Binary 0, 1, 0; treat 0 as -1 and 1 as +1"] --> B["Boundary 0: balance 0, earliest 0"]
 B --> C["Boundary 1: balance -1, store earliest 1"]
 C --> D["Boundary 2: balance 0, earlier boundary 0"]
 D --> E["Range 0 to 2 is balanced; length 2"]
 E --> F["Boundary 3: balance -1, earlier boundary 1"]
 F --> G["Range 1 to 3 also length 2; best remains 2"]
```

</details>

[Editable diagram source](diagrams/balanced-earliest-prefix.mmd).

For [0,1,0], start with {0:0}. At boundary one, balance is minus one, absent, so store -1:1. At boundary two, balance is zero and its earliest boundary is zero, giving length two. Do not replace 0:0 with 0:2. At boundary three, balance is minus one and earliest is boundary one, giving another length two. The final answer is two.

A simple sum window on the original binary values does not express equal counts. Even the transformed equality is not monotone: reading zero lowers balance, and reading one raises it. An imbalance can be repaired by future values, so an overshoot-based discard is unjustified.

## Complete compiled Java

Both approaches validate the complete binary input and leave it unchanged. Null is rejected. Empty input returns zero as an explicit helper extension outside the official nonempty domain.

```java
package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Official 525 methods; empty input is a helper extension. Input is never changed. */
public final class BalancedBinaryRanges {
  private BalancedBinaryRanges() {}

  public static int byRunningBalance(int[] nums) {
    validate(nums);
    int best = 0;
    for (int start = 0; start < nums.length; start++) {
      int balance = 0;
      for (int end = start; end < nums.length; end++) {
        balance += nums[end] == 0 ? -1 : 1;
        if (balance == 0) best = Math.max(best, end - start + 1);
      }
    }
    return best;
  }

  public static int byEarliestBalance(int[] nums) {
    validate(nums);
    Map<Integer, Integer> earliest = new HashMap<>();
    earliest.put(0, 0);
    int balance = 0;
    int best = 0;
    for (int i = 0; i < nums.length; i++) {
      balance += nums[i] == 0 ? -1 : 1;
      Integer start = earliest.get(balance);
      if (start != null) best = Math.max(best, i + 1 - start);
      earliest.putIfAbsent(balance, i + 1);
    }
    return best;
  }

  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value != 0 && value != 1) throw new IllegalArgumentException("binary input required");
    }
  }
}
```

The ordinary-instance adapter delegates `findMaxLength(nums)` to `BalancedBinaryRanges.byEarliestBalance(nums)`. It needs the compiled class imported from atlas.arrays. This dependency is explicit; the wrapper is not claimed to be a standalone online submission. A second adapter delegates to the baseline. Both pass all three official examples locally.

## Costs and limits

The map method performs a bounded number of map operations per item. Expected time is O(n) under suitable hash dispersion, not an unconditional worst-case linear guarantee. Storage is O(n), with at most n+1 different balances. Validation scans the whole input first and remains O(n). Balance lies in [-n,n] and length in [0,n], so both fit int for an int-sized input. The implementation never changes zeros to minus ones in the original array.

A dense table indexed by an offset balance is a possible alternative, but it needs its own allocation and index-bound proof. It is not implemented or counted as reviewed here. A frequency map answers how many balanced ranges, not how long the longest one is. A latest-boundary map can shorten the answer by forgetting useful earlier starts.

## Tests, pitfalls and revision

[Independent tests](../04-arrays/src/test/java/atlas/arrays/LongestRangesTest.java) rescan each candidate and count zeros/ones separately, rather than using the optimized transformed map as an oracle. All 511 binary arrays through length eight are checked, plus the official examples and 100000-item all-same and half-zero/half-one cases. Invalid trailing values and null inputs verify that validation is not skipped. Input equality is checked after calls.

Do not initialize boundary zero at index minus one while using boundary-based length arithmetic. Either boundary or element indexing can work, but mixing them creates an off-by-one. Do not overwrite earlier balances. Do not confuse an odd full-array length with absence of any balanced subarray.

**Why transform zero into minus one?** Then the transformed sum is ones minus zeros, and zero means equal counts. **Why not count zero as zero?** That original sum counts only ones and forgets the number of zeros. **Why keep the first index?** It gives the greatest distance to every later matching boundary. **Must a valid range contain at least one of each?** Yes, because it is nonempty and equal counts cannot both be zero.

For revision, derive the equal-prefix equation before writing the map. Compare [the exact-sum note](../04-arrays/notes/14-longest-subarray.md) with the different inequality in [Max Consecutive Ones III](max-consecutive-ones-iii.md). Official source is linked above; Java collection costs follow the Java 17 HashMap contract. No online acceptance is claimed.
