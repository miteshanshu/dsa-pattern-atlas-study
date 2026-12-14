# Maximum container area versus summed rain water

Both questions show vertical walls and both have linear two-pointer solutions. That similarity can hide the main difference. Container chooses one pair. Rain water sums the water above all elevation bars. I write the output formula before choosing either loop.

## Different questions on the same input

For container, pair `(l,r)` gives `(r-l)*min(h[l],h[r])`. I maximize this number over all distinct pairs. Interior wall heights do not subtract from this selected rectangle. Width is the distance `r-l`.

For rain water, column `i` holds `min(leftMax[i],rightMax[i])-h[i]` under the inclusive-maxima model. I sum that depth across all columns. Every elevation bar matters. A stack implementation can instead sum disjoint horizontal layers, whose interior width is `right-left-1`.

| Aspect | Container | Rain water |
| --- | --- | --- |
| Output | Maximum pair area | Total volume above bars |
| Interior heights | Not subtracted | Subtracted per column |
| Pointer proof | Discard an endpoint family | Finalize one side's water |
| Main state | Current endpoints and best pair | Processed boundary maxima and total |
| Width trap | Use right-left | Stack layer uses right-left-1 |
| Return details | May include one maximizing pair | May include per-column depths |

The area/volume vocabulary follows each problem's model. These are unit-spaced two-dimensional diagrams, not a general physical simulation with wall thickness or arbitrary shapes.

## Small examples that separate them

For `[4,0,4]`, selecting the outer endpoints gives container area `2*4=8`. Rain water occupies only the middle unit-width column, so volume is four.

For `[4,4,4]`, the container still has area eight. Rain water is zero because every column is already at the enclosing boundary height. The extra middle wall does not change the chosen container endpoints, but it fills the entire rain-water gap.

For `[1,8,6,2,5,4,8,3,7]`, container area is forty-nine from positions one and eight. A separate rain-water calculation sums all column depths. I must not reuse forty-nine as that sum or subtract the interior heights from the container answer.

![Diagram: container vs trapped rain water](diagrams/container-vs-trapped-rain-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights 4, 0, 4"] --> B["Container selects two walls"]
 B --> C["Distance 2 times cap 4: area 8"]
 C --> D["Rain water counts middle depth: total 4"]
 D --> E["Change middle height to 4"]
 E --> F["Container stays 8; rain water becomes 0"]
 F --> G["Pair deletion and column finalization are different proofs"]
```

</details>

[Editable source](diagrams/container-vs-trapped-rain-water.mmd).

## Why their pointer moves are not interchangeable

In container, if the left height is no taller than the right height, every closer partner for that left endpoint has no larger height cap and a smaller width. After measuring the current pair, I can discard the entire left-endpoint family. The running answer is a maximum. Candidate areas may rise and fall.

The repository's rain-water pointer method compares the maxima of the already processed outside ranges. If the left processed maximum is no greater than the right processed maximum, I can finalize the next left column. A new left bar either rises above that left maximum and holds zero water there, or lies below a left boundary that is already matched by a right boundary at least as high. The running answer is a sum. Each iteration accounts for a column rather than a candidate pair.

Container equal-endpoint removal may move both ends after one measured pair. Copying that move into the rain-water code without finalizing both columns would lose contributions. Conversely, adding `leftMax-height[left]` in the container loop would solve the wrong objective even if the pointer movement looked reasonable.

## Baselines, alternatives and cost

The container baseline measures every unordered pair, taking Theta(n squared) time and constant auxiliary space. The optimized container loop takes Theta(n) time and constant auxiliary space, including nonnegative validation. It needs no sorted heights, prefix maxima or stack.

The rain-water baseline rescans maxima for each column, also taking quadratic time and constant auxiliary space. Its prefix/suffix-max method takes linear time with linear extra arrays. Its two-pointer method takes linear time with constant auxiliary state. Its monotonic stack takes amortized linear time and linear auxiliary space, closing disjoint basin layers. Equal asymptotic costs do not make these methods interchangeable.

Read the unchanged [RainWater production class](../04-arrays/src/main/java/atlas/arrays/RainWater.java) and the new [WaterContainers class](../04-arrays/src/main/java/atlas/arrays/WaterContainers.java) side by side. The former returns volume, scans and stack counts. The latter returns area, one maximizing pair, candidate count and endpoint moves. A count named scan in one contract is not automatically the same measurement in another.

## Java arithmetic and ownership

Both library families accept nonnegative full-int heights, reject null and negative values, and leave input unchanged. Both return long numeric results. Container multiplies endpoint height by position distance. Stack rain water multiplies layer depth by interior width. In either case an operand must be widened before multiplication.

On `[Integer.MAX_VALUE,0,Integer.MAX_VALUE]`, container area is 4,294,967,294 while rain-water volume is 2,147,483,647. Those are exact integer results, not float approximations. A checked int adapter belongs at the official judge boundary with that problem's own constraints, not in the general library core.

For container, fewer than two walls produce no pair and sentinel positions. For rain water, short inputs simply have zero volume. These are different outputs even when their numeric values both happen to be zero.

## Choosing the right model

If the question asks for two lines and the maximum area between them, use [container endpoint elimination](../patterns/opposite-endpoint-container.md). If it asks how much rain remains above an elevation map, use the [rain-water note](../04-arrays/notes/23-trapping-rain-water.md) and compare its three mapped techniques.

If the question asks for a pair adding to a target, neither water formula applies. Sorted pair sum depends on value order; unsorted pair sum may need hashing or a sorted indexed copy. The word two-pointers describes a shape of state, not one universal correctness proof.

Try Medium [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) and Hard [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) as a contrast. The existing Hard42 solution remains in the earlier reviewed rain-water material. This comparison does not register a later Stack, Two Pointers or other source row as complete.

## Revision questions

Why does filling the middle bar of `[4,0,4]` change only one answer? Container ignores interior elevation when scoring the chosen pair; rain water subtracts each bar. Why is `right-left-1` wrong for container? Endpoint coordinates determine distance, not the number of interior columns. What does each pointer loop discard or finalize? Container discards pairs; rain water finalizes water contributions. Why is copying a tie branch unsafe? Equal syntax does not preserve a different loop's accounting invariant.

[Container note](../04-arrays/notes/24-container-with-most-water.md) | [Worked trace](../worked-examples/container-endpoint-elimination.md) | [Practice](../problem-sets/container-endpoint-contracts.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
