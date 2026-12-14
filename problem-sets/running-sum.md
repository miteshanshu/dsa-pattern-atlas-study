# Running Sum of 1d Array: retain a prefix instead of recomputing it

[Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/), LeetCode 1480, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

Output i contains the sum of a prefix ending at i. Adjacent answers share all but one value, so recomputing every prefix repeats work.

## Increasing hints

1. Write out answers for the first three positions.
2. Answer i is answer i - 1 plus the original value at i.
3. If mutation is allowed, the input array can hold the earlier prefix result.

## Original solution

Recomputing prefixes uses 1 + 2 + ... + n additions, giving O(n²) time. The in-place method starts at index 1 because index 0 is already its own prefix sum. Replace each later value with the previous prefix total plus its current original value.

For `[1,2,3,4]`, index 1 changes the array to `[1,3,3,4]`. Index 2 then uses the updated 3 and the original current 3, producing `[1,3,6,4]`. Index 3 produces `[1,3,6,10]`. Before processing i, all earlier positions are prefix sums and positions i onward still hold their original values. This invariant justifies using the left neighbour's updated value.

## Implementation and contract choice

Use `AtlasPractice.prefixInPlace` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). It mutates and returns the same array. It rejects null and uses checked int addition. If an out-of-contract overflow happens after earlier updates, the array can be partly changed. That policy is explicit, not transactional.

Under the original bounds, prefixes fit int. A fresh-output version is preferable when the caller still needs original values or when failure must leave input untouched. This repository's traversal example demonstrates a separate fresh-output transform rather than pretending both ownership choices are identical.

## Complexity and checks

There is one update for each position after the first, so time is O(n). This in-place method uses O(1) auxiliary space and no new output array. Tests check the exact returned reference, expected updates, empty input and overflow. Empty input is a utility extension beyond the original problem's positive length.

[Linear traversal](../patterns/linear-traversal.md) | [Array ownership](../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md) | [Root](../README.md)
