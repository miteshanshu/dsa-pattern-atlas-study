# Choose the candidate lengths before comparing means

[Chapter](../README.md) | [Repository](../../README.md)

## Exactly k preserves denominator order

In the [main model](../notes/03-maximum-average-subarray.md), all windows have one common positive width. For any two candidates, multiplication by that width preserves their average order. A running sum visits every fixed-width start in O(n) time. Negative values do not break this argument, because the multiplier is positive even when the sums are not.

Do not replace this proof with the vague statement that larger sums always mean larger averages. A sum of 10 over two items has mean 5, while a sum of 12 over three has mean 4. Different denominators change the comparison. The larger sum can be the worse mean.

## At least k is not exactly k

For [10, 0, 10] and k = 2, the two exact-length candidates each average 5. Allowing length 3 admits the whole array, whose mean is 20/3. Any algorithm that checks only width 2 misses that better legal candidate. Conversely, returning the maximum item 10 violates the minimum length.

A possible approach to the variable-length model is to test a proposed mean x. A range has mean at least x exactly when the sum of its values minus x per item is nonnegative. The lower-bound constraint still matters when choosing prefixes. This is a different feasibility problem, not a modification that says to shrink whenever the current mean decreases. The [CP-Algorithms discussion](https://cp-algorithms.com/others/maximum_average_segment.html) describes the average-to-shifted-sum reduction. A later source row owns sliding-window feasibility with binary search. Mentioning that reduction does not complete the later row or supply an implemented Hard solution here.

The official [644 metadata](https://leetcode.com/problems/maximum-average-subarray-ii/) currently identifies Maximum Average Subarray II as Hard and paid-only. Its full statement and starter were unavailable in the source check. That link is a reading contrast, not evidence of a verified complete contract, native implementation or accepted submission.

## No length restriction has a simple boundary

If any nonempty length is permitted, no average can exceed the largest item. Selecting that item alone reaches the bound. A fixed-window pass with an arbitrary width would solve the wrong candidate set. The interesting work in these problems comes from the length or placement constraints, not from division itself.

## Maximum, threshold count and centered output

Easy [643](../solutions/average-643.md) asks for one maximum double mean. Medium [1343](../solutions/average-threshold-1343.md) asks how many exact-width means meet a threshold. Medium [2090](../solutions/radius-average-2090.md) asks for truncated integer means at all centers, with -1 at incomplete boundaries. All can reuse fixed-window sums, but their answer states differ. Reusing a loop does not make max, count and an output array interchangeable.

The core record preserves an exact numerator and length. The 643 judge wants an approximate double. The 2090 judge intentionally discards a fraction. A community problem that floors a negative average can require a different integer from Java's truncation. See the [arithmetic guide](../patterns/average-exact-selection.md) before converting an answer just because its type looks familiar.

## Arrays and streams retain different state

The array version reads the outgoing item directly at right - width. In a true stream, that item may no longer be available. A queue or ring buffer stores the previous width items, requiring O(k) storage. A prefix table uses O(n) storage but supports more range queries. The rolling array pass uses O(1) working storage because the original array remains available, not because history has stopped mattering.

Before choosing an approach, name the legal lengths, the required output, the tie rule and the arithmetic contract. The [practice route](../problem-sets/maximum-average-practice.md) checks these decisions before showing a solution.

## Visual explanation

![Diagram: Choose the candidate lengths before comparing means](../diagrams/average-fixed-and-variable.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Exactly k items?] --> B[Common positive denominator
compare exact sums]
 B --> C[At least k instead?]
 C --> D[Different denominators
fixed width can miss winner]
 D --> E[Any nonempty length?]
 E --> F[Maximum item alone
reaches largest mean]
 F --> G[Then name the output
maximum count or every center]
```

</details>
