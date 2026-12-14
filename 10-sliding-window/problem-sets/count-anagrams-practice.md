# Count anagram windows, progressive practice

[Chapter](../README.md) | [Repository](../../README.md)

## Work from the exact output contract

All four problems have verified full current statements, examples, constraints and Java starters. GFG is Medium count, 438 is Medium all starts, 567 is Medium existence, and 30 is Hard whole-token concatenation. No unrelated Easy problem is added to fill a difficulty label. These are original local solutions, not claims of online acceptance or personal solve history. Practicing 567 here does not complete later Atlas 10.06.

Try the count problem first. Explain the duplicate-sensitive predicate, derive fixed width, and write a sorting or removal oracle before optimizing. Then return original starts without skipping overlaps. Only after that change the requested output to existence or the counted object to a whole token.

## Increasing hints

<details>
<summary>Why not generate permutations?</summary>

Every answer uses exactly the pattern length. Enumerate text starts instead of factorial pattern orders.

</details>

<details>
<summary>What makes aab different from abb?</summary>

Both have letters a and b. Their multiplicities differ, so a set is insufficient.

</details>

<details>
<summary>What changes after moving one start?</summary>

Only the outgoing text character and the incoming character. Preserve all other counts.

</details>

<details>
<summary>How can a scalar prove equality?</summary>

Count nonzero signed frequency differences. Remove the old contribution before each bin change and add the new contribution.

</details>

<details>
<summary>Can I query before removing the old letter?</summary>

Not as the next complete candidate. The temporary width can be m+1. Finish both updates first.

</details>

<details>
<summary>What if outgoing and incoming are equal?</summary>

Apply both general updates. The final histogram is unchanged; the intermediate mismatch count need not be.

</details>

<details>
<summary>Does an extra copy satisfy another missing letter?</summary>

No. A negative a difference cannot cancel a positive b difference for equality, even when their numeric sum is zero.

</details>

<details>
<summary>Why can a missing-only boolean test work?</summary>

At exact width m, satisfying all m required occurrences leaves no room for surplus or unknown letters. State that mass argument explicitly.

</details>

<details>
<summary>Why is the hard problem not just the same 26 bins?</summary>

Whole words are atomic. Intern required words into IDs, track unknown tokens, and process every residue modulo word width.

</details>

## Direct and contrast practice

[Count Occurences of Anagrams, GFG](../solutions/count-anagrams-gfg.md) requires instance `int search(String pat, String txt)`. Pattern comes first in the method even though the shown input lists text first. Both are nonempty lowercase, pattern fits text, maximum text length 100,000. The full examples give 3 and 4. Count starts, not distinct substring values.

[438, Find All Anagrams in a String](../solutions/find-anagrams-438.md) returns `List<Integer>` from `findAnagrams(String s, String p)`. Both lengths are 1..30,000 and lowercase. Either length can be larger. Full examples return [0, 6] and[0, 1, 2]. Any answer order is allowed, though the original scan emits ascending starts.

[567, Permutation in String](../solutions/permutation-567.md) returns boolean from `checkInclusion(String s1, String s2)`, with pattern first. Both lengths 1..10,000, lowercase. The two official examples are true for ab/eidbaooo and false for ab/eidboaoo. Use a missing-occurrence invariant, not an exact-bin-equality explanation for a different counter.

[30, Substring with Concatenation of All Words](../solutions/word-concatenation-30.md) returns starts from `findSubstring(String s, String[] words)`. Equal-length words are indivisible tokens. The current official examples return [0, 9], [], [6, 9, 12]. Required words can repeat. Letter counts cannot detect invalid word boundaries. Process all residue classes and include token materialization/hashing cost.

## Before considering a solution finished

Test all matching, no matches, pattern longer than text where allowed, duplicate shortages, overlapping identical windows, a final-only match and equal incoming/outgoing characters. The strict core additionally rejects null, empty pattern and every non-lowercase symbol before early no-fit return. Test a 65,536-character repeated pattern to catch char-counter wraparound. Check immutable output and input preservation separately from answer values.

For tokens test duplicate words, nonzero starting offsets, unknown words, a partial final token and a letter-anagram that is not a word concatenation. Compare against independent per-start removal from a fresh word multiset. Do not test a token solver only against another residue-window implementation. Later source rows remain unfinished until their own full treatment.

## Visual explanation

![Diagram: Count anagram windows, progressive practice](../diagrams/count-anagrams-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count matching starts, not distinct strings"] --> B["Derive one fixed width"]
 B --> C["Compare exact multiplicities"]
 C --> D["Collect starts or answer existence"]
 D --> E["Hard contrast: words are atomic tokens"]
 E --> F["Independent oracles before reuse"]
```

</details>

[Editable source](../diagrams/count-anagrams-practice.mmd) | [SVG](../diagrams/count-anagrams-practice.svg)
