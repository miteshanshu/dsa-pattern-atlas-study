# Why two cells count a range, and why odd letters decide the palindrome

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The subtraction counts exactly the range

Claim: for a category, `prefix[i]` equals the number of characters in `s[0..i-1]` that belong to it, so the count in the inclusive range `[l, r]` is `prefix[r + 1] - prefix[l]`. Proof by induction on `i`. `prefix[0] = 0` counts the empty prefix. If `prefix[i]` is right, then `prefix[i + 1]` adds `1` exactly when `s[i]` belongs to the category, which is the count of `s[0..i]`. The characters of `s[l..r]` are those of `s[0..r]` that are not in `s[0..l-1]`, and counting is additive over the two disjoint parts, so the range count is the difference of the two prefixes. The table for an alphabet is the same claim once per letter, and each row is built from the row's own previous cell.

## Plates between candles

For a query `[l, r]`, a plate counts when a candle lies at its left and another at its right inside the query. Let `from` be the first candle at or after `l`, and `to` the last candle at or before `r`. If `from < to`, every plate between them has a candle at each side inside the query, so it counts. Any plate left of `from` has no candle at its left inside the query, because `from` is the first one, and any plate right of `to` has none at its right. So the answer is the number of plates strictly inside `[from, to]`, which the plate prefix gives as `plates[to + 1] - plates[from]`. If there is no candle in range, or only one, then `from >= to` and the answer is zero. The two helper arrays, the nearest candle at or after each position and at or before each position, come from one scan in each direction.

## The odd rule of problem 1177

Rearranging the substring is free, so only the multiset of letters matters. A multiset can be laid out as a palindrome exactly when at most one letter has an odd count, because every other letter is used in matched pairs and the one odd letter sits in the middle. Suppose `o` letters have an odd count. One replacement changes one letter into another, which changes the parity of exactly two letters: the one that lost a character and the one that gained it. So one replacement lowers the number of odd letters by at most `2`. To reach at most one odd letter from `o`, at least `floor(o / 2)` replacements are needed. That many also suffice: pair the odd letters up two at a time, and change one letter of each pair into the other. When `o` is even this leaves none odd, and when `o` is odd it leaves one, which becomes the middle. So the substring can be made a palindrome exactly when `floor(o / 2) <= k`, and `o` comes from the table as the number of letters whose range count is odd.

## Counting by frequency category in problem 1170

For each word `W`, `f(W)` is a number from `1` to `10`, because a word has at most ten characters. Put the words into the buckets `count[1..10]`. A query with value `v` asks for the number of words whose `f` is larger than `v`, which is the sum of `count[v + 1..10]`. A running sum from the top, `greater[v] = greater[v + 1] + count[v + 1]`, holds that number for every `v`, by the same induction as above run over the frequency axis instead of the string.

![Diagram: the invariant](../diagrams/prefix-count-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prefix[i] counts s[0..i-1]"] --> B
 B["Range count is prefix[r+1]-prefix[l]"] --> C
 C["Candles shrink the range inward"] --> D
 D["Odd letters / 2 is the repair cost"] --> E
 E["The answer is exact"]
```

</details>

