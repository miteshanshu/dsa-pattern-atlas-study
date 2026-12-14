# Practice: three problems on orders with repeats

[Backtracking](../README.md) | [Repository root](../../README.md)

## How these were chosen

Each problem below is free on LeetCode and was not used anywhere else in either repository. The first asks for the total distance between two arrangements of the same letters, the second asks for the best single swap of two digits, and the third asks for the fewest swaps that turn one arrangement into another. The first two read the row's idea as a comparison of positions and the third as a search over swaps, and the third is the one that needs the fixing rule that keeps the search small.

![Diagram: From positions to swaps](../diagrams/unique-permutations-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two arrangements"] --> B["Compare positions"]
 B --> C["3146 total distance"]
 C --> D["Best single swap"]
 D --> E["670 rightmost copy"]
 E --> F["Fewest swaps"]
 F --> G["854 fix the first wrong slot"]
```

</details>

## Easy: Permutation Difference between Two Strings, 3146

The input is two strings of at most twenty six lower case letters, each letter once, and the second is an arrangement of the first. The answer is the sum over the letters of the distance between a letter's position in one string and its position in the other.

One pass over the second string records where each letter sits, and one pass over the first adds the distances. The work is linear in the length and the memory is an array of twenty six positions. The [solution](../solutions/permutation-difference-between-two-strings-3146.md) page has the code.

## Medium: Maximum Swap, 670

The input is a number up to one hundred million. The answer is the largest number that swapping two digits, at most once, can make.

The row's idea appears as the choice of which copy to take. A swap only helps when a larger digit waits further right, and when several copies of that digit wait there the rightmost copy is the one to take, because it leaves the earlier copies in place. Recording the last position of each digit turns the choice into one pass. The [solution](../solutions/maximum-swap-670.md) page shows the code and the pair-by-pair check.

## Hard: K-Similar Strings, 854

The input is two words of at most twenty letters that are arrangements of each other. The answer is the fewest swaps of two letters that turn the first into the second.

A plain search over every swap explodes, so the search fixes the leftmost position that still differs and only swaps in a letter that belongs there and is itself in the wrong place. That fixing is the same rule the row uses: it removes the branches that would repeat work already done. The [solution](../solutions/k-similar-strings-854.md) page states the rule and compares the result with a slow walk over every swap on short words.

## What to notice

The first problem reads the row as a sum over positions, the second as a choice between equal copies, and the third as a search whose size depends on refusing swaps that cannot help. The lesson's skip rule and the third problem's fixing rule are the same idea in two settings: drop the branch that would only repeat a branch already taken.
