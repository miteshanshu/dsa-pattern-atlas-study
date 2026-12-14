# Choose practice by the requested output and limits

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Choose practice by the requested output and limits](diagrams/bubble-sort-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check requested output
And the input limits"] --> B["HackerRank Easy
Print exact swap count"]
 B --> C["1051 Easy
Count mismatched positions"]
 C --> D["Complete original functions
For both Easy tasks here"]
 D --> E["912 Medium needs O n log n
Bubble is not sufficient"]
 E --> F["1703 Hard groups k ones
Different target state"]
 F --> G["Medium and Hard extensions
Not full solutions here"]
```

</details>

[Editable diagram](diagrams/bubble-sort-practice.mmd) | [SVG](diagrams/bubble-sort-practice.svg)

Titles, difficulties, complete statements and native Java starters were checked on 25 November 2026. LeetCode 1051, 912 and 1703 are free rather than paid-only at that check. HackerRank marks its task Easy. No online acceptance or personal solve is claimed.

## Easy, Sorting: Bubble Sort, HackerRank

[Official task](https://www.hackerrank.com/challenges/ctci-bubble-sort/problem) asks for a sorted array's swap count, first element and last element printed in exactly three lines. The native Java function is `public static void countSwaps(List<Integer> a)` inside Result. Its main builds an ArrayList. Length is 2 through 600 and values are 1 through 2000000.

First decide where the counter belongs. Next notice only strict inverted pairs swap. Finally preserve the supplied schedule and print its punctuation exactly. The [separate solution](../solutions/hackerrank-ctci-bubble-sort.md) has the complete function and stdout checks. Its comparison count differs from the shrinking library loop.

## Easy 1051, Height Checker

[Official task](https://leetcode.com/problems/height-checker/) asks how many current positions differ from nondecreasing height order. There are at most 100 heights, each from 1 through 100. A small quadratic demonstration fits, but the answer is not a swap count.

First keep the current positions. Next build the sorted copy. Finally count indices whose values differ. Sorting the original first would lose the evidence. The [separate solution](../solutions/height-checker-1051.md) implements bubble on a copy and explains its O(n) extra space. A bounded-frequency method is another option, not required for this demonstration.

## Medium 912, Sort an Array, selection extension

[Official task](https://leetcode.com/problems/sort-an-array/) explicitly requires O(n log n) without built-in sorting for up to 50000 values. Bubble is not a complete answer. Read the constraint first, reject the quadratic method, then study an appropriate merge or heap approach in its own source row. No 912 standalone or full solution is claimed here.

Reverse distinct length 50000 requires 1249975000 comparisons and swaps in shrinking bubble. An early-exit flag cannot remove these required exchanges. Sample success is not enough to satisfy the time contract.

## Hard 1703, Minimum Adjacent Swaps for K Consecutive Ones, target extension

[Official task](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/) asks to group some k ones, with up to 100000 binary values. It does not ask to sort. [1,1,0,1] with k=2 already has answer zero.

First extract positions of ones rather than simulate moves. Then remove the unit spacing required between consecutive chosen ones. Subtracting each one's rank leads toward median distances over a window and prefix sums. This is an explained connection, not a complete Hard solution. Boundary arithmetic and a full proof need their own treatment.

## Check understanding

Does one ordered pair certify sortedness? No. Do mismatch count and inversion count agree? Not generally. Does minimizing adjacent swaps also minimize comparisons? No. Does changing the last-exchange bound break stability? Not while strict neighbor swaps preserve equal-key order. Does a constant-space core make a sorted-copy solution or snapshot trace constant-space? No.

Use [adjacent repairs](../patterns/adjacent-exchange-repair.md), [repeated passes](../patterns/repeated-sorting-passes.md) and [the comparison](../comparisons/bubble-work-and-swap-count.md) to justify each answer.
