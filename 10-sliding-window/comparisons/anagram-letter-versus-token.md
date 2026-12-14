# Same window shape, different counted objects

[Chapter](../README.md) | [Repository](../../README.md)

## Count, starts and existence are different outputs

GFG asks for the number of matching windows. LeetCode 438 asks for their start indices. LeetCode 567 asks whether any exists. The content predicate can be shared mathematically, but output behavior and storage differ. A count method need not construct a list. A boolean native method can stop at the first match within its verified domain. The strict core still validates all symbols before a size-based return.

Using 567 as practice here does not complete Atlas 10.06. That later row needs its own full source-ordered treatment. A familiar algorithm is not evidence that a later inventory requirement was authored and reviewed.

## Exact equality and sufficient containment

An all 26 exact-match counter counts every bin with have == need, including zero-equals-zero bins. A nonzero-difference counter counts every bin with have != need. They are complements when both cover all 26 bins. A missing-occurrence counter instead sums positive deficits. A satisfied-target-type counter tracks have >= need on required types. These are four different invariants.

At full width m, zero missing occurrences implies equality because required counts sum to m. There cannot be surplus or unknown symbols after all m required occurrences fit into m positions. Without the width constraint, text aabc contains the required pattern abc but is not an anagram of it. A source calling a containment counter an exact-equality counter is misdescribing its state even when its final answers remain correct.

## Whole words are atomic symbols in the hard contrast

LeetCode 30 asks for a concatenation of a multiset of equal-length words. Words ab and cd permit abcd and cdab, but not acdb. All three strings have equal letter frequencies. A character histogram has thrown away the word boundaries, so it cannot decide the token problem.

Let token width be w and number of required words q. For each offset 0 through w-1, look at w-character tokens beginning on that residue class. A candidate contains exactly q consecutive tokens. Intern distinct required words into IDs, keep their multiplicities in a frequency array, and retain a separate count of unknown tokens. Then use the same fixed-window difference logic on token IDs. Every possible character start belongs to exactly one offset, so all candidate alignments are covered.

Unknown tokens cannot be put into a required-word bin. Increase unknown when one enters and decrease it when one leaves. A complete q-token candidate qualifies only if unknown == 0 and every required token difference is zero. Duplicate words consume duplicate counts. Sorting all letters or checking only membership in a set of words loses that multiplicity.

## Cost includes token materialization

There are O(n) token positions across all offsets, not O(n times w) positions, because each character start belongs to one residue. Creating and hashing a Java substring of length w costs O(w), so scanning takes expected O(n times w), with expected hash-table behavior rather than an unconditional worst-case bound. Building the word-ID map costs expected O(q times w). Cloning a d-bin count array for each offset adds O(w times d). State includes stored distinct word strings and counts, plus result indices. Do not call all of this O(1) just because the letter alphabet was 26 in a different problem.

The original [Hard 30 native solution](../native/word-concatenation-30/Solution.java) follows this fixed-token-window model rather than a variable quota-shrinking template. It does not mutate the input word array. Its output order groups by offset, which the official contract permits; tests sort only for comparison. Core letter starts have the stronger ascending-order contract and must not borrow that looser promise.

## Visual explanation

![Diagram: Same window shape, different counted objects](../diagrams/anagram-letter-versus-token.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pattern letters: abcd"] --> B["acdb has identical letter counts"]
 B --> C["Required words: ab and cd"]
 C --> D["Tokens ac and db are both unknown"]
 D --> E["Letter match does not imply token match"]
 E --> F["Count whole word IDs at each offset"]
```

</details>

[Editable source](../diagrams/anagram-letter-versus-token.mmd) | [SVG](../diagrams/anagram-letter-versus-token.svg)
