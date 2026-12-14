[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice set for Palindrome Partitioning

## The three problems

- LeetCode 409, Longest Palindrome, easy. The length of the longest palindrome that can be built from the letters of a text, in any order. The answer is the sum of the even part of every letter count, plus one if any count is odd.
- LeetCode 2002, Maximum Product of the Length of Two Palindromic Subsequences, medium. Two disjoint subsequences of one text, both palindromes, with the largest product of their lengths. Every letter is given to the first, the second or neither, so the walk branches three ways per letter.
- LeetCode 1278, Palindrome Partitioning III, hard. The fewest characters to change so that the text splits into k palindromes. One table holds the changes each piece needs and a second holds the fewest changes for a prefix cut into a given number of pieces.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is a cut into palindromes. The first problem uses only the palindrome test and no cut, because the letters may be rearranged and the question is how many of them fit. The second uses the branching shape of the row without a cut, because the choices are over letters and the answers are subsequences. The third uses the cut positions and adds a price to each piece, which is the row's question asked for a number instead of a list.

![Diagram: Practice route](../diagrams/palindrome-partition-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["409 count the letters"] --> B["2002 branch on each letter"]
 B --> C["1278 price each piece"]
 C --> D["Each one changes what is kept"]
```

</details>

## What each solution keeps

The longest palindrome class counts the letters and adds the even part of each count. The product class walks the letters in order and tries three choices at each one, then keeps the product when both built texts read the same both ways. The change class fills the piece table from short pieces to long ones, then fills the split table from one piece to k pieces, and answers the entry for the whole text.

## Honest limits

None of the three lists the cuts. The first keeps no walk at all, the second keeps two strings instead of a list of pieces, and the third keeps two tables and never builds a cut. A reader who wants the listing walk has to read the lesson page and the ledger, where the pieces are shown in the order the walk takes them.

The published problems of this row are 131, which lists the cuts, and 132, which asks for the fewest cuts. Neither is one of the three picks. The lesson's own fewest cuts counter answers 132's question on a text, and the repository's dynamic programming chapter covers that form later.
