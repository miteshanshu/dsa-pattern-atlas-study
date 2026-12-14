# Choose the input unit before the window

[Chapter](../README.md) | [Repository](../../README.md)

## The supported domain is part of correctness

The core accepts pattern first and text second, with lowercase English a-z only. Null arguments cause NullPointerException. An empty pattern causes IllegalArgumentException. Empty text is valid. No-fit input returns -1 or false only after every symbol has been checked. There is no silent lowercasing, filtering or Unicode normalization.

This is deliberately broader than the official 567 contract in one respect, empty text, and stricter about unsupported symbols through explicit validation. The judge promises nonempty lowercase strings, so a native solution may rely on that promise. A reusable helper must state its own policy instead of accidentally inheriting it from one platform example.

`firstStart("ab", "ab!")` must reject the exclamation mark even though a valid witness begins at zero. Returning immediately during validation would make errors depend on witness placement. `firstStart("ab!", "a")` must also reject, rather than hiding the invalid pattern behind its impossible length. Validation is a whole-input pass before search. This costs O(n+m) even on an immediate witness.

## Empty patterns have competing conventions

Mathematically, an empty pattern can match an empty range at every boundary, including zero. An existence API could therefore return true. A reporting API might return n+1 boundaries, and a first-position API might return zero. Other libraries reject the query. None of these conventions should be invented invisibly. This core rejects empty patterns across all entry points. The official problems used here exclude them.

The trace limit is independent of the pattern policy. Limits 0 through 1,000 are accepted. Zero returns an empty trace after validation, not an unchecked success. Invalid limits throw. Each row is an immutable record and the returned list is immutable. It is a bounded diagnostic prefix, not a complete witness inventory or a mutable view into internal state.

## Java text units

The Java 17 String specification defines UTF-16 code units and says supplementary characters use surrogate pairs. `length` and `charAt` operate on those units. A 26-bin array supports only the stated lowercase alphabet. Expanding to 256 bins still does not cover all Java char values. Replacing it with `Map<Character,Integer>` covers char keys, not arbitrary user-perceived characters.

A code-point version would iterate code points, choose whether returned offsets are code-point positions or original UTF-16 indices, and keep the mapping if needed. Canonical equivalence and grapheme clusters are additional choices. A precomposed accented character and a base character plus combining mark do not become equal automatically. These are boundaries of this lesson's API, not claims that the lowercase implementation already handles them.

## Return values and storage

The earliest original start is an int because String indexing is int-based. -1 means no candidate. The decision allocates no list of all witnesses. Its arrays use O(26) working storage. A trace adds O(k) output for k retained rows, bounded by 1,000; copying that list to make it immutable can briefly retain another reference array.

Int frequencies count positions safely. For each have bin, the greatest transient window size is at most n. A width-m scan adds before removing, but an m+1 transient state occurs only when n is larger than m. No arithmetic uses a char as a counter. Strings remain unchanged because they are immutable and only read.

For revision, explain which unsupported input is rejected, why validation precedes an early result, and what one returned index counts. Then compare the declared core contract with the [native 567 method](../solutions/permutation-existence-567.md). A claim of generic Unicode support would require a different contract and tests, not a larger marketing label.

## Visual explanation

![Diagram: Choose the input unit before the window](../diagrams/permutation-input-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Pattern first, text second"] --> N1
 N1["Reject null or an empty pattern"] --> N2
 N2["Read every symbol of both inputs"] --> N3
 N3["Reject any symbol outside lowercase a-z"] --> N4
 N4["Only then search full-width candidates"] --> N5
 N5["Return original start, or -1 when absent"]
```

</details>

[Editable source](../diagrams/permutation-input-contract.mmd) | [SVG](../diagrams/permutation-input-contract.svg)
