# Choose symbol units before returning text boundaries

[Chapter](../README.md) | [Repository](../../README.md)

## Token equality and immutable answers

The core accepts an int array and compares exact values, including negative values and int extremes. It neither sorts nor mutates caller input. Null is rejected. Empty input returns the immutable half-open Range(0, 0). A Range constructor validates nonnegative ordered geometry, not provenance or uniqueness. Callers must not modify the input concurrently during a scan.

The earliest maximum wins because right is scanned in order and best changes only on a strict length improvement. Equal-length original ranges have their end order agree with start order. Returning boundaries avoids copying every candidate. Copy the selected answer once if actual text is needed.

## Java chars, scalar values and visible text differ

Java String indices count UTF-16 code units. A supplementary symbol occupies two units. A char-based HashSet can therefore split one displayed symbol or see a shared surrogate half in different supplementary symbols. Choosing HashMap instead of HashSet does not change that token contract.

The codePoints method validates every unit first. It rejects unpaired high or low surrogates instead of silently inheriting Java codePointAt's permissive isolated-surrogate behavior. This is an explicit library contract, not a claim that Java itself rejects such strings. After validation, it projects Unicode scalar values and records their original UTF-16 starting offsets. The returned TextRange has token positions and corresponding original-unit positions.

For a + smiling face + b + smiling face + c, the first maximum is three scalar values at token [0, 3), while UTF-16 [0, 4) selects a + smiling face + b. A returned scalar length is not a Java substring endpoint. Empty text maps both coordinates to [0, 0). Combining e and an accent are two scalar values; composed accented e is another value. No normalization, case folding or grapheme segmentation is performed.

## Memory, traces and shape checks

The text projection makes two O(m) int arrays, one for values and one for source offsets. Validating, projecting and scanning take expected linear time in UTF-16 length under hashing assumptions. The map may keep every distinct decoded value. Returning a selected substring adds copying proportional to that UTF-16 length.

A trace cap limits only retained Step records. Even cap zero validates arguments and scans the whole token input; it does not bound map size or scan time. Step checks local geometry and immutable best-range presence, not that caller-built metadata is a true algorithm trace. TextRange checks compatible widths, not that two manually constructed ranges refer to the same source text. Only the methods establish those stronger meanings.

## Alternatives and practice

Use a char contract when the task explicitly counts UTF-16 units, or a checked ASCII array when the domain supports it. Use externally defined grapheme tokenization if the task counts user-perceived characters. Neither generic Java key type nor this scalar helper supplies that automatically. The [comparison](../comparisons/unique-token-versus-counted-windows.md) separates symbol choice from validity state. The [main lesson](../notes/08-longest-substring-without-repeating-characters.md) includes complete source and [practice](../problem-sets/unique-substring-practice.md).


## Visual explanation

![Diagram: Choose symbol units before returning text boundaries](../diagrams/unique-token-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Original Java String] --> B[Validate surrogate pairs]
 B --> C[Project scalar int values]
 C --> D[Find unique token range]
 D --> E[Map token boundaries to UTF-16 offsets]
 E --> F[Copy selected text only if requested]

```

</details>

[Editable diagram source](../diagrams/unique-token-contract.mmd).
