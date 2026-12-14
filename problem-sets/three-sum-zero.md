# 3Sum

[Official problem 15](https://leetcode.com/problems/3sum/), Medium, free. Verified 23 November 2026 from the complete official statement and Java signature. Length 3..3000, each value [-100000,100000]. Return all unique value triples using three distinct input positions whose sum is zero. Triple order and result order are unrestricted by the judge.

## Hints, in order

First count positions, not distinct values. Equal numbers may occupy different positions. Then fix one position and ask what pair is needed. Finally sort a copy, use endpoints in the suffix, and decide how equal anchors and equal matched endpoints affect unique-value output. Try this before the solution below.

![Diagram: three sum zero trace](diagrams/three-sum-zero-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: -1,0,1,2,-1,-4"] --> B["Sorted copy: -4,-1,-1,0,1,2"]
 B --> C["Anchor -4: largest possible pair 1+2 gives total -1"]
 C --> D["Anchor -1: -1+2 supplies first zero triple"]
 D --> E["Next endpoints 0+1 supply second zero triple"]
 E --> F["Repeated -1 anchor skipped; output has two unique triples"]
```

</details>

[Editable diagram](diagrams/three-sum-zero-trace.mmd).

## Separate solution

The sorted-copy method scans each unique anchor. A low sum rules out its current left paired with every no-larger partner; a high sum rules out the current right paired with every no-smaller partner. A match is emitted, then equal endpoint values are skipped. Distinct positions are guaranteed by anchor<left<right. Repeated anchors are skipped because their value outputs were available at the first copy. Do not remove equal values from input before searching.

For [-1,0,1,2,-1,-4], sorted [-4,-1,-1,0,1,2], anchor-4 has no match. Anchor-1 finds [-1,-1,2] and [-1,0,1]. Repeated anchor-1 adds no new triple. [0,1,1] has no answer; [0,0,0] has one. All three official examples run against the retained adapter in JUnit.

This ordinary-instance adapter is retained as Maven-compiled source. It depends on atlas.arrays.ThreeSums. To adapt for the judge, remove the adapter package declaration, include or adapt that dependency and preserve the official method signature. The adapter alone is not a dependency-free paste. It converts immutable records into the required nested list shape.

```java
package atlas.arrays.adapters.threesumexact;

import atlas.arrays.ThreeSums;
import java.util.List;

public class Solution {
  public List<List<Integer>> threeSum(int[] nums) {
    return ThreeSums.bySortingAndPointers(nums, 0).stream()
        .map(t -> List.of(t.first(), t.second(), t.third()))
        .toList();
  }
}
```

The complete original implementation, baseline, proof and complexity are in [Three Sum](../04-arrays/notes/16-three-sum.md). Worst scan time is Theta(n squared), plus O(n log n) sorting and O(u) result conversion. The owned array and sorting workspace are auxiliary; nested output uses O(u) references/values. Three official bounded values fit int when summed, but the general helper still widens first to support full-int inputs. Sorting a copy preserves input order. No online submission is claimed.

Common errors are reusing an index, skipping needed duplicate copies, emitting the same values repeatedly, or returning sorted offsets as original indices. Revise by deriving why both strict comparisons discard safely and why equality needs different logic from closest search. [Closest practice](three-sum-closest.md) | [Pattern](../patterns/fixed-anchor-pair-search.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md).
