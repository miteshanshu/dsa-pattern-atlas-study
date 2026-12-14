# Tokens, offsets, ownership and costs are separate contracts

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Input and result

The primary API takes full-int tokens. It does not assume a small direct-address universe. Null is rejected before work; negative K is rejected. Empty input and K 0 return earliest [0, 0). Longest, quadratic and binarySearch return a Range with half-open original token indexes. Equal maxima keep the earliest start. Range constructors check nonnegative ordered coordinates, not that a caller-built range came from any input.

TextRange contains a token range and original UTF-16 range. longestScalars validates every surrogate pair before decoding, even if K 0. A lone high or low surrogate is rejected. Supplementary values occupy one token but two UTF-16 units. Combining marks remain separate scalars; no normalization, case folding or grapheme segmentation is performed.

## Ownership

The ordinary scans read the caller array and never mutate it. The caller must not mutate it concurrently during a scan. trace takes a private clone before scanning, but concurrent mutation during that copy is still not supported. Returned Range, TextRange and Step records contain only immutable values. The returned trace list is unmodifiable and contains no mutable frequency-map aliases.

Step stores right, token, left before and after repair, settled support, best witness and cumulative long count. It validates basic geometry and nulls, not provenance or the truth of a caller-built event. The cap bounds retained events, not scanning or whole-text validation.

## Space without hidden copies

longest and countAtMost scan with O(min (n, K+1)) transient hash keys and O(1) scalar result. Integer boxing and table storage are part of the map cost. trace additionally copies n tokens and retains up to min (n, cap) events, so it is not constant-space. No entire map is copied per event.

longestScalars uses two arrays proportional to the scalar count plus a full validation/decoding pass. Original text length c is in UTF-16 units. Total time is O(c) expected and total auxiliary space O(c), even when the longest chosen range is empty. The final selected substring, if the caller requests one, costs its own output space.

countAtMost uses long. At most n(n+1)/2 nonempty ranges fit within a Java array's int-sized length, and this fits signed long. n = 100000 already gives 5000050000, which does not fit int. Native 992 returns int only under its current n <= 20000 bounds and uses Math.toIntExact after long intermediate arithmetic.

## Binary feasibility costs differ

The fully repaired scan retains K+1 types transiently. The slower fixed-width feasibility test may retain all distinct values of a candidate width, even when far more than K. Therefore binarySearch has expected O(n log (n+1)) time and O(n) worst-case map space, not the optimized scan's K-sized claim. Both return an earliest witness via a final earliest-feasible scan.

## Edge cases and checks

Tests cover empty input, zero and huge budgets, full-int keys, all equal/all distinct, tied maxima, repeated removals, malformed surrogates, capped immutable traces, and counts exceeding int. Independent pair-enumeration cases check range and count; scalar checks independently reconstruct original offsets.

## Visual explanation

![Diagram: Tokens, offsets, ownership and costs are separate contracts](../diagrams/distinct-budget-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose full-int tokens or validated scalars"] --> B
 B["Reject null and negative budget"] --> C
 C["Validate entire scalar text before zero result"] --> D
 D["Return immutable half-open coordinates"] --> E
 E["Account for maps and projection arrays"] --> F
 F["Keep trace copy and output costs explicit"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-contract.mmd).
