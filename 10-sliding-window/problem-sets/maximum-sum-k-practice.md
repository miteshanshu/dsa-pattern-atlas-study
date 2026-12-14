# Practise exact-width maxima and their reductions

[Chapter](../README.md) | [Repository](../../README.md)

## Use the model, not the problem name

First identify the positions that form one candidate. Then identify the contribution made by each position. The direct task adds integers. A vowel task adds indicator values. End-card choices are not contiguous, but their unchosen middle is. Derive each reduction before copying the same loop.

These references were checked against current official statements and Java stubs on 28 November 2026. Local implementations and tests are original. Nothing here claims online acceptance or personal solve history. The broader [main note](../notes/02-maximum-sum-of-size-k.md) permits signed int input and returns an optional original-range witness; judge functions have their own narrower contracts.

## Easy: direct maximum

[GFG, Max Sum Subarray of Size K](https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1) asks for one maximum sum of a contiguous width-k range. Its current Java return type is int, but the displayed size/value limits permit sums up to 10^12. The [separate solution](../solutions/maximum-sum-gfg.md) records this contradiction and limits the exact-stub adapter to representable answers. The standalone long template and core handle the wider arithmetic.

<details>
<summary>Hint 1: identify every candidate</summary>

There are n-k+1 legal starts when k fits. Every candidate has exactly k positions, so no score comparison is needed to move its boundaries.

</details>

<details>
<summary>Hint 2: cancel the overlap</summary>

Adjacent candidates share k-1 positions. Keep their sum, remove the expired value and add the new value. Start the answer from the first full sum.

</details>

<details>
<summary>Hint 3: check the output type</summary>

Accumulate in long. The current int-return stub cannot encode every displayed valid result. Checked narrowing exposes this rather than silently returning a wrapped value.

</details>

## Medium: a contribution is not necessarily the value itself

[LeetCode 1456, Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) asks for the largest number of vowels in a length-k substring. The [solution](../solutions/maximum-vowels-1456.md) maps a lowercase vowel to one and another letter to zero. It needs one scalar count, not a full frequency-matching structure.

<details>
<summary>Hint 1: turn the score into addition</summary>

A candidate's score counts positions satisfying a predicate. Assign one to each vowel position and zero to every other position.

</details>

<details>
<summary>Hint 2: keep the same geometry</summary>

The substring must still have exactly k characters. Removing an old vowel decrements the count; adding a new vowel increments it. Compare after both changes.

</details>

<details>
<summary>Hint 3: avoid an unnecessary array</summary>

Evaluate the vowel predicate on the outgoing and incoming characters directly. The conceptual zero/one array need not be allocated. The score lies between zero and k.

</details>

## Medium: turn end picks into one fixed block

[LeetCode 1423, Maximum Points You Can Obtain from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) requires exactly k cards from the two ends. The [solution](../solutions/card-points-1423.md) proves that every choice leaves one contiguous block of n-k cards, then minimizes that leftover sum.

<details>
<summary>Hint 1: look at what remains</summary>

After left-end and right-end picks, the untouched cards form a middle interval. Its length is n-k, regardless of the order of picks.

</details>

<details>
<summary>Hint 2: reverse the objective</summary>

The original total is fixed. Maximizing chosen points is the same as minimizing the left-behind block sum. Scan all blocks of width n-k.

</details>

<details>
<summary>Hint 3: handle the empty complement</summary>

When k=n, no cards remain. Return the total rather than calling a positive-width scan with zero. For k<n, initialize one full leftover block and roll its minimum.

</details>

## Hard contrast, not an implemented solution

[689, Maximum Sum of 3 Non-Overlapping Subarrays](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/) requires three disjoint length-k ranges and a lexicographically smallest start triple. One scalar best window does not preserve compatibility between three choices. The largest individual windows may overlap. This is a verified contrast only, not a claimed Hard solution or completed later source row.

## Review after coding

Explain the exact observation point, first and final candidate, absence contract and output type. Show why the direct signed core cannot default to zero, why the vowel score can be zero, and why the card complement may have width zero. Compare the independent baselines in the [tests](../src/test/java/atlas/window/MaximumSumKPracticeTest.java) with the production recurrence instead of testing the same recurrence twice.

## Visual explanation

![Diagram: Practise exact-width maxima and their reductions](../diagrams/maximum-sum-k-maximum-sum-k-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Direct integer score] --> B[Maximum fixed width sum]
 B --> C[Character predicate score]
 C --> D[Maximum vowel indicator sum]
 D --> E[End picks leave one middle block]
 E --> F[Minimum fixed leftover sum]
 F --> G[Several disjoint blocks need more state]
```

</details>
