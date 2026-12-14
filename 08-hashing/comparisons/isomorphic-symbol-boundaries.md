# Choose symbols before mapping

[Hashing](../README.md) | [Repository root](../../README.md)

## Different symbol choices can give different answers

A Java String is a sequence of UTF-16 code units. A supplementary code point uses a surrogate pair. A visible symbol may contain several code points. Isomorphism is defined over the chosen sequence of symbols, so a method must say what it treats as one symbol.

![Diagram: Choose symbols before mapping](../diagrams/isomorphic-symbol-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["UTF-16 interpretation"]
 a["Two emoji<br/>four char units"] --> b["Against ASCII ab<br/>different unit counts, false"]
 end
 subgraph B["Decoded interpretation"]
 c["Same two emoji<br/>two decoded code points"] --> d["Against ASCII ab<br/>two distinct symbols, true"]
 end
 A ~~~ B
```

</details>

[Editable source](../diagrams/isomorphic-symbol-boundaries.mmd).

## UTF-16 units

byUtf16Units materializes source.chars() and target.chars(). Each char value becomes one integer, including a high or low surrogate on its own. The mapping is about those units. This is suitable when that is the desired API contract. It is not a claim that each Java char is a full Unicode character.

Two distinct emoji can share a high surrogate and have different low surrogates. Their four-unit equality pattern contains a repeated position even though the decoded symbols are distinct. A code-unit result can therefore differ from a decoded result even when both strings happen to have equal code-unit lengths.

## Decoded code points

byDecodedCodePoints uses String.codePoints(). Valid pairs combine into one integer. Unpaired surrogates pass through as their integer values, following Java's contract. The method does not reject malformed UTF-16 and does not claim every emitted integer is a Unicode scalar value. Its name says decoded code points, not validated text.

The demo pairs two distinct emoji with ASCII ab. Their UTF-16 lengths differ, so the code-unit comparison is false. Their decoded sequences each contain two distinct symbols, so the decoded comparison is true. Do not add an early source.length()==target.length() requirement to this wrapper; that would silently impose the wrong unit.

## Not grapheme segmentation or normalization

A base letter plus a combining mark is more than one code point. A joined emoji sequence may also contain several. These methods do not segment grapheme clusters, normalize composed and decomposed forms, fold case or ignore punctuation. Those are separate user-facing text policies, not harmless preprocessing details. If a caller needs them, define that contract first.

For example, e followed by a combining acute accent has two decoded symbols, while a precomposed accented e has one. The current decoded API compares those sequences as given. It makes no visual-equivalence promise. Arbitrary int token arrays let a caller supply its own already-defined symbol sequence without pretending the library performed that segmentation.

## Costs and tests

Materializing two symbol arrays takes time and temporary storage proportional to their lengths. Map state additionally depends on distinct symbols. Thus a decoded wrapper does not use only O(d) memory even if the token-level checker does. Inputs remain immutable because Strings are immutable and arrays are newly materialized.

Tests include NUL, ASCII boundary symbols, supplementary pairs and an unpaired high surrogate. The general API accepts empty sequences and rejects null. Official [205](../solutions/isomorphic-205.md) has a narrower nonempty ASCII contract, so its native method need not claim to implement every text policy here. Read the [main note](../notes/14-check-isomorphic-strings.md) before changing symbol units.
