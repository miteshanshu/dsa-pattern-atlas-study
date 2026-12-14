# Average practice: select, count or place the output

[Chapter](../README.md) | [Repository](../../README.md)

## Name the answer before reusing the window

These are current problem references and local executable checks, not personal solve history or accepted-submission claims. Easy 643 and Medium 1343 already have original solutions in the first fixed-window lesson. Their teaching, native source and exact packaged adapters remain unchanged. They are reused practice, not new solution credit for this row. Medium 2090 has a new original native solution.

## Easy, 643 Maximum Average Subarray I

[Official problem](https://leetcode.com/problems/maximum-average-subarray-i/). Every candidate has length exactly k and the answer is a double mean. State the positive-denominator equivalence before writing the rolling update. The current official calculation-error allowance is less than 10^-5. The direct statement's numeric domain permits an int sum, but the unchanged solution uses long so its arithmetic does not depend on that smaller bound.

<details>
<summary>Hint 1</summary>

Compare two candidate means symbolically. Which quantity is shared and positive?

</details>

<details>
<summary>Hint 2</summary>

Initialize the best state from a real complete window, especially when all values are negative.

</details>

<details>
<summary>Hint 3</summary>

Keep exact sums throughout the search. Cast before the final division so Java does not perform integer division first.

</details>

Read the [existing 643 explanation](../solutions/average-643.md) only after deriving the loop. Its [native source](../native/average-643/Solution.java) was independently recompiled and checked again without changing its bytes.

## Medium, 1343 Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold

[Official problem](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/). Count all qualifying windows. Do not return the maximum mean or the first qualifying start. The official inputs are positive, but the exact inequality can also be derived for signed values as long as the width is positive.

<details>
<summary>Hint 1</summary>

Move the positive denominator to the other side of the comparison rather than rounding every mean.

</details>

<details>
<summary>Hint 2</summary>

The comparison target is width times threshold. Form that product in long before any multiplication can overflow int.

</details>

<details>
<summary>Hint 3</summary>

Count the first complete window and each later complete window once. Equality qualifies.

</details>

The [existing threshold explanation](../solutions/average-threshold-1343.md) and [native source](../native/average-threshold-1343/Solution.java) are reused unchanged. The new core tests also check signed threshold counterexamples with arbitrary-precision products.

## Medium, 2090 K Radius Subarray Averages

[Official problem](https://leetcode.com/problems/k-radius-subarray-averages/). A radius k means width 2 * k + 1, not width k. Return every centered integer average and -1 where the complete window is missing. The statement uses truncation toward zero. Its nonnegative domain makes that equal to floor, but the broader signed helper documents the difference.

<details>
<summary>Hint 1</summary>

First decide whether the odd width fits. Build 2L * k + 1 in long so an extreme radius cannot wrap before the check.

</details>

<details>
<summary>Hint 2</summary>

A complete window ending at right has center right - k. The first complete window therefore belongs at center k.

</details>

<details>
<summary>Hint 3</summary>

Keep the sum in long, divide only when writing an output center, and distinguish the O(n) returned array from constant additional working state.

</details>

The [new original 2090 explanation](../solutions/radius-average-2090.md) includes the complete ordinary Java class and its center-index proof. The exact packaged adapter is compiled by the chapter tests. No native code calls repository helpers.

## Hard reading contrast, 644 Maximum Average Subarray II

[Official metadata link](https://leetcode.com/problems/maximum-average-subarray-ii/). The current source confirms its title, Hard difficulty and paid-only flag, but the full statement and native starter were not accessible. No full contract, implementation or acceptance is claimed. Use the independently explained [variable-length model contrast](../comparisons/average-fixed-and-variable.md) to identify why equal denominators matter. Do not infer a complete Hard solution from that contrast.

## Checks and revision

The [practice tests](../src/test/java/atlas/window/MaximumAveragePracticeTest.java) run all current official examples for the three implemented problems and independent centered direct sums. The [core tests](../src/test/java/atlas/window/MaximumAverageWindowTest.java) use BigInteger baselines for signed windows and thresholds. Independent native runners compare each program with direct enumeration. Local agreement checks implementation behavior, not online judge acceptance.

Return to the [main note](../notes/03-maximum-average-subarray.md). Explain why 643 needs a floating result, 1343 needs no division and 2090 needs integer division at every complete center. Then produce a variable-length counterexample without looking at the comparison.

## Visual explanation

![Diagram: Average practice: select, count or place the output](../diagrams/maximum-average-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[643 maximum double mean
existing source reused] --> B[1343 exact threshold count
existing source reused]
 B --> C[2090 all centered means
new original native source]
 C --> D[Derive center from right end
long sum and odd width]
 D --> E[644 Hard metadata only
full statement unavailable]
 E --> F[No implemented Hard solution
or online verdict claimed]
```

</details>
