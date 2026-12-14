# Container endpoint contracts and transfer practice

I use the direct problem to practise the endpoint cap proof, then a sorted-sum problem to check whether I understand why a similar loop can need a different precondition. Both verified problems are Medium. There is no forced Easy or Hard slot. The earlier [rain-water material](../04-arrays/notes/23-trapping-rain-water.md) already supplies a separate Hard contrast without turning it into another container solution.

| Problem | Contract | Why it fits |
| --- | --- | --- |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Maximum area from two walls | A shorter endpoint caps all closer partners |
| [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | One-based positions of a unique sum pair | Sorted values bound every partner of an endpoint |

The complete current official statements, examples and ordinary Java signatures were checked on 23 November 2026. Both statements are free. These are original local explanations and adaptations, not copied editorial text or claims of online acceptance.

## Medium 11. Container With Most Water

The input describes a vertical line from `(i,0)` to `(i,height[i])` at each array position. Choose two lines that form the largest container with the x-axis. Lines cannot be tilted. Return the maximum area, not a pair of positions and not a sum of trapped water columns.

The official constraints are `2<=n<=100000` and `0<=height[i]<=10000`. The Java entry point is an ordinary instance method `public int maxArea(int[] height)` in class `Solution`. The broader repository library additionally defines null, negative, empty/singleton, full-int-height and witness behavior. Those extensions do not change the official statement.

### Increasing hints

1. Calculate the answer for a fixed pair before choosing a data structure. Which height limits the water level, and which two coordinates determine width?
2. The widest remaining pair is at the two ends. Suppose the left endpoint is shorter. Can a closer partner make that same left endpoint support more area?
3. Measure the pair first. Every closer partner for the shorter wall has no larger cap and smaller width, so remove that endpoint. Save the best over all measurements, since the next area can be smaller.

### Separate baseline explanation

Try every `left<right` and calculate `(right-left)*min(height[left],height[right])`. The pair enumeration is complete, so its maximum is correct. It uses constant auxiliary state but quadratic time. The maximum official length has 4,999,950,000 distinct pairs, so this is a small-input reference rather than the intended scale of solution.

### Separate optimized explanation

Start left at zero and right at the final index. On each iteration measure the active pair and update best. If the left height is no taller than the right height, every closer partner for the left endpoint has height cap at most that left height and smaller width. None can beat the measured pair, so remove left. Otherwise remove right by the symmetric bound.

Initially no pair has been excluded. Every removal excludes only pairs bounded by best, and best never decreases. At termination there is no active distinct pair, so every legal pair has been measured or bounded. The saved numeric maximum is therefore the answer. Equality permits either endpoint after measurement; the supplied ordinary method chooses left. No sorted-height precondition is needed.

[WaterContainers](../04-arrays/src/main/java/atlas/arrays/WaterContainers.java) contains the complete implementation and explicit library policies. This exact compiled adapter depends on that production class. It is not a standalone judge submission by itself. When adapting outside this project, include a local owning class with the algorithm and its required declarations rather than copying an unresolved import.

```java
package atlas.arrays.adapters.maxcontainer;

import atlas.arrays.WaterContainers;

/** Ordinary instance signature for the bounded official problem 11 contract. */
public class Solution {
  public int maxArea(int[] height) {
    return Math.toIntExact(WaterContainers.twoPointers(height).area());
  }
}
```

The adapter uses checked narrowing. The official maximum area is `99999*10000=999990000`, so it fits int. The library's full-int extension can exceed that bound, so an out-of-domain caller may get `ArithmeticException` rather than a silently wrapped answer. The adapter does not enforce every official size/height upper bound.

### Official examples and dry run

For `[1,8,6,2,5,4,8,3,7]`, the ordinary scan measures areas `8,49,18,40,24,6,10,4`. It returns forty-nine. The maximizing pair in zero-based library coordinates is `(1,8)`, with width seven and height cap seven. The judge wants only the numeric answer.

For `[1,1]`, the single pair has width one and height cap one. Return one. Measure before moving either endpoint so this only candidate is not lost.

Time is Theta(n) and auxiliary space is O(1), including the library's complete validation pass. The constant-sized `Work` witness is output, not an input-sized collection. Zero heights, equal heights, sorted or reverse-sorted heights and large valid arrays need no different algorithm. Do not sort, use an inclusive width, replace best with a worse candidate, or sum per-column water.

## Medium 167. Two Sum II - Input Array Is Sorted

This is a transfer exercise, not another container variant. The official array is already nondecreasing. Exactly one pair of distinct positions adds to target. Return increasing one-based positions. The solution must use constant extra space.

The current official bounds are `2<=numbers.length<=30000`, with numbers and target between minus one thousand and one thousand. The ordinary Java signature is `public int[] twoSum(int[] numbers, int target)`. Unlike container, negative values are permitted and sorted value order is required.

### Increasing hints

1. A pair is still the output, but its score is now a sum compared with target. What does sorted order tell me about every smaller partner?
2. If the left endpoint plus the largest remaining value is too small, can any other remaining partner rescue that left endpoint?
3. Remove left when sum is too small, remove right when too large, and return positions plus one on equality. Do not move according to the shorter-wall rule.

### Separate solution and why it differs

The existing [sorted positions solution](two-sum-sorted-positions.md) contains the full original explanation, increasing hints, separate ordinary-instance adapter and exact implementation dependencies. Its unchanged production helper is `PairSums.inSorted`. It first validates nondecreasing order, uses widened sums, scans inward and returns an optional immutable zero-based pair. The retained adapter adds one to both returned positions.

If the endpoint sum is too small, any other partner for left is at most the current right value, so left cannot be part of a remaining answer. If the sum is too large, any other partner for right is at least the current left value, so right cannot be part of a remaining answer. Equality returns two distinct positions because the loop requires left<right. This proof depends on sorted values, not on a nonnegative height cap.

For `[2,7,11,15]` and target nine, the endpoint sums are seventeen, thirteen and nine. Return `[1,2]`. For `[2,3,4]` and target six, the first endpoint pair already matches, returning `[1,3]`. For `[-1,0]` and target minus one, the only pair returns `[1,2]`.

The public helper takes Theta(n) time including sorted-order validation and uses O(1) auxiliary space. Its optional/record and two-element judge answer have constant size. A hash map would violate this statement's constant-extra-space condition. Sorting an unsorted copy would be a different input/ownership/position contract and is unnecessary here.

![Diagram: container endpoint contracts](diagrams/container-endpoint-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two endpoint scans need different proofs"] --> B["Container: nonnegative cap and shrinking width"]
 B --> C["Measure, then remove shorter wall; return area"]
 C --> D["Sorted pair sum: ordered values bound every partner"]
 D --> E["Sum too small: left moves; too large: right moves"]
 E --> F["Return distinct one-based positions"]
```

</details>

[Editable source](diagrams/container-endpoint-contracts.mmd).

## Local verification and limits

An independent Java 17 harness compiles the new container adapter and the retained sorted-sum adapter against their production dependencies. It checks all two official container examples and all three official sorted-sum examples, including unchanged inputs. This does not claim an online submission, acceptance or proof from examples alone.

The new container test suite compares all three approaches on every array through length eight over four nonnegative values, plus seeded full-int arrays and large structured cases. It verifies returned witness area, work counts, input ownership, validation and overflow. The unchanged sorted-sum solution retains its earlier reviewed tests. Reusing it as a contrast does not complete any later source occurrence.

Before choosing a loop, answer these questions. Does the problem want area, a sum, positions or every optimum? Are heights nonnegative or values sorted? What family does one move remove? Is the bound non-strict when zeros occur? Does the requested tie-break require a pair the walk might skip? Those contract details decide whether the familiar code shape is actually valid.

[Source note](../04-arrays/notes/24-container-with-most-water.md) | [Endpoint pattern](../patterns/opposite-endpoint-container.md) | [Worked trace](../worked-examples/container-endpoint-elimination.md) | [Container versus rain water](../comparisons/container-vs-trapped-rain-water.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
