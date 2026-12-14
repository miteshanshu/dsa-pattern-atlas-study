# A frequency ranking ledger

[Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

![Diagram: Counting, frozen order and expansion](../diagrams/frequency-order-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["After prefix 4, 2, 4<br/>4 has count 2, first 0<br/>2 has count 1, first 1"] --> B["After full input<br/>4:3:first 0, 2:2:first 1<br/>7:1:first 3, 9:1:first 6"]
 B --> C["Descending counts<br/>Tie first 3 precedes first 6"]
 C --> D["Output positions<br/>0..2:4, 3..4:2, 5:7, 6:9"]
 D --> E["Seven input occurrences<br/>Seven output writes"]
```

</details>

## Count the actual prefix

Input is `[4,2,4,7,2,4,9]`. Direction is decreasing frequency. Equal frequencies use first appearance. Positions are zero-based.

- Index 0, value 4: create `(4,1,0)`.
- Index 1, value 2: create `(2,1,1)`.
- Index 2, value 4: replace its summary with `(4,2,0)`.
- Index 3, value 7: create `(7,1,3)`.
- Index 4, value 2: replace with `(2,2,1)`.
- Index 5, value 4: replace with `(4,3,0)`.
- Index 6, value 9: create `(9,1,6)`.

After each update, counts sum to the prefix length. Each first index still points to that key's earliest occurrence. No update shifts it to the latest occurrence.

## Freeze before comparing

The map's iteration order is irrelevant. The frozen records rank by descending count: 4 before 2 before the tied count-one groups. Compare first indices 3 and 6 to order 7 before 9. The final ranked list is `(4,3,0)`, `(2,2,1)`, `(7,1,3)`, `(9,1,6)`.

Expansion writes 4 to indices 0..2, 2 to 3..4, 7 to 5, and 9 to 6. The result is `[4,4,4,2,2,7,9]`. Seven output writes match the seven input occurrences. The actual demo prints these records and output. Comparator calls depend on the sorting implementation and initial list order, so this ledger does not invent an exact comparison count.

## Change one rule at a time

Keep decreasing frequency but change the tie to decreasing value. Only count-one keys swap, producing `[4,4,4,2,2,9,7]`. Keep first appearance but change frequency to increasing: `[7,9,2,2,4,4,4]`. Reversing the entire previous output would reverse both frequency and tie behavior, so it is not a general implementation of changing one option.

For `[2,1,2,1]`, both keys have count 2. Grouping by first appearance gives `[2,2,1,1]`. A stable sort of original occurrences using only equal frequencies would leave `[2,1,2,1]`. These are different contracts, not conflicting sorting results.

## Trace ownership and cost

The trace stores two immutable lists of immutable groups. It does not store every prefix map or the expanded array. At most 64 input items are accepted;65 is rejected. Retained snapshot memory is O(u). Construction temporarily creates measured output arrays, so peak trace space is O(n+u), while counting/sorting time remains expected O(n+u log u). Output arrays returned by measured sorting are defensive copies. Mutating one result array cannot change a later read of the same Result.
