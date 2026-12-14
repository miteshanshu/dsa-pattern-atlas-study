# At Most Difference Versus Prefix Sums

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three ways to get the same number

The task is to count subarrays whose sum is exactly `S`. Three methods answer it, and all three exist as code in `AtMostDifferenceWindow`. I did not time them. The costs below come from the loops.

![Diagram: At Most Difference Versus Prefix Sums](../diagrams/at-most-difference-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count subarrays with sum exactly S"] --> B
 B["Check every start and end: O of n squared"] --> C
 C["Prefix sums in a map: O of n"] --> D
 D["Two window counts, subtracted: O of n"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-methods.mmd).

## Method 1: check every subarray

For each start, extend the end and keep a running sum. Count the pair when the sum equals `S`. This is `bruteExactly` in the class, and it is the oracle in the tests. It needs O(n squared) time and O(1) space. For 100000 elements the loop body runs about five billion times, which is too slow. For a dozen elements it is the clearest way to check an answer.

## Method 2: prefix sums in a map

Let `pre[i]` be the sum of the first `i` elements. A subarray from `s` to `r` has sum `pre[r + 1] - pre[s]`, so it matches when `pre[s] = pre[r + 1] - S`. Keep a map from each prefix sum to how many times it was seen, and for each right end add the count stored for `pre - S`. That is `countExactlyByPrefix`. It needs O(n) expected time and O(n) space for the map. It accepts negative values, which the window does not.

## Method 3: the difference of two window counts

Run the window with budget `S` and again with budget `S - 1`, then subtract. That is `countExactly`. Each run is O(n) time and O(1) space. It needs every value to be non-negative, because the window needs removing a value to never raise the sum.

## Side by side

| Method | Time | Space | Needs non-negative values |
| --- | --- | --- | --- |
| Every start and end | O(n squared) | O(1) | No |
| Prefix sums in a map | O(n) expected | O(n) | No |
| Difference of window counts | O(n) | O(1) | Yes |

## Which one to use

When values can be negative, use the prefix-sum map. When values are non-negative, both linear methods work, and the window uses no extra memory. The window also carries over to rules that have no prefix-sum form, which is the reason this lesson teaches it. The practice problems count substrings with every vowel, and subarrays by their maximum. A prefix-sum map does not apply to those directly. For a handful of elements, write the brute force first and use it to test the faster code.

## What the tests compare

`AtMostDifferenceWindowTest` compares `countAtMost` with `bruteAtMost`, and `countExactly` with both `bruteExactly` and `countExactlyByPrefix`, on 3000 random arrays of length 0 to 13 with values from 0 to 3 and targets from 0 to 6. It also pins the step ledger of the main array and checks that a cap keeps only a prefix of the steps. One test shows the prefix-sum count returning 3 on `1 -1 1` with target 1 while the window class refuses that array. The standalone natives are compared with their own independent oracles in a separate harness, and the prefix-sum method is not used there.

## A note on the sum of the answer

The count of exact matches on a long run of zeros is `n(n+1)/2`. All three methods return a `long` in this class for that reason.
