# Retire a start after its first sufficient end

[Chapter](../README.md) | [Repository](../../README.md)

For shortest sum at least a positive target, adding nonnegative costs cannot destroy sufficiency. Removing costs can destroy it. Record a real sufficient candidate before each removal. This is the opposite timing from longest at most budget.

The proof is easiest per start, not by claiming the post-shrink window is valid. Consider a start s at the moment it is removed. Before this end, s either had not yet entered the live left position or its window was insufficient. In either case, any earlier sufficient end for s would already have caused the ordered shrink loop to reach and remove it: starts before s cannot be insufficient while s is sufficient because their costs are at least s's costs. Thus this is the earliest sufficient end for s. Every later end with the same start makes a longer interval. Recording now finishes that start forever.

If the current live sum is below target, every later start for this same end is also below target. The loop therefore misses no sufficient suffix by stopping. Every start is either removed once at its earliest sufficient end or never reaches target. Taking the shortest recorded candidate covers every possible global optimum.

## Trace the zeros as well

On [0, 0, 4], target 4, the first sufficient end produces lengths 3, 2 and 1 in that order. Removing either leading zero leaves the sum sufficient, so the while loop must continue. The final removal of 4 leaves an empty, insufficient live state. Recording only after the loop would record no answer at all.

On [4, 4], target 4, both singleton candidates have length one. The strict earliest-start tie rule retains [0, 1). No array values are sorted or changed. A witness records its original sum and half-open boundaries.

## Positive target is a real precondition

If target were zero, even the empty range would be sufficient. A loop with no nonempty guard could remove beyond the current end. The reusable API rejects target <= 0 and documents that scope before execution. The official 209 task also promises a positive target and positive input. The reusable method permits zero costs because this retirement proof still holds.

Signed costs break both stopping and retirement arguments. With [1, -1, 3], target 3, the live sum reaches 3. Removing 1 makes it 2 and stops a plain loop. Removing the next negative would recover sufficiency and reveal [3], but the plain state does not discover it. The [signed comparison](../comparisons/variable-window-direction-and-signed.md) replaces this invariant rather than hiding the failed case.

## Visual explanation

![Diagram: Retire a start after its first sufficient end](../diagrams/cost-lower-bound-retirement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Expand to a sufficient sum"] --> B["Record this nonempty interval before removal"]
 B --> C["This start has its earliest sufficient end"]
 C --> D["Any later end for the same start is longer"]
 D --> E["Retire start and remove its cost"]
 E --> F["Still sufficient? Record and retire the next start"]
```

</details>

[Editable diagram source](../diagrams/cost-lower-bound-retirement.mmd).
