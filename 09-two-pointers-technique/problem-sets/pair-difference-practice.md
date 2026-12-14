# Pair-difference practice from counting to rank

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: pair-difference-practice](../diagrams/pair-difference-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2006 Easy: index choices"] --> B["532 Medium: unique values and zero"]
 B --> C["719 Hard: rank with multiplicity"]
 A --> D["Matching run product"]
 B --> E["One settled lower value"]
 C --> F["At-most count; first true threshold"]
```

</details>

## Three verified contracts

Easy [2006. Count Number of Pairs With Absolute Difference K](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/) counts index pairs under positive k. Practice sorted runs and multiplicity. Read the [sorted solution](../solutions/count-difference-2006.md) after the hints, then compare the existing [hashing alternative](../../08-hashing/solutions/difference-pairs-2006.md).

Medium [532. K-diff Pairs in an Array](https://leetcode.com/problems/k-diff-pairs-in-an-array/) counts unique value pairs, allowing zero. Practice distinct-index protection and duplicate-value retirement. Read the [solution](../solutions/unique-difference-532.md).

Hard [719. Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) ranks index-pair distances with multiplicity. Practice a monotone count inside answer search. Read the [solution](../solutions/sorted-rank-distance-719.md).

The statements, constraints and Java starters are checked against official sources. No online accepted verdict or personal solve history is claimed. Each ordinary native source has an exact package/class-only adapter and independent local execution checks.

## Hints in increasing detail

<details>
<summary>2006 hint 1, identify repeated choices</summary>

After sorting, a positive target matches different run values. How many occurrence pairs connect p lower copies to q upper copies?

</details>

<details>
<summary>2006 hint 2, count a whole match before moving</summary>

Add p&#42;q, then advance both complete runs. For too-small gaps move right; for too-large gaps move left. Keep right strictly ahead. The official positive k means the zero-run choose-two branch is unnecessary here.

</details>

<details>
<summary>532 hint 1, settle a lower value once</summary>

A fixed lower value has just one possible upper value at distance k. Equal lower occurrences should not create another value pair.

</details>

<details>
<summary>532 hint 2, separate zero from self-pairing</summary>

Start with two distinct positions and normalize right after left skips a duplicate run. At equality add one and retire all copies of the lower value. For zero, two actual copies are required.

</details>

<details>
<summary>719 hint 1, change the question to a threshold</summary>

For a proposed distance D, count index pairs with distance at most D. Why does this count never decrease as D grows?

</details>

<details>
<summary>719 hint 2, count a sorted suffix at every right</summary>

Advance left while the gap is too large, add right-left, and search the first distance with cumulative count at least k. Sort once before the binary search.

</details>

## Revision route

First compare the three outputs on the same duplicate-heavy array. Then derive the forward-pointer inequalities and multiplicity formulas. Implement a quadratic oracle before optimizing. Explain the threshold count independently before wrapping it in rank search. A returned rank should satisfy C(D)>=k and, when D>0,C(D-1)<k.
