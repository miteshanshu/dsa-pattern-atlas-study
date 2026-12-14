# Choose character units and output ownership explicitly

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Code points choose this optimum

Java String indices count UTF-16 code units. A supplementary code point uses two units. The [core](../src/main/java/atlas/window/MinimumCoverWindow.java) decodes codePoints arrays, chooses the fewest source code points and returns their half-open coordinates. A parallel offsets array maps every source token boundary back to UTF-16 for substring slicing.

For source emoji+a+b+emoji and target a+emoji, the earliest optimum has two code points but three UTF-16 units. Returning endCodePoint directly as a String substring index would cut at the wrong place. Source high-surrogate+X+low-surrogate does not contain the combined emoji code point, although a UTF-16 multiset can count those separate units.

The earlier [Strings lesson](../../05-strings/notes/20-minimum-window-substring.md) intentionally has that different unit contract and remains unchanged.

Java traversal emits unpaired surrogate values as individual tokens. This implementation follows that behavior rather than silently replacing or rejecting them. Code points are not grapheme clusters. Composed e-acute and e+combining-acute are distinct token sequences here. No normalization, locale case folding or user-visible character segmentation is performed.

## Empty, absent and ties

An empty target returns Optional.of([0,0)) in both coordinate systems. A nonempty target that cannot be covered returns Optional.empty. Null inputs reject. Earliest source token start wins equal minimum token lengths, because best changes only on strict shortening.

Range values are immutable. Their constructor checks nonnegative ordered coordinates and basic length shape. It cannot verify that offsets refer to a particular source string or cover a particular target. Callers must use a Range with the source from which it was obtained. The result is not a universal provenance certificate.

## Memory and trace ownership

The source and target Strings are immutable. The implementation materializes both code-point arrays and the complete source UTF-16 boundary array. Therefore whole-API auxiliary memory is O(m+n), even though need and have retain only O(k) required types. The map count excludes irrelevant tokens.

Returning Optional<Range> does not create the matched substring. A caller can slice once at the end using `startUtf16`/`endUtf16`; that returned string has its own output costs. The implementation never creates a string for every candidate.

trace returns an immutable detached list. cap bounds retained candidate events, not decoded arrays, scan work or best-answer computation. It returns the prefix of the complete valid-candidate sequence. There are at most m such events because every event removes one different left boundary. Empty-target trace is empty by convention. Negative caps reject.

## Tests and failure conditions

Tests cover supplementary characters, separated surrogate halves, unpaired surrogates, normalization differences, repeated targets, missing targets, equal optima, nulls and immutable trace mutation. An independent sorted-token oracle checks ranges without either scalar invariant. Official [76](../solutions/cover-minimum-76.md) needs only upper/lowercase English letters, so its ASCII-native solution is intentionally narrower.

Do not describe O(k) maps as O(k) total memory for this API. Do not promise streaming without retaining enough departing tokens and result information. Do not call code-point length a grapheme count. To revise, construct a candidate whose code-point and UTF-16 lengths differ and show exactly which indices String.substring needs.

## Visual explanation

![Diagram: Choose character units and output ownership explicitly](../diagrams/cover-units-and-ownership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Immutable Java String] --> B[Decode code points]
 B --> C[Record UTF16 boundary offsets]
 C --> D[Minimize number of code points]
 D --> E[Return immutable Range with both units]
 E --> F[Slice once using UTF16 offsets]
 F --> G[No grapheme or normalization promise]
```

</details>

[Diagram source](../diagrams/cover-units-and-ownership.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
