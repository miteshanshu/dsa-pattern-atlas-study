# Separate swaps from work spent finding them

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Separate swaps from work spent finding them](diagrams/bubble-work-and-swap-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same five inversions
Same five swaps"] --> B["2 3 4 5 6 1
Smallest starts last"]
 B --> C["One left move per pass
15 comparisons"]
 C --> D["6 1 2 3 4 5
Largest starts first"]
 D --> E["Rightward travel in one pass
9 comparisons"]
 E --> F["Inversions predict swaps
Not every comparison"]
```

</details>

[Editable diagram](diagrams/bubble-work-and-swap-count.mmd) | [SVG](diagrams/bubble-work-and-swap-count.svg)

A swap changes values. A comparison may leave them unchanged. A pass scans the active range. A mismatch counts positions different from a sorted copy. These numbers answer different questions.

## Same swaps, different comparisons

[2,3,4,5,6,1] has five inversions involving 1. Left-to-right bubble needs five passes of lengths 5,4,3,2,1. It makes 15 comparisons and 5 swaps. [6,1,2,3,4,5] also has five inversions, involving 6. One pass moves 6 to the end; a no-swap pass costs four more comparisons. Total is 9 comparisons and 5 swaps.

Strict inversion count predicts adjacent swaps, not this loop's comparison cost. Few inversions do not always make bubble linear.

## Fixed, flag and last-exchange variants

Fixed shrinking passes always make n(n-1)/2 comparisons. A flag can stop after a complete no-swap pass. A last-exchange boundary also skips the suffix certified by a pass. All retain quadratic worst-case time and constant sorting state. Strict ties keep their stability.

The HackerRank statement supplies n complete passes over n-1 pairs. Its standalone preserves that literal loop and n(n-1) comparisons. Its swap count still equals inversions. Indexed List operations are constant-time for the ArrayList in its official harness, not for every possible List implementation.

## Compare insertion and selection

Insertion sort places a next key in a sorted prefix. Its shifts follow larger preceding values. For the smallest-last case, it can scan the ordered prefix cheaply and shift it once, using linear work. Bubble's left-to-right schedule moves that last minimum left only once per pass. Adaptivity claims do not transfer unchanged between them.

Ordinary selection sort picks a minimum and makes one possibly long-distance swap per outer step. It uses few swaps, but can move an equal key past another equal key. [2A,2B,1C] can become [1C,2B,2A] after its first swap. Bubble keeps equal-key order through strict neighbor exchanges. Stable selection variants exist, so this comparison concerns the ordinary swapping version.

## Sorting or counting

If only the number of adjacent swaps needed for global sorting is requested, a faster inversion counter can avoid simulating them. If an actual exchange sequence is requested, writing it may itself take quadratic time. If mismatched positions are requested, sort a copy and compare indices, as in [1051](../solutions/height-checker-1051.md).

[3,2,1] has two mismatches and three inversions. [1,1,0,1] with k=2 needs zero moves for [1703](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/), although globally sorting it would need a swap. State the final condition first.

## Choose by constraints

For small traces or explicit bubble tasks, use this local-pass model. For efficient general sorting, choose an algorithm that meets the required bounds. [912](https://leetcode.com/problems/sort-an-array/) explicitly asks for O(n log n), so bubble is not a complete answer. Large inversion counting belongs to later merge-based or indexed-frequency source rows, which remain unfinished.

Revision means deriving both directional examples, explaining equal-key identity and matching each output to its count. See [practice](../problem-sets/bubble-sort-practice.md) and the [source note](../07-sorting-algorithms/notes/01-bubble-sort.md).
