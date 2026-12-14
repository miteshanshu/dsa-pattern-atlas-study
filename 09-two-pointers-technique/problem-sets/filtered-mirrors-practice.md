# Practice: decide what a boundary may ignore

[Lesson](../notes/09-valid-palindrome.md) | [Root](../../README.md)

## Read the required equality first

Existing [Easy 125 Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) directly practises the mapped character-skipping technique. Printable ASCII letters/digits survive, A..Z fold and punctuation is excluded. Its [earlier original solution](../../problem-sets/palindrome-checking.md#easy-125-valid-palindrome) remains unchanged. Existing [Easy 680 Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/) grants at most one deletion on lowercase input; its [original solution](../../problem-sets/palindrome-checking.md#easy-680-valid-palindrome-ii) stays unchanged too. Those are reference checks, not new implementations or recounted source coverage.

New [Easy 2108 Find First Palindromic String in the Array](https://leetcode.com/problems/find-first-palindromic-string-in-the-array/) returns the first exact matching word in array order. New [Medium 1616 Split Two Strings to Make Palindrome](https://leetcode.com/problems/split-two-strings-to-make-palindrome/) chooses one same-index boundary and either source orientation. Existing [Hard 214 Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) constructs the shortest prefix addition, not just a boolean. Its [earlier solution](../../problem-sets/substring-search-practice.md#hard-214-shortest-palindrome) stays unchanged as a different-output contrast.

All five fresh official statements, constraints, difficulties, IDs and Java starters were read. No paid problem or invented Hard filler is needed. The new native sources are original, with exact package adapters and separate explanation pages. Local tests do not claim an online verdict or personal solved history.

![Diagram: Practice: decide what a boundary may ignore](../diagrams/filtered-mirrors-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["125: excluded punctuation is free"] --> B["Filtered endpoint comparison"]
 B ~~~ C["2108: exact words in array order"]
 C --> D["Return first passing original word"]
 D ~~~ E["1616: one source boundary"]
 E --> F["Cross shell and whole-source middle"]
 F ~~~ G["214: shortest prefix construction"]
 G --> H["Existing different-output contrast"]
```

</details>

[Editable source](../diagrams/filtered-mirrors-practice.mmd).

## Direct 125: three hints

<details><summary>Hint 1: identify the logical sequence</summary>

Write down which physical positions survive. Digits count. The empty filtered result is valid. A retained mismatch is not free to delete.

</details>

<details><summary>Hint 2: state the shell invariant</summary>

All retired retained pairs already match after folding. An excluded left endpoint moves only left; an excluded right endpoint moves only right. Compare only when both current endpoints survive.

</details>

<details><summary>Hint 3: make every move safe</summary>

Bound every access by the unresolved interval. The template returns true once fewer than two positions remain. The checked library first validates the whole alphabet, then reports original mismatch coordinates without allocating a filtered copy.

</details>

## New 2108: three hints

<details><summary>Hint 1: order is part of the result</summary>

Do not sort by length or keep the longest palindrome. Candidates must be tried in array encounter order.

</details>

<details><summary>Hint 2: one failed word is not final failure</summary>

Use an exact endpoint check for each word. A mismatch rejects that candidate, then the outer array loop continues.

</details>

<details><summary>Hint 3: return the existing word</summary>

When its endpoints meet or cross, return that original String immediately. If no word succeeds, return the empty string. No reversal, filtering or copying is required. [Separate solution](../solutions/first-palindrome-2108.md).

</details>

## New 1616: three hints

<details><summary>Hint 1: a cut chooses whole regions</summary>

One prefix comes from one source and the suffix from the other at the same index. There are n+1 possible boundaries, including empty sides.

</details>

<details><summary>Hint 2: match a cross-source shell</summary>

Compare the prefix source's left value with the suffix source's right value. At the first mismatch, a cut between them would preserve that unequal pair, so it cannot work.

</details>

<details><summary>Hint 3: certify one whole middle</summary>

The remaining interval must be a palindrome wholly in one source. Test both exact middles, then repeat with source roles exchanged. The library returns a witness cut and tests reconstruct its actual joined result. [Separate solution](../solutions/split-palindrome-1616.md).

</details>

## Contrast and self-check

For 680, the edit budget is spent at the first retained mismatch and both remaining ranges must be considered. For 214, the output is a constructed shortest string, so the existence of some palindrome is insufficient. For the new splice library, any valid witness is allowed, so compare existence and reconstructed validity rather than equality with the brute method's first cut. Explain each distinction without reusing one diagram as if all four tasks were one pipeline.

[Core tests](../src/test/java/atlas/twopointers/FilteredMirrorsTest.java) and [adapter tests](../src/test/java/atlas/twopointers/FilteredMirrorAdaptersTest.java) cover independent filtered/original-position and exact-concatenation oracles, official examples, null/alphabet/length boundaries and long fixtures. Later container, partition and linked-list source rows remain separate unfinished work.
