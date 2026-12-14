# Longest palindrome practice

[Lesson](../05-strings/notes/04-longest-palindromic-substring.md) | [Root](../README.md)

Current official statement, difficulty and Java signature were checked on 24 November 2026. The solution is original. The ordinary assembly compiles independently and passes both official examples locally. This is not an online acceptance claim.

![Diagram: longest-palindrome-practice](../05-strings/diagrams/longest-palindrome-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official 5 asks for one longest substring"] --> B["English letters and digits; length1 through 1000"]
 B --> C["Odd example babad permits bab or aba"]
 C --> D["Even example cbbd requires bb"]
 D --> E["Library chooses the earliest tied start"]
 E --> F["Ordinary Solution compiles independently"]
 F --> G["Two official examples pass locally"]
```

</details>

[Editable source](../05-strings/diagrams/longest-palindrome-practice.mmd).

## Medium 5, Longest Palindromic Substring

[Official statement](https://leetcode.com/problems/longest-palindromic-substring/). Return one longest palindromic substring. Length is 1 through 1000, with English letters and digits only. Metadata says Medium and not paid-only. Official Java entry is `public String longestPalindrome(String s)`.

### Why the pattern fits

Every allowed answer has a centre. Odd and even expansion are enough for quadratic worst-case work. Mirrored radii reuse comparisons to obtain a linear worst-case bound. The input alphabet also makes unit and decoded-point equality coincide. No normalization step belongs in this solution.

### Increasing hints

1. Try every start and end, checking symmetry directly.
2. Which middle position or gap belongs to each palindrome?
3. Why must both odd and even centres be tested?
4. What part of a mirrored palindrome is guaranteed to stay inside the known right boundary?
5. How often can that boundary advance across the input?

### Original solution and local checks

[Ordinary Solution](../05-strings/judge/longest-palindromic-substring/Solution.java) contains the same range and radius logic as the compiled library. It returns `manacherUnits(s).slice(s)`. For `babad`, it returns `bab`; the statement also permits `aba`. For `cbbd`, it returns `bb`. Earliest start is the library's deterministic tie rule, not an added requirement imposed by the judge.

[Adapter](../05-strings/src/main/java/atlas/strings/LongestPalindromeJudge.java) checks the official alphabet and length promise before calling the library. [Tests](../05-strings/src/test/java/atlas/strings/LongestPalindromesTest.java) also cover invalid inputs, exhaustive short strings, exact radius arrays, malformed surrogates and 100000-unit worst-case shapes.

No Easy or Hard filler is added. A problem about deleting characters to create a subsequence would practise a different contract and is not interchangeable with this task.
