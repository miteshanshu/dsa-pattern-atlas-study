# Longest palindrome contracts

[Lesson](../05-strings/notes/04-longest-palindromic-substring.md) | [Root](../README.md)

## One range, several possible meanings

Substring means contiguous. In `abcda`, `aca` can be selected as a subsequence, but it is not a substring. Returning it would silently change the problem. A whole-string palindrome check only asks whether the entire range works, not which smaller range is longest.

![Diagram: longest-palindrome-contracts](../05-strings/diagrams/longest-palindrome-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Substring means one uninterrupted range"] --> B["Subsequence may skip positions; different problem"]
 B --> C["UTF16 units may split a surrogate pair"]
 C --> D["Decoded points combine valid surrogate pairs"]
 D --> E["Return UTF16 offsets in both APIs"]
 E --> F["Point mode maximizes point count"]
 F --> G["Neither mode groups graphemes or normalizes"]
```

</details>

[Editable source](../05-strings/diagrams/longest-palindrome-contracts.mmd).

## Units, points and user-perceived characters

Java `charAt` reads UTF-16 units. A supplementary face followed by `a` followed by the same face has five units but three decoded points. The point API returns the whole five-unit range because its three points are symmetric. Unit symmetry is a different question and can choose a lone surrogate unit. Neither interpretation is automatically a grapheme-cluster interpretation.

A combining accent remains a separate decoded value. Case is exact. Punctuation is data. There is no normalization or ASCII filtering. Unpaired surrogates are retained as individual decoded values under Java's `codePoints` contract. This is why the tests include malformed sequences instead of assuming every String is well-formed Unicode.

## Range ownership and ties

Both APIs return offsets into the original immutable String. `Range.length()` counts UTF-16 units even when point mode selected the winner by point count. Point mode finds the earliest tied point start, which is also the earliest UTF-16 start because the offset mapping is increasing.

`Range` cannot validate its relationship to a String it has not received. Negative or reversed boundaries are rejected at construction. A range beyond a particular text's end is rejected by slicing. A valid range can still refer to the wrong text if a caller mixes results from different inputs. Keep the result with its source.

Radius getters return clones. Editing one returned array does not change the stored result or another getter result. The algorithm uses linear extra storage rather than claiming in-place processing.
