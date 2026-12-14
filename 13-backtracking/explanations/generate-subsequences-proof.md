# Why the tree makes every subsequence once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The recursion of `Subsequences.all` returns one string per set of positions of the text, so it returns 2 to the n strings for a text of n characters, it makes 2 to the power n plus 1 minus 1 calls, and its depth is n. The strings are exactly the subsequences of the text, with repeats when the same text can be built from different positions.

![Diagram: the invariant of the decision tree](../diagrams/generate-subsequences-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Positions from 0 to n"] --> B
 B["One decision per position"] --> C
 C["Each leaf is one set of positions"] --> D
 D["Order of characters kept"] --> E
 E["Two to the n leaves"] --> F
 F["Depth is n"]
```

</details>

## The invariant

At a call with position i and a current string, the current string is built from positions smaller than i, in increasing order. So the current string is always a subsequence of the prefix before i.

The call either moves to i plus 1 with the same string, or appends the character at i and moves to i plus 1. Neither branch changes the order of what is already there, and both move forward, so the invariant holds at every call.

## Every set of positions appears once

Take a set of positions. Follow the branch that leaves out every position not in the set and takes every position in the set. The recursion reaches the leaf for that set, and the string it keeps is the characters at those positions in order. Different sets give different paths, because the two paths differ at the first position where one takes and the other leaves out. So the leaves are one per set of positions.

## The counts

The tree has one call at the root, and every call before the last position makes two calls. A tree where every internal call makes two calls and every leaf is at depth n has 2 to the n leaves and 2 to the power n plus 1 minus 1 calls in total. The depth is n because the recursion moves one position forward at each call.

## Repeats

Two different sets of positions can hold the same characters, as the two a characters of aba do. The tree keeps both, so the number of strings is 2 to the n while the number of different strings can be smaller. The distinct count is a separate computation, and it is the subject of problem 940.

## What the proof does not say

It does not say the strings are different from each other, and it does not say the order of the answers is sorted. The order is the one the decision tree gives: the branch that leaves the character out comes first, so the empty string is the first answer and the whole text is the last.
