# First-negative practice: choose the right ordering

[Chapter](../README.md) | [Repository](../../README.md)

## Use the output contract as the first hint

These verified questions share fixed windows but ask for different statistics. The direct GFG question is Medium under its current official metadata, not an assumed Easy label. The two LeetCode questions are Medium 2653 and Hard 239. There is no unrelated Easy filler. The official statements, examples, constraints and current Java signatures were checked before writing the solutions. Local tests are not online judge acceptance or personal solve history.

## Medium: First Negative in Windows of Size K

Official [GFG problem](https://www.geeksforgeeks.org/problems/first-negative-integer-in-every-window-of-size-k3345/1). For each size-k window, return the earliest negative value or 0 when absent. Current Java uses static List<Integer> firstNegInt(int[] arr, int k). Older tutorials may show long[] printFirstNegativeInteger; that is not the current verified driver.

Recognition comes from earliest plus a stable per-item predicate. Active negative positions have FIFO expiry. Read the [separate original solution](../solutions/first-negative-gfg.md) after writing a direct-scan baseline. Compare indices even though the native output returns values, because duplicate values can hide identity bugs.

<details>
<summary>Hint 1: name the ordering</summary>

First means earliest original position, not smallest value. In [-2, -9, 4], the answer is -2.

</details>

<details>
<summary>Hint 2: retain successors</summary>

Keep later active negatives even while an earlier one answers. They become useful when that front leaves.

</details>

<details>
<summary>Hint 3: fix update timing</summary>

At right, expire front <= right - k, append right only if negative, then emit after right >= k -1. Empty means one zero answer, not a skipped window.

</details>

## Medium: 2653 Sliding Subarray Beauty

Official [LeetCode problem](https://leetcode.com/problems/sliding-subarray-beauty/). Return the xth smallest value in each size-k window when negative, otherwise 0. Items are in [-50, 50], so only fifty negative-value counters are needed. This is rank by value, not a FIFO negative answer. Required concepts are frequency updates, duplicate occurrence rank and a bounded domain.

The [original solution](../solutions/subarray-beauty-2653.md) gives complete native Java and a dry run. Do not apply these bucket indices to the general signed-int core. A frequency array makes a conditional domain promise, not a universal sliding-window template.

<details>
<summary>Hint 1: break the first-negative shortcut</summary>

For [-2, -9, 4], x = 1 asks for -9, whereas first negative asks for -2.

</details>

<details>
<summary>Hint 2: use the verified bounds</summary>

Store counts of -50 through -1. Ignore nonnegative values because their output is clipped to 0.

</details>

<details>
<summary>Hint 3: find the occurrence rank</summary>

Scan buckets from -50 upward and subtract each count from a remaining rank x. The first bucket taking rank to zero or below answers. If none does, leave 0.

</details>

## Hard: 239 Sliding Window Maximum

Official [LeetCode problem](https://leetcode.com/problems/sliding-window-maximum/). Return the maximum of each size-k window. Required concepts are original-index expiry, dominance by a newer at-least-as-large item and amortized endpoint operations. The [original solution](../solutions/window-maximum-239.md) proves the back-removal rule instead of reusing it on first-negative candidates.

<details>
<summary>Hint 1: distinguish expiry from domination</summary>

An expired index cannot answer any current window. An active smaller value may also be unnecessary because a newer larger value outlives it.

</details>

<details>
<summary>Hint 2: order useful values</summary>

Remove stale front indices. Before appending right, remove back indices with value <= nums [right].

</details>

<details>
<summary>Hint 3: prove what deletion preserves</summary>

The newer value is at least as large and expires later. Every future window containing the removed older candidate also contains its dominating successor. This proof does not preserve earliest negative order.

</details>

## Review without changing coverage

Run `mvn -pl 10-sliding-window -am test` from the root. The [practice tests](../src/test/java/atlas/window/FirstNegativePracticeTest.java) include every verified official example and independent sort/scan comparisons. Four standalone native/template programs were also compiled separately. No service submission is implied.

Before moving on, explain when each queue entry leaves and why that deletion cannot remove a future answer. Compare the returned array size with auxiliary state. Later source rows, including 2653-related frequency topics and Atlas 10.15, still require their own source-ordered teaching review. Return to the [comparison](../comparisons/negative-position-rank-and-extremum.md) if the loops look interchangeable.

## Visual explanation

![Diagram: First-negative practice: choose the right ordering](../diagrams/first-negative-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the exact output contract"] --> B
 B["GFG: earliest negative position"] --> C
 C["Keep all active negative indices"] --> D
 D["2653: rank negative values"] --> E
 E["Use verified bounded buckets"] --> F
 F["239: greatest value, prove dominance"]
```

</details>
