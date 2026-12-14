# Palindrome contracts before pointer movement

[Palindrome Checking](../05-strings/notes/03-palindrome-checking.md) | [Root](../README.md)

## What equality means

Take a supplementary smiling symbol encoded by D83D DE00. Exact UTF-16 equality sees two different units, so it returns false. Decoded equality sees one value 1F600 and returns true. The printable-ASCII method rejects it. Those results are consistent because the compared sequences differ.

For `Aa`, exact methods return false, while the filtered ASCII method returns true. For `a` followed by U+0301 COMBINING ACUTE ACCENT, decoded equality sees two unequal values and returns false. None of these methods groups the pair as one visible grapheme or normalizes text.

![Diagram: palindrome contracts](../05-strings/diagrams/palindrome-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the compared sequence first"] --> B["Raw UTF-16 units: a supplementary value is two units"]
 B --> C["Java decoded values: a surrogate pair is one value"]
 C --> D["Printable ASCII filter: retain letters and digits, fold A to Z"]
 D --> E["One deletion: raw units, remove zero or one position"]
 E --> F["These contracts can disagree; none means normalized graphemes"]
```

</details>

[Editable source](../05-strings/diagrams/palindrome-contracts.mmd).

## Ownership, output and alphabet

Every method reads a String and returns a boolean. No method changes the caller's sequence or returns the surviving edit. Empty input is true. Null rejects. The one-deletion method accepts arbitrary units, whereas the official 680 adapter validates lowercase English. The filtered 125 adapter validates printable ASCII, not Character.isLetterOrDigit over all Unicode.

A reverse copy makes sense when a reversed output is needed, but equality alone can be checked without storing it. Two endpoint positions consume constant workspace. A decoded array is a useful oracle, with linear additional storage, rather than the final implementation here.

## Choose the scope, then the algorithm

If the required output is the longest palindromic substring, every possible whole-input equality check is insufficient. If the requirement is an anagram of a palindrome, mirrored positions do not need to agree. If one edit is allowed, exact mismatch is no longer an immediate final false. First identify which of those questions was actually asked.

Read [matched frontiers](../patterns/palindrome-matched-frontiers.md), [trace branches](../worked-examples/palindrome-boundaries.md) and [practice contracts](../problem-sets/palindrome-checking.md). The next source row remains planned.
