# 3Sum Closest

[Official problem 16](https://leetcode.com/problems/3sum-closest/), Medium, free. Verified 23 November 2026. Length 3..500, values [-1000,1000], target [-10000,10000]. Select three distinct positions and return their sum closest to target. The official input promises exactly one solution. It does not ask for every triple or for original indices.

## Hints, in order

Start with three loops and compare absolute distances. Next fix an anchor in sorted data. Before discarding an endpoint, record the current candidate. Ask whether any pair eliminated by that move could be closer than the boundary just inspected. Only equality to target allows an immediate globally optimal return.

![Diagram: three sum closest frontier](diagrams/three-sum-closest-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted -4,-1,1,2; target 1"] --> B["Anchor -4: sum -3; best -3; move left"]
 B --> C["Sum -1; best -1; move left and finish anchor"]
 C --> D["Anchor -1: sum 2; distance 1 beats distance 2"]
 D --> E["Move right; suffix ends; return 2"]
```

</details>

[Editable diagram](diagrams/three-sum-closest-frontier.mmd).

## Separate solution and proof

Copy and sort. For each anchor, start at the first remaining and last positions. Update best using the widened three-value sum. If it is below target, every smaller partner using that same left produces a sum no larger, so cannot improve on the distance just checked. Discard left. If above target, all larger partners using that right produce a sum no smaller, so discard right. The pair interval shrinks. Since each anchor is considered, all discarded candidates have a checked candidate at least as close. Equality has distance zero and may return immediately.

For sorted [-4,-1,1,2], target 1: anchor-4 checks-3 then-1, improving distance 4 to 2. Anchor-1 checks 2, improving distance to 1, then the suffix ends. Return 2. For [0,0,0], target 1, return 0. Both official examples run against the retained adapter in JUnit.

The helper extends the contract to arbitrary int values and target, returns long, and chooses smaller sum on ties. For [-2,0,2,4], target 1, sums 0 and 2 tie, so it returns 0. That tie example is a helper extension, not an official unique-solution input. Three int values minus an int target have magnitude below 2^34, so subtraction and absolute distance are long-safe. This bound would not hold for an arbitrary long target.

The retained Maven-compiled ordinary-instance adapter preserves the official signature. Its checked int conversion is safe for the official [-1000,1000] value domain. Remove the adapter package declaration and include/adapt atlas.arrays.ThreeSums when moving it to a judge; it is not a standalone dependency-free class.

```java
package atlas.arrays.adapters.threesumclosest;

import atlas.arrays.ThreeSums;

public class Solution {
  public int threeSumClosest(int[] nums, int target) {
    return Math.toIntExact(ThreeSums.closestBySortingAndPointers(nums, target));
  }
}
```

Worst time is Theta(n squared), plus O(n log n) sorting. The copy costs O(n) space, with platform sorting workspace counted separately; the returned sum is O(1). The cubic baseline uses constant auxiliary space but cubic work. Full code, baseline, proof and tests are in [Three Sum](../04-arrays/notes/16-three-sum.md).

Do not return after the first improvement, use an overflowing int sum or copy unique-value enumeration's equality handling without reconsidering the objective. Null and fewer than three elements are rejected by the broader helper. Tests cover extreme ints, both tie orders, official maximum length and independent exhaustive oracles. No online acceptance is claimed. Explain why a discarded below-target row cannot contain a closer candidate, and why that proof changes if the predicate is not monotone in sorted values. [Exact practice](three-sum-zero.md) | [Pattern](../patterns/fixed-anchor-pair-search.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md).
