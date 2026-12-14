# Reversal practice, keep the item and owner contracts separate

## Easy 344, existing whole-array contract

[Reverse String](https://leetcode.com/problems/reverse-string/) is Easy 344. Current statement: printable ASCII char[] of length 1..100000, modify that same object with O(1) extra memory. [The existing complete native solution](../solutions/reverse-344.md) stays unchanged. This new source row links it as a prerequisite, not a new implementation or online solved-history claim.

<details><summary>Hint 1, choose the destination</summary>

Original item i belongs at n-1-i. Sortedness is irrelevant.

</details>
<details><summary>Hint 2, keep ownership</summary>

A fresh reversed copy gives right values but does not satisfy same-array mutation and constant auxiliary storage.

</details>
<details><summary>Hint 3, settle one pair</summary>

Save left, write right into left, restore saved into right, then move both inward until left>=right.

</details>

## Easy 541, select blocks before swapping

[Reverse String II](https://leetcode.com/problems/reverse-string-ii/) is Easy 541. Current statement uses lowercase English String, length/k 1..10000. Reverse the first k of each 2k block; clamp a short selected tail. [Original explanation and complete native Java](../solutions/block-reversal-541.md) compare direct output construction with selected working-buffer swaps. Java String allocation is counted honestly.

<details><summary>Hint 1, find the untouched region too</summary>

After a selected block, up to k original units must remain in their original order. Whole reversal is a different result.

</details>
<details><summary>Hint 2, short tails still count</summary>

Use the smaller of k and remaining length. cd,k 4 must become dc, not stay cd.

</details>
<details><summary>Hint 3, avoid an unchecked stride</summary>

Advance by the clamped selected count, then by the clamped skipped count. This supports every positive int k without computing `2*k`.

</details>

## Medium 151, preserve each word's interior

[Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) is Medium 151. Input length 1..10000, English letters/digits/literal spaces, at least one word. Output has reversed word order and exactly one separator, no outer spaces. [The full solution](../solutions/word-order-151.md) compares backward output scanning with whole-buffer plus per-word reversal and compaction.

<details><summary>Hint 1, separate the two orders</summary>

Whole reversal puts words in the desired order but also reverses each word's units. That second change must be undone.

</details>
<details><summary>Hint 2, normalize only what the contract says</summary>

Skip literal spaces and append one output separator before each word after the first. A tab is not a separator under this library policy.

</details>
<details><summary>Hint 3, protect source before compacting</summary>

Restore the word in its untouched source interval first. Then copy it to an earlier or equal output frontier and return only the meaningful prefix.

</details>

![Diagram: Reversal practice, keep the item and owner contracts separate](../diagrams/reversal-selection-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the required reversal"]
 B["344 whole char array<br/>Same owner<br/>Constant workspace"]
 C["541 selected blocks<br/>Returned String<br/>Handle short tail"]
 D["151 word order<br/>Keep word interiors<br/>Normalize literal spaces"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

[Editable source](../diagrams/reversal-selection-practice.mmd).

## Verification, boundaries and harder work

Official statements, IDs, difficulties, Java starters and all examples were read for 344/541/151. New native 541/151 are independently compiled and checked against original-index and token oracles. Exact packaged adapters run under JUnit. These are local checks, not online acceptance or personal solved-history claims. Existing 344 is not edited or counted as newly implemented.

There is no arbitrary Hard filler. Later palindrome and other two-pointer source rows remain separate work. Before choosing a harder text problem, name whether its units are raw UTF-16, code points or grapheme clusters, whether words may have arbitrary separators, whether the original object must change, and whether output length is fixed. [The comparison](../comparisons/reversal-placement-versus-elimination.md) and [source note](../notes/08-reverse-array-string.md) show why those decisions can change the algorithm.

[Chapter](../README.md) | [Root](../../README.md)
