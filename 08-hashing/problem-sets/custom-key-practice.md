# Custom key practice: choose the equality first

[Hashing](../README.md) | [Repository](../../README.md)

These problems share a container idea but need different state equality. Do not reuse one normalization rule just because every solution has a map or set. Official frontend IDs, titles, difficulties, statements and Java starters were checked on 2026-11-26. Local tests do not establish an online verdict.

![Diagram: Custom key practice: choose the equality first](../diagrams/custom-key-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{Swapped ends equal?} -->|yes| B[1128: canonical pair]
 A -->|no| C{Exact coordinate cell?}
 C -->|yes| D[874: ordered packed cell]
 C -->|no| E[149: direction per anchor]
```

</details>

[Editable source](../diagrams/custom-key-practice.mmd).

## Easy 1128 Number of Equivalent Domino Pairs

The [official problem](https://leetcode.com/problems/number-of-equivalent-domino-pairs/) treats reversed ends as equivalent. It practises canonical unordered pairs and streaming frequency counts. Each incoming item contributes one pair with every earlier equivalent item.

<details>
<summary>Hint 1: define equality</summary>

Write the two orientations of a domino. Which two scalar values would be identical for both orientations without changing the input?

</details>

<details>
<summary>Hint 2: count by the later index</summary>

If c earlier dominoes have the same canonical key, how many new valid index pairs appear when the current domino arrives? Read c before updating it.

</details>

<details>
<summary>Hint 3: choose the representation</summary>

Use a primitive record (min, max), then add its earlier frequency and increment. The official 1..9 domain also permits a small direct count table. Prove that bound before using a decimal encoding.

</details>

Read the separate [proof, trace and native solution](../solutions/domino-1128.md) after trying. An ordered pair would split rotations that should match.

## Medium 874 Walking Robot Simulation

The [official description](https://leetcode.com/problems/walking-robot-simulation/description/) practises exact ordered coordinate membership. The robot must check every next unit cell against the obstacle set. Unlike dominoes,(x, y) and (y, x) usually describe different places.

<details>
<summary>Hint 1: keep coordinate order</summary>

List two different cells that have the same x+y. A key must distinguish them. What two fields completely identify one blocked cell?

</details>

<details>
<summary>Hint 2: prove an exact packed key</summary>

Put the 32 bits of x in one half of a long and the 32 bits of y in the other. Widen before shifting and mask the low lane. Write the inverse to justify exactness.

</details>

<details>
<summary>Hint 3: simulate one attempted step</summary>

Keep a heading, form the next cell and check membership before moving. A blocked step ends only that move command. Update the best squared distance using long intermediates. Check the origin-obstacle example.

</details>

Read the separate [invariant, bounds and native solution](../solutions/robot-874.md). A guessed multiplier can merge cells. A check only at the command endpoint can jump over an obstacle.

## Hard 149 Max Points on a Line

The [official problem](https://leetcode.com/problems/max-points-on-a-line/) practises canonical rational directions relative to one anchor. It asks for exact collinearity, not approximate floating slopes. Official points are unique.

<details>
<summary>Hint 1: hold one anchor fixed</summary>

Two points determine a displacement from the anchor. For another point on the same line, how are those displacement components related? Why should opposite rays count together?

</details>

<details>
<summary>Hint 2: normalize the ratio</summary>

Reduce (dy, dx) by gcd and fix the sign so equivalent directions have one spelling. Handle vertical and horizontal directions. Compute differences in long before subtraction can overflow int.

</details>

<details>
<summary>Hint 3: reset counts per anchor</summary>

Count normalized directions in a new map for each anchor. The earliest index on an optimal line sees all its other points later. If supporting duplicate coordinates as an extension, separate zero displacements and add those copies to the best direction count.

</details>

Read the separate [proof, costs and native solution](../solutions/line-149.md). One direction shared across different anchors can merge parallel lines, so it is not a global line key.

## Compare before coding

| Problem | Equality | Preserves |
| --- | --- | --- |
|1128|Ends may swap|Unordered two faces|
|874|Both coordinates match|Ordered exact cell|
|149|Reduced ratio at one anchor|Unoriented direction|

The [representation comparison](../comparisons/records-packing-fingerprints.md) separates records, reversible packing, copied vectors and lossy fingerprints. The [state ledger](../worked-examples/custom-state-ledger.md) shows actual compiled output. Before coding, find a pair of states your proposed shortcut would accidentally merge. After coding, compare against an independent small oracle, repeat calls and check input ownership.
