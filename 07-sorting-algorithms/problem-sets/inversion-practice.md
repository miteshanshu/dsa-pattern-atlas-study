# Inversion practice: identify the counted object

[Count Inversions](../notes/14-count-inversions.md) | [Sorting chapter](../README.md) | [Root](../../README.md)

## State the answer before selecting merge sort

The source mapping is Merge Sort Modification. The main exercise is the library's exact strict pair count, verified against exhaustive and random quadratic models. These official practice problems develop nearby distinctions. They do not all require merge counting, and a warm-up is not evidence that the next source row is complete.

![Diagram: inversion-practice](../diagrams/inversion-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent practice questions"]
 space
 B["1051: count misplaced positions<br/>Not inversion pairs"]
 space
 C["775: detect a nonlocal inversion<br/>Existence, not total"]
 space
 D["315: smaller values per original index<br/>Their sum is the inversion total"]
```

</details>

## Easy 1051, Height Checker

[Official statement](https://leetcode.com/problems/height-checker/) | [Separate solution](../solutions/inversion-height-1051.md)

Return how many positions differ from the expected nondecreasing order. Length is 1 through 100, heights 1 through 100. This is a deliberate counterexample to treating every disorder measure as inversion count. Sorting and careful comparison fit. Minimum swaps and number of inverted pairs are not requested.

First hint: write the expected value at every position without changing the original. Second hint: clone and sort, then compare matching positions. Final hint: increment once for a mismatch, regardless of how many smaller values lie later. For [3,2,1], predict two mismatching positions, not three inversions. The native implementation returns only the mismatch count and leaves its input unchanged.

## Medium 775, Global and Local Inversions

[Official statement](https://leetcode.com/problems/global-and-local-inversions/) | [Separate solution](../solutions/inversion-ideal-775.md)

The input is a permutation 0 through n-1, length up to 100000. Decide whether global and adjacent inversion totals are equal. Pair counting would work but does unnecessary work for this yes/no output. The useful recognition step is that every local inversion already belongs to the global set.

First hint: ask what would make global strictly larger. Second hint: look for an inversion whose indices differ by at least two. Final hint: when right is j, compare a [j] with the maximum in positions 0 through j-2. Extend that maximum by exactly one value on each step. Do not include j-1, because adjacent inversions are allowed. The solution uses linear time and constant auxiliary storage.

## Hard 315, Count of Smaller Numbers After Self

[Official statement](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | [Separate solution](../solutions/inversion-smaller-315.md)

Length is 1 through 100000, values from -10000 through 10000. Return a count for every original position. A single inversion total loses the requested ownership. Indexed merges fit because every right-half occurrence came from a later original position.

First hint: keep original indices while ordering values. Second hint: when a left occurrence is selected, count how many strictly smaller right occurrences have already moved. Final hint: ties must select left before moving the equal right occurrence; add the moved-right count to the answer at the left occurrence's original index. The sum of all returned counts must equal the total strict inversion count, which is a useful cross-check but not a replacement for checking each position.

## Validation route

The [JUnit class](../src/test/java/atlas/sorting/InversionCounterTest.java) checks the eight official examples, independent models, duplicates, signed values, input preservation and large boundaries. Standalone native classes compile in isolation and each pass 8000 seeded independent checks. Those isolated harnesses do not run the official/large-boundary checks again; those are separate JUnit coverage. No online acceptance or personal-solving claim is made.

For revision, classify [3,2,1] under all three outputs. Give an input where equal values would break a careless tie rule in 315. Explain why a linear existence scan does not supply the exact total asked by the main library exercise. Then compare a true scaled-pair condition with classic inversions before reusing the same branch rule.
