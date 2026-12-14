# A seven-step exact replacement ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Use the compiled demo as the record

The input is `AABABBA`, budget 1. Indices are original zero-based positions; end is exclusive. Counts describe the repaired live range, not the best saved range. The [demo source](../src/main/java/atlas/window/ReplacementFrontierDemo.java) prints all seven steps and both plans below. These values are observed program output, with the meaning explained here.

The scanner always adds the new letter before deciding whether to remove left. Each snapshot is taken after every required removal, so its deficit is genuinely within budget. A capped trace would save only the first snapshots while still processing the whole string.

![Diagram: A seven-step exact replacement ledger](../diagrams/replacement-frontier-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[End 4 AABA costs one] --> B[Add B gives AABAB cost two]
 B --> C[Remove first A gives ABAB cost two]
 C --> D[Remove next A gives BAB cost one]
 D --> E[Later BABB ties width four]
 E --> F[Keep earlier AABA witness]
 F --> G[Plan edits original index two]
```

</details>

[Editable diagram](../diagrams/replacement-frontier-ledger.mmd).

## End 1, add A at index 0

Live `[0,1)` is A. Its counts are A 1, exact target A, maximum 1 and deficit 0. No removal happens. Best becomes `[0,1)`, length 1. This is both a feasible candidate and the earliest possible range ending here.

## End 2, add A at index 1

Live `[0,2)` is AA. A 2 gives maximum 2 and deficit 0. No removal happens. Best becomes `[0,2)`, length 2. Keeping both occurrences needs no edit even though the budget permits one.

## End 3, add B at index 2

Live `[0,3)` is AAB. A 2/B 1 gives maximum 2, target A and deficit 1. No removal happens. Best becomes `[0,3)`, length 3. The concrete edit would be original index 2.

## End 4, add A at index 3

Live `[0,4)` is AABA. A 3/B 1 gives maximum 3 and deficit 1. No removal happens. Best becomes `[0,4)`, length 4. This is the earliest optimal range eventually returned.

## End 5, add B at index 4

Before repair, `[0,5)` is AABAB with A count 3 and B count 2, maximum 3 and deficit 2. Remove A at index 0. The intermediate `[1,5)` is ABAB with A count 2 and B count 2: width 4 minus maximum 2 still costs 2. A single removal has not restored exact validity.

Remove A at index 1 as well. The retained `[2,5)` is BAB with A 1/B 2, target B, maximum 2 and deficit 1. This step records removed=2. Its width 3 does not beat best `[0,4)`. If I used a stale high=3 here, ABAB could look feasible, but no one-edit plan exists for it.

## End 6, add B at index 5

Live `[2,6)` is BABB with A 1/B 3. Maximum is 3, target B and deficit 1. No removal happens. Width 4 ties the best but starts later. The earliest-start comparator keeps `[0,4)`. A valid alternate plan would change original index 3 to B, but it is not the chosen range.

## End 7, add A at index 6

Before repair, `[2,7)` is BABBA with A 2/B 3, width 5 and deficit 2. Remove B at index 2. Intermediate `[3,7)` is ABBA with A count 2 and B count 2, deficit 2 again. Remove A at index 3. Retained `[4,7)` is BBA with A 1/B 2, maximum 2 and deficit 1. This step also records removed=2. Final live width 3 is not the answer; saved best remains width 4.

## Read the actual scalar output

The seven post-repair left values are `0,0,0,0,2,2,4`. Mode counts are `1,2,2,3,2,3,2`, deficits are `0,0,1,1,1,1,1`, and removal counts are `0,0,0,0,2,0,2`. There are 7 processed endpoints and 4 total removals. At every retained step, adding back the immediately preceding position, when one exists, would exceed the budget. That independently checks the earliest feasible frontier.

The returned plan is range `[0,4)`, OptionalInt target 65, editIndices `[2]`. Code 65 is A. Only B at index 2 differs from A inside AABA. Changing it produces a four-letter A range without touching positions outside the chosen range. The String passed to the method is unchanged.

A second printed plan uses `ABBA`, budget 2. Its whole range `[0,4)` has tied mode counts A count 2 and B count 2. Alphabetic target tie-breaking chooses A, and editIndices are `[1,2]`. This uses two edits, not one. The distinction matters because the historical length method finishes on those same letters in the first example but has a different output promise.

## Compare the lazy ending without reusing it as a witness

The printed historicalLength is 4 for AABABBA with budget 1. Its final retained range can be `[3,7)`, ABBA. High=3 came from an earlier live range; current maximum is only 2. Its width gives the optimum length, but the final positions do not meet the budget. [The historical proof](../comparisons/replacement-frontier-versus-historical.md) explains why the number remains sound.

The exact trace intentionally records enough scalar facts to audit movement without retaining every full histogram. Its output is O(min(cap, n)), not a certificate of all source facts by itself. [The contract](../explanations/replacement-frontier-contract.md) explains why public record shapes are not authenticated histories.

Revision exercise: pause after the first removal at end 5. Recount all letters before deciding whether to score. The right answer is still deficit 2, so removing exactly one unit by habit would fail the exact invariant. Next exercise: at end 6, explain why a later valid width-four range does not replace the saved earliest one.
