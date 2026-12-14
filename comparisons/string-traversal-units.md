# String traversal contracts

[Source 05.01](../05-strings/notes/01-string-traversal.md) | [Root](../README.md)

![Diagram: string-contract-selection](diagrams/string-contract-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need count of one UTF-16 unit?"] -->|Yes| B["countCodeUnit<br/>One index increment per visit"]
 A -->|No| C["Need a decoded numeric value?"]
 C -->|Yes| D["countCodePoint<br/>Width-aware offset advance"]
 C -->|No| E["Need ASCII letter conversion<br/>or English last-word length?"]
 E -->|Yes| F["Use the stated alphabet contract<br/>Do not widen it silently"]
 E -->|No| G["Choose a separate segmentation<br/>normalization or locale contract"]
```

</details>

[Editable source](diagrams/string-contract-selection.mmd).

## Counting a UTF-16 unit

countCodeUnit takes a char target and compares each charAt result. A supplementary value contributes two separate visits. This is right for a code-unit-level question, including counting an isolated surrogate unit. Empty input returns 0, null throws. Time is O(n), auxiliary space O(1), input unchanged.

## Counting a decoded value

countCodePoint takes an int target in Java's numeric range 0..0x10FFFF. It combines a valid high/low pair into one value, while retaining an unpaired surrogate once. It advances by charCount of the decoded value. A surrogate target does not match half of a paired value. Time is O(n) in units, auxiliary space O(1), input unchanged. It does not validate well-formed Unicode or count graphemes.

## Changing ASCII case

lowerAscii maps A.. Z to a..z and preserves every other unit. The result has the same unit length. It uses O(n) time, an O(n) output array and O(n) returned String storage. It is not in-place, locale-sensitive or Unicode-wide. Judge 709's printable-ASCII statement is why this restricted transformation is enough there.

## Tracking an English word

lastWordLengthAscii accepts only English letters and literal spaces. It validates the full input while retaining current and last. Empty/all-space input returns 0 as a local extension; invalid alphabet throws. Time O(n), space O(1). The ordinary judge 58 assembly relies on the judge's alphabet guarantee rather than adding library validation. A reverse scan can use less work on some known-valid inputs but would not by itself validate an arbitrary prefix.

## Choosing among them

The same visible text can yield different lengths or counts under each unit. Do not present those answers as contradictory. They answer different questions. A task about visible characters, normalization, locale casing or natural-language words needs a separate rule and examples. The [processing guide](../patterns/string-character-processing.md) shows the counterexamples before they become hidden bugs.
