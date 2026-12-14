# Practise threshold, complement and signed dominance

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Read the objective first

[Medium 209 Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) is the direct positive-value threshold problem. [Medium 1658 Minimum Operations to Reduce X to Zero](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/) changes the output to end removals and an exact retained middle. [Hard 862 Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) permits signed values and needs a prefix deque. These are verified official titles, difficulties, examples, bounds and Java starters. They are not personal solve claims or online verdicts.

No unrelated Easy problem is inserted to fill a label. Earlier 209/862 teaching and implementations stay unchanged. This occurrence supplies separate original solutions under its own paths, and the signed contrast does not complete a later source row.

## 209 hints

<details><summary>Hint 1: start with a range invariant</summary>

The official input is strictly positive. A sufficient range remains sufficient when extended. Every later end from an already recorded start is longer.

</details>

<details><summary>Hint 2: decide when to measure</summary>

Add right, then record while sum>=target before removing left. More than one removal can be useful. The answer is a minimum, not a count of ranges.

</details>

<details><summary>Hint 3: separate absence</summary>

Keep best 0 until a sufficient range is seen. Use long for accumulation. Official target is positive, so the simple shrink loop cannot walk beyond the current nonempty range. The checked teaching API has a separate target-zero guard.

</details>

Then read the [original 209 solution](../solutions/target-minimum-209.md).

## 1658 hints

<details><summary>Hint 1: look at what remains</summary>

Removing a prefix and suffix leaves one middle interval. Its sum must equal total-x.

</details>

<details><summary>Hint 2: reverse the length objective</summary>

Fewest removals means longest retained middle. Find exact sum total-x, not shortest sum at leastx.

</details>

<details><summary>Hint 3: handle the empty middle</summary>

If total-x<0, impossible. If it is 0, strictly positive values force retaining nothing, so remove alln. Otherwise shrink while sum>keep and update maximum length on equality.

</details>

Then read the [original 1658 solution](../solutions/target-end-removal-1658.md).

## 862 hints

<details><summary>Hint 1: break the ordinary window</summary>

[1,-3, 4], k 4 has answer 1 although the running prefix never reaches 4. Removing a negative may increase the sum.

</details>

<details><summary>Hint 2: translate boundaries</summary>

Use prefix[end]-prefix[start]>=k. A later start with an equal-or-smaller prefix dominates an older start for future ends.

</details>

<details><summary>Hint 3: give deque ends separate jobs</summary>

At the front, record and retire starts that reachk now. At the back, remove starts dominated by the current prefix. Then append the current end as a future start. Store prefixes in long and keep indices in increasing order.

</details>

Then read the [original 862 solution](../solutions/target-signed-shortest-862.md).

## Practice review

For 209 explain safe start retirement. For 1658 derive the complement equation and empty-middle case. For 862 justify both pop loops independently. All three native classes compile separately; packaged adapters preserve their exact implementation after package/class changes. Local testing does not establish online acceptance.

## Visual explanation

![Diagram: Practise threshold, complement and signed dominance](../diagrams/target-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["209 asks shortest positive sufficient range"] --> B
 B["Prove record-before-retirement"] --> C
 C["1658 asks fewest end removals"] --> D
 D["Keep longest exact-sum middle instead"] --> E
 E["862 permits negative values"] --> F
 F["Use distinct front-success and back-dominance proofs"]
```

</details>

[Diagram source](../diagrams/target-sum-practice.mmd) | [Sliding Window](../README.md)
