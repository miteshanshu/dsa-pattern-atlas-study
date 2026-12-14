# Range Addition Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [2848 Points That Intersect With Cars](https://leetcode.com/problems/points-that-intersect-with-cars/) (Easy): the axis is the number line, a car is a range, and a point is covered when its running total is above zero.
- [1674 Minimum Moves to Make Array Complementary](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/) (Medium): the axis is the target sum, and each pair prices every sum as zero, one or two moves with ranges.
- [798 Smallest Rotation with Highest Score](https://leetcode.com/problems/smallest-rotation-with-highest-score/) (Hard): the axis is the rotation index on a circle, and each element loses its point on a cyclic range.

Honest edges. Problem 2848 has at most one hundred points, so painting would also pass; it stays as the plainest case of the sweep. Problem 2237, which counts street positions that meet a required brightness, is a paid problem in the official catalogue, and only free problems are selected; the saved record confirms it. Problems 2772 and 2406 are also free and unused here, and stay available as alternates. The standalone solution of 798 splits its wrapped range inline, so the class method `addCyclic` is exercised by the module tests rather than by that native.

![Diagram: the practice set](../diagrams/imos-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2848: ranges on the number line"] --> B
 B["1674: ranges on the sum axis"] --> C
 C["798: cyclic ranges on a circle"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 2848 Points That Intersect With Cars (Easy)

<details>
<summary>Hint 1</summary>
Each car is an inclusive range of points. How many cars cover a point is a count you can batch.
</details>

<details>
<summary>Hint 2</summary>
Add one at the start of each car and subtract one just past its end. A point is covered when its running total is above zero.
</details>

<details>
<summary>Hint 3</summary>
Size the marks to the largest end plus two, so the stop mark of the farthest car has a home, and count points from 1 to the largest end.
</details>

### 1674 Minimum Moves to Make Array Complementary (Medium)

<details>
<summary>Hint 1</summary>
Pick a target sum s. Each pair (a, b) from the two ends costs 0, 1 or 2 moves to reach s. Which sums cost 1?
</details>

<details>
<summary>Hint 2</summary>
One move reaches s when min(a, b) + 1 <= s <= max(a, b) + limit. Start every pair at cost 2, subtract 1 on that range, and subtract another 1 at s = a + b.
</details>

<details>
<summary>Hint 3</summary>
The target sums run from 2 to 2 * limit. Sweep them once, and the answer is n plus the lowest running sum, since the baseline of 2 per pair adds up to n.
</details>

### 798 Smallest Rotation with Highest Score (Hard)

<details>
<summary>Hint 1</summary>
Count the points lost instead of the points won. The element x at index i loses its point at rotation k when its new position j = (i - k) mod n is below x.
</details>

<details>
<summary>Hint 2</summary>
The losing rotations form the cyclic range from (i - x + 1) mod n up to i. If the start is after the end, split it into [start, n - 1] and [0, end]. An element with x = 0 never loses.
</details>

<details>
<summary>Hint 3</summary>
Sweep the n rotations, keep the lowest running loss, and keep the first rotation that reaches it, since ties go to the smallest index.
</details>

## Order

Do 2848 first to see the sweep answer a coverage question by itself, then 1674 to see ranges on an axis the input never mentions, then 798 for the wrapped range. The [ledger](../worked-examples/imos-ledger.md) traces the marks and the sweeps by hand, and the three solutions ([2848](../solutions/points-intersect-cars-2848.md), [1674](../solutions/min-moves-complementary-1674.md), [798](../solutions/smallest-rotation-798.md)) embed the byte-for-byte sources each harness checks.
