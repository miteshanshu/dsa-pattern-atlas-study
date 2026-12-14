# At Most K Odd Versus Other Ways to Count

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three ways to get the same number

The task is to count subarrays with at most `k` odd values. Three methods answer it. Only the first and the third exist as code in this repository. The second is described here so the choice is visible, and I did not implement or time it.

![Diagram: At Most K Odd Versus Other Ways to Count](../diagrams/at-most-odd-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count subarrays with at most k odd"] --> B
 B["Check every start and end: O of n squared"] --> C
 C["Prefix odd counts and a search: O of n log n"] --> D
 D["Two moving edges: O of n"]
```

</details>

[Editable diagram](../diagrams/at-most-odd-methods.mmd).

## Method 1: check every subarray

For each start, extend the end and keep a running odd count. Count the pair when the count is at most `k`. This is `bruteAtMost` in the class, and it is the oracle in the tests. It needs O(n squared) time and O(1) space. For 100000 elements the loop body runs about five billion times, which is too slow for a limit of that size. For a dozen elements it is the clearest way to check an answer.

## Method 2: prefix odd counts and a search

Let `pre[i]` be the number of odd values in the first `i` elements. The values never decrease. A subarray from `s` to `r` has `pre[r + 1] - pre[s]` odd values, so it is valid when `pre[s] >= pre[r + 1] - k`. Since `pre` is sorted, a binary search finds the smallest such `s` for each `r`, and the count for that right end is `r - s + 1`. That needs O(n log n) time and O(n) space. It gives the same left edge as the scan, and it does not need the loop to move in one direction. It is the method to reach for when a window cannot slide, for example when the queries are about arbitrary ranges.

## Method 3: two moving edges

Keep `left` and `right` and one odd counter. Both edges only move forward, so the scan is O(n) time and O(1) space. This is `AtMostOddWindow`. It needs the rule to be monotone: removing elements from the left never raises the odd count.

## Side by side

| Method | Time | Space | Needs a monotone rule |
| --- | --- | --- | --- |
| Every start and end | O(n squared) | O(1) | No |
| Prefix counts and search | O(n log n) | O(n) | Sorted prefix values |
| Two moving edges | O(n) | O(1) | Yes |

## Which one to use

For an input of 100000 elements, use the two moving edges. For a handful of elements, write the brute force first and use it to test the faster code, as the tests here do. Use prefix counts when the question changes from "count all subarrays" to something about chosen ranges, or when the rule is monotone in the prefix values but the data does not allow one pass.

## A note on exactly k

The subtraction `atMost(k) - atMost(k - 1)` costs two scans. A different way to get the exact count keeps the positions of the odd values and multiplies the gap before the first odd value of each group of `k` by the gap after the last one. That method is not implemented here, and the practice problems in this lesson do not need it.

## What the tests compare

`AtMostOddWindowTest` compares the scan with `bruteAtMost` on 3000 random arrays of length 0 to 13, with values from -4 to 4 and `k` from 0 to 5. It also pins the step ledger of the main array and checks that a cap keeps only a prefix of the steps. The standalone natives are compared with their own independent oracles in a separate harness.
