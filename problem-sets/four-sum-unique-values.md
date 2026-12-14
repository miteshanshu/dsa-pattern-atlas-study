# 18. 4Sum: unique value quadruplets

[Official problem](https://leetcode.com/problems/4sum/). Checked 23 November 2026 against complete official question data. Medium, free, frontend/internal 18. Length 1..200, values and target in [-10^9,10^9]. Choose four distinct positions and return every unique value quadruplet, in any order. Equal values at different positions are allowed. Repository output is deterministic sorted values, not original indices.

## Why the pattern fits

Two anchors leave a suffix Pair Sum problem. Sorting makes each pointer move exclude an impossible block. The limits support cubic work; quartic enumeration is the teaching baseline, not the selected solution. Duplicates and negative values require explicit value uniqueness and safe sums.

## Increasing hints

1. Write four increasing index loops to make distinct positions unambiguous.
2. Fix the first two choices. What order would make the last pair searchable without another pair of loops?
3. Sort a copy and walk the suffix inward. Prove which endpoint can be discarded after a strict comparison.
4. Skip equal a values globally, equal b values only after the first b for this a, and used endpoint values after equality. Do not remove duplicate input values globally.

![Diagram: four sum unique values](diagrams/four-sum-unique-values.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1,0,-1,0,-2,2; target 0"] --> B["Sorted: -2,-1,0,0,1,2"]
 B --> C["Anchors -2,-1 find 1,2"]
 C --> D["Anchors -2,0 find 0,2"]
 D --> E["Anchors -1,0 find 0,1"]
 E --> F["Three unique value answers"]
```

</details>

[Editable diagram](diagrams/four-sum-unique-values.mmd).

## Original solution and proof

Use the [complete compiled FourSums implementation](../04-arrays/src/main/java/atlas/arrays/FourSums.java), embedded with full explanation in the [main note](../04-arrays/notes/17-four-sum.md). The adapter below converts its records to the nested-list shape required by the official Java signature.

All candidates satisfy a<b<left<right. For fixed anchors, a sum below target rules out every remaining pair using left; a sum above target rules out every pair using right. Equality can skip equal endpoint values because they only repeat the same answer. First eligible equal anchors leave enough later copies for every repeated-value solution. These facts prove completeness. The three duplicate rules prove uniqueness.

## Both official examples

For [1,0,-1,0,-2,2], target 0, sort to [-2,-1,0,0,1,2]. Anchors-2,-1 find 1,2. Anchors-2,0 find 0,2. Anchors-1,0 move right from 2 to 1 and find 0,1. Return [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]. The [full dry run](../04-arrays/notes/17-four-sum.md#detailed-dry-run) shows every suffix state.

For [2,2,2,2,2], target 8, first anchors 2,2 and endpoints 2,2 give one answer. All later equal anchors are skipped. Return [[2,2,2,2]], not five copies and not an empty list.

## Retained ordinary-instance adapter

This file compiles in its own package with atlas.arrays.FourSums on the classpath. It is not a standalone judge paste. A valid single-file submission would need its package removed and the helper included or inlined. No online acceptance is claimed.

```java
package atlas.arrays.adapters.foursum;

import atlas.arrays.FourSums;
import java.util.ArrayList;
import java.util.List;

/** Retained ordinary-instance adapter. Requires FourSums on the classpath. */
public class Solution {
  public List<List<Integer>> fourSum(int[] nums, int target) {
    List<List<Integer>> answer = new ArrayList<>();
    for (FourSums.Quadruple q : FourSums.bySortingAndPointers(nums, target)) {
      answer.add(List.of(q.first(), q.second(), q.third(), q.fourth()));
    }
    return answer;
  }
}
```

## Complexity and boundaries

Selected search takes O(n cubed+n log n+u) time and O(n+u) resident storage, including clone and output. There is no deduplication set in the selected method. The baseline's TreeSet insertion cost is separate. Both methods return values, not original indices.

Check short inputs in the library extension, repeated anchors, all zeros, no answer, reversed input and overflow traps. Four 1000000000 values total 4000000000, not-294967296. The official int target is compared with a widened sum. The library additionally accepts arbitrary long target and full-int input. Both official examples run through this exact adapter in [local tests](../04-arrays/src/test/java/atlas/arrays/FourSumsTest.java).

[Four Sum](../04-arrays/notes/17-four-sum.md) | [pattern](../patterns/two-anchors-pair-frontier.md) | [four-array comparison](four-array-zero-counts.md) | [root](../README.md)
