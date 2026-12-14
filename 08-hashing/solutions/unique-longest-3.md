# Longest duplicate-free length, 3

[Hashing](../README.md) | [Repository root](../../README.md)

## The longest candidate ending here

[Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) is Medium. The current statement permits empty input and up to 100000 English letters, digits, symbols and spaces. It asks only for the maximum length. It does not ask for a subsequence or all unique substrings.

![Diagram: Longest duplicate-free length, 3](../diagrams/unique-longest-3.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["p w w k e w"] --> B["Second w forces left to 2<br/>live w"]
 B --> C["Append k and e<br/>w k e reaches length 3"]
 C --> D["Final w forces left to 3<br/>k e w ties length 3"]
 D --> E["Return 3<br/>p w k e is not contiguous"]
```

</details>

[Editable source](../diagrams/unique-longest-3.mmd).

The [earlier native Solution](../../05-strings/judge/longest-substring-without-repeating-characters/Solution.java) and [compiled adapter](../../05-strings/src/main/java/atlas/strings/UniqueWindowJudge.java) remain unchanged. They implement the current ` lengthOfLongestSubstring(String s)`signature. The earlier [Strings note](../../05-strings/notes/10-longest-substring-without-repeating-characters.md) contains its original full teaching. This separate explanation ties the same contract to source row 08.13 rather than pretending that preserving an old file completes a new row.

For pwwkew, the second w forces left past the earlier w. The range then grows to wke, length 3. The final w forces left to k, but kew only ties 3. The tempting pwke is not contiguous. For abba, the final a is a stale historical repeat and must not move left backwards.

A fresh-set-per-start baseline costs expected O(n²) in the all-distinct case. Latest-position repair takes expected O(n) time and O(min(n, U)) keys: each processed character updates one latest position, and the start never decreases. Here the original native source uses UTF-16 char tokens, which fits the specified English-character domain. Do not advertise it as a decoded-code-point or grapheme implementation for arbitrary text. The new [decoded-range core](../src/main/java/atlas/hashing/UniqueRanges.java) has a separate explicit contract.

Correctness depends on earliest valid starts. Every start through an in-window previous occurrence includes both copies and is invalid. Starting immediately after that occurrence removes the only new duplicate. If the occurrence was already before left, no new restriction is needed. Previous discarded starts remain invalid. Thus comparing the maximal valid suffix at every endpoint finds the global maximum.

Empty input gives 0, single repeated character gives 1, and spaces/symbols are ordinary keys. Regression strings abba, dvdf, tmmzuxt and pwwkew exercise stale repeats and nonadjacent repairs. A global seen set without expiry, a single-removal if, and unconditional previous+1 all fail different cases. See [latest-occurrence proof](../patterns/latest-occurrence-boundary.md),[live repair](../patterns/live-frequency-repair.md) and [practice hints](../problem-sets/unique-range-practice.md). Native checks remain local, not an online acceptance claim.
