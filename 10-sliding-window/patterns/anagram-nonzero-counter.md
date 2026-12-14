# One counter for all frequency differences

[Chapter](../README.md) | [Repository](../../README.md)

## State exactly what zero means

Define `difference[c]=need[c]-have[c]`. Let nonzero be the number of bins whose difference is not zero. This is a count of mismatching symbol types, not missing character occurrences. For pattern aaa with an empty window, nonzero is 1 while missing occurrences is 3. Neither name can be substituted for the other.

The equality test is exact: nonzero == 0 if and only if every difference bin is zero, if and only if the represented window has the pattern multiset. Full width remains an explicit query guard. An initialized pattern histogram alone does not represent a complete text candidate.

## Derive an update that cannot forget a crossing

Suppose only bin c changes by delta. The old contribution of c to nonzero is 1 when its old value is nonzero, otherwise 0. Remove that contribution. Add delta to the bin. Add its new contribution. Every other bin is unchanged, so the scalar is restored exactly.

There are four possibilities. Zero becoming nonzero raises the count. Nonzero becoming zero lowers it. Nonzero remaining nonzero leaves it unchanged. Zero remaining zero also leaves it unchanged, although the current implementation only applies changes of plus or minus 1. This before-and-after rule does not need a fragile collection of special cases for negative deficits.

Pattern abc against current window aab gives differences a=-1, b=0, c=1, so nonzero 2. If the old a leaves, a becomes 0 and nonzero drops to 1. If c then arrives, c becomes 0 and nonzero drops to 0. If the two changes occur in the reverse order, the intermediate count differs but the final state agrees. Never expose the intermediate state as the next full candidate.

## Incoming equals outgoing

In text abab with width 2, moving ab to ba adds a and removes a. A temporarily goes from 0 to-1 and back to 0. The helper first raises and then lowers nonzero. A shortcut that skips updates when the letters are equal can be correct, but is unnecessary. The general helper already proves the behavior and is easier to test.

Do not decrement nonzero every time an incoming character appears in the pattern. The transition from difference -1 to-2 is surplus becoming more surplus, not a newly satisfied type. Do not count only positive bins unless your invariant and width proof explicitly support a missing-only test.

## This is a representation improvement, not a new big-O result

For 26 lowercase letters, both full comparison and nonzero updates take linear time overall. The scalar avoids rescanning 26 bins per query. It does not justify an unmeasured claim that it runs faster on every machine. It adds state and proof obligations, so the simpler comparison version remains useful.

The [tested core](../src/main/java/atlas/window/AnagramWindows.java) uses one helper for both signs. Counting and collecting starts retain the same invariant, but count avoids output storage. Explain initialization from the empty histogram, every equality crossing, the full-width guard and the end-of-text query before using the helper from memory.

## Visual explanation

![Diagram: One counter for all frequency differences](../diagrams/anagram-nonzero-counter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One bin changes: old value zero"] --> B["Remove old contribution: subtract zero"]
 B --> C["Incoming letter makes value minus one"]
 C --> D["Add new contribution: nonzero plus one"]
 D --> E["Outgoing same letter restores zero"]
 E --> F["Remove old one, add new zero"]
 F --> G["Full slide restores the mismatch count"]
```

</details>

[Editable source](../diagrams/anagram-nonzero-counter.mmd) | [SVG](../diagrams/anagram-nonzero-counter.svg)
