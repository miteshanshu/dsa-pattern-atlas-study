# Precomputed Extremes Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [2908 Minimum Sum of Mountain Triplets I](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-i/) (Easy): the smallest value on each side of every peak, from a prefix minimum and a suffix minimum.
- [1014 Best Sightseeing Pair](https://leetcode.com/problems/best-sightseeing-pair/) (Medium): the best earlier partner is the prefix maximum of `values[i] + i`, kept as one running value.
- [915 Partition Array into Disjoint Intervals](https://leetcode.com/problems/partition-array-into-disjoint-intervals/) (Medium): the smallest cut where the prefix maximum is at most the suffix minimum.

Honest edges. The set has no Hard problem, because the free problems that fit this technique and were not used in earlier rows are Easy or Medium. Problem 2908 has at most fifty elements, so three nested loops would also pass; it is the plainest case of the two arrays. Problem 1014 uses a running value in place of an array, which is the same idea read once. The standalone solutions do not call the module class, so the class methods are exercised by the module tests rather than by the natives.

![Diagram: the practice set](../diagrams/prefixextreme-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2908: smallest value on each side"] --> B
 B["1014: running best earlier partner"] --> C
 C["915: prefix max against suffix min"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 2908 Minimum Sum of Mountain Triplets I (Easy)

<details>
<summary>Hint 1</summary>
Fix the middle index of the triplet, the peak. What do you want from the values before it and after it?
</details>

<details>
<summary>Hint 2</summary>
For a fixed peak, the sum is smallest when the left value and the right value are each the smallest on their side. Both must also be below the peak.
</details>

<details>
<summary>Hint 3</summary>
Build the smallest value so far from the left and from the right. For each peak, read the cell just before it and the cell just after it, and keep the least valid sum.
</details>

### 1014 Best Sightseeing Pair (Medium)

<details>
<summary>Hint 1</summary>
Rewrite the score so that one term depends only on the earlier spot and the other only on the later spot.
</details>

<details>
<summary>Hint 2</summary>
The score is (values[i] + i) + (values[j] - j). For a fixed j, which earlier spot gives the best first term?
</details>

<details>
<summary>Hint 3</summary>
Scan from the left, keep the largest values[i] + i seen before the current spot, score the current spot with it, and only then update it.
</details>

### 915 Partition Array into Disjoint Intervals (Medium)

<details>
<summary>Hint 1</summary>
Every left value must be at most every right value. Which single left value and which single right value decide that?
</details>

<details>
<summary>Hint 2</summary>
The largest left value must be at most the smallest right value. Precompute the smallest value from each position to the end.
</details>

<details>
<summary>Hint 3</summary>
Try left lengths from 1 upward with a running maximum of the left, and return the first length where it is at most the smallest of the right.
</details>

## Order

Do 2908 first to see two arrays answer a question about each side of a position, then 1014 to see the same idea reduced to one running value, then 915 to see a prefix extreme compared with a suffix extreme. The [ledger](../worked-examples/prefixextreme-ledger.md) traces the arrays by hand, and the three solutions ([2908](../solutions/mountain-triplet-2908.md), [1014](../solutions/sightseeing-pair-1014.md), [915](../solutions/disjoint-intervals-915.md)) embed the byte-for-byte sources each harness checks.
