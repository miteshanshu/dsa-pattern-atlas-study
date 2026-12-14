# Decoded points and slice boundaries

[Hashing](../README.md) | [Repository root](../../README.md)

## Length and offset can use different units

Java String indices count UTF-16 code units. A supplementary code point uses a surrogate pair and takes two positions. A decoded point ordinal is therefore not always a valid substring boundary. I return both UTF-16 slice offsets and decoded length rather than hiding the distinction behind one integer.

![Diagram: Decoded points and slice boundaries](../diagrams/decoded-window-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Two supplementary faces<br/>UTF-16 boundaries 0, 2, 4"]
 A --> B["Decoded ordinals 0 and 1<br/>two different points"]
 B --> C["Result start 0, end 4<br/>length 2 decoded points"]
 C --> D["Slice uses UTF-16 offsets<br/>best-length comparison uses ordinals"]
```

</details>

[Editable source](../diagrams/decoded-window-boundaries.mmd).

Take two different supplementary faces. Their start/end boundaries are 0, 2, 4 in UTF-16, but their ordinals are 0 and 1. The decoded best range has length 2 and slice `[0,4)`. The unchanged earlier UTF-16 unique algorithm can return a different length because its tokens are individual char values. Neither result should be called wrong without first specifying the token contract.

## Carry enough information to jump both boundaries

The decoded method keeps a token ordinal for length comparisons and an offset for reading ` codePointAt`. Under each point the map stores its last ordinal and the UTF-16 offset immediately after that occurrence. If the old ordinal is inside the live range, set the new ordinal-left to oldOrdinal+1 and the new slice-left to oldEndUtf 16. If it is stale, keep both starts unchanged. These two updates must happen together.

For a repeated supplementary face at offsets 0 and 4 with one BMP letter between them, the old end is 2. The repaired slice begins at 2, not at ordinal 1 used as a raw String index. The decoder never starts inside a valid pair because it advances by ` Character.charCount(point)`after every read. The [library](../src/main/java/atlas/hashing/UniqueRanges.java) returns offsets without allocating a full decoded array or copying candidate substrings.

## What this does not promise

` codePointAt`combines a high surrogate followed by a low surrogate. Otherwise Java returns the single char value. Isolated surrogate units are supported with that exact behaviour. The method does not validate well-formed Unicode text, normalize canonically equivalent sequences, fold case or segment grapheme clusters. A letter plus combining accent has two decoded points even if displayed as one visible symbol. A family emoji can contain several points joined by a zero-width joiner.

The domain is Java's returned point values, including isolated surrogate values. Expected time is O(m) for mUTF-16 units and map space O(d) different decoded values in the prefix. Each read consumes one or two units; the algorithm does not repeatedly seek from the beginning. The result record is O(1). Copying its final substring costs the selected UTF-16 width. Decoding into an array first is a valid simpler alternative, but it adds O(p) storage for p points plus a boundary map if original offsets are needed.

The tests tokenize the finished String independently. This matters when individually appended surrogate fragments become a valid pair when adjacent. They compare range ordinals with an all-ranges pair oracle, then use independent ` offsetByCodePoints`to check both UTF-16 boundaries. Read the [main contract](../notes/13-longest-unique-substring.md), [worked trace](../worked-examples/unique-window-tmmzuxt.md) and [state comparison](historical-vs-live-window-state.md). Oracle 17 String defines these indexing and decoding rules.
