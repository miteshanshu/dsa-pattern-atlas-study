# Three different unique-window questions

[Hashing](../README.md) | [Repository root](../../README.md)

## Read the objective before choosing the repair rule

These problems share contiguous text and equality state, but they ask for different outputs. The current official titles, difficulties, free status, constraints and Java signatures were checked on November 26, 2026. The explanations here are original. Local compilation/oracle checks do not claim online acceptance.

![Diagram: Three different unique-window questions](../diagrams/unique-range-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph E["Easy 1876"]
 a["Exactly 3 positions<br/>count every distinct triple"]
 end
 subgraph M["Medium 3"]
 b["Longest duplicate-free range<br/>repair only when invalid"]
 end
 subgraph H["Hard 76"]
 c["Shortest covering range<br/>shrink while valid"]
 end
 E ~~~ M
 M ~~~ H
```

</details>

[Editable source](../diagrams/unique-range-practice.mmd).

### Easy 1876, Substrings of Size Three with Distinct Characters

[Official problem](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/) asks for the number of length 3 occurrences whose characters are all different. Input is 1 to 100 lowercase English letters. Identical accepted substring text at different positions counts more than once. [Separate solution](../solutions/unique-triples-1876.md).

<details><summary>Hint 1</summary>

The width is fixed at 3. There is no need to find an optimal left boundary.

</details>
<details><summary>Hint 2</summary>

Three values are all different exactly when all three pair comparisons differ.

</details>
<details><summary>Hint 3</summary>

Scan every ending index from 2 onward. Add 1 for each valid triple, not for each distinct output string.

</details>

### Medium 3, Longest Substring Without Repeating Characters

[Official problem](https://leetcode.com/problems/longest-substring-without-repeating-characters/) asks for a length over 0 to 100000 English letters, digits, symbols and spaces. It requires contiguity. Latest positions give a direct jump past a duplicate, with max protecting earlier repairs. [Separate mapping explanation](../solutions/unique-longest-3.md) and the earlier native source remain linked rather than duplicated.

<details><summary>Hint 1</summary>

For a fixed right endpoint, the earliest valid start gives the longest candidate.

</details>
<details><summary>Hint 2</summary>

A previous occurrence constrains the start only while it is inside the live range.

</details>
<details><summary>Hint 3</summary>

Use max(left, previous+1), record the new position, then compare the candidate length.

</details>

### Hard 76, Minimum Window Substring

[Official problem](https://leetcode.com/problems/minimum-window-substring/) requires the shortest source substring covering every target character including duplicates. Both strings have 1 to 100000 uppercase/lowercase English letters. The statement guarantees a unique answer and returns empty text if none exists. A deficit map or bounded alphabet array tracks missing copies. [Separate contrast solution](../solutions/unique-cover-76.md) reuses the unchanged existing native implementation.

<details><summary>Hint 1</summary>

The target is a multiset. A set cannot tell whether two copies of A are needed.

</details>
<details><summary>Hint 2</summary>

Once the range covers the target, try removing its leftmost character to shorten it.

</details>
<details><summary>Hint 3</summary>

Record a valid candidate before removal. Grow again when the removal makes one required copy missing.

</details>

## Revision route

Solve 1876 with pair comparisons first. Explain why a HashMap is unnecessary for only three characters, though fresh frequencies make a useful independent oracle. Then derive 3 without memorizing a code template. Finish by reversing the validity direction for 76. An at-most-distinct count, an exact-width distinct count and a longest-unique range are separate questions. The [main note](../notes/13-longest-unique-substring.md) and [state comparison](../comparisons/historical-vs-live-window-state.md) help choose which facts belong in the map. None of these practice links completes a later source row by itself.
