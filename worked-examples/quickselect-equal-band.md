# Follow the equal band

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## One input, three rank decisions

Use `[7, 2, 7, 4, 1, 7, 9]`. The sorted oracle is `[1, 2, 4, 7, 7, 7, 9]`. The [diagnostic](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java) chooses the first active value, so the first pivot is 7. This trace is deterministic; it is not the randomized fast method's complexity example.

Read [partitioning](../patterns/three-region-rank-partition.md) and [rank interval selection](../patterns/one-active-rank-interval.md) first. Bounds are half-open, and target ranks are zero-based ascending indices throughout.

![Diagram: rank-worked](../07-sorting-algorithms/diagrams/rank-worked.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First pivot 7, band 3 to 6<br/>2, 4, 1 | 7, 7, 7 | 9"] --> B["Target rank 1 keeps indices 0 to 3"]
 B --> C["Pivot 2, band 1 to 2<br/>1 | 2 | 4"]
 C --> D["Rank 1 lies in equal band<br/>Return 2"]
```

</details>

## First scan

Start `lo = 0`, `hi = 7`, `lt = 0`, `i = 0`, `gt = 7`. Reading 7 advances i to 1. Reading 2 swaps slots 0 and 1, leaving `[2, 7, 7, 4, 1, 7, 9]`, lt = 1 and i = 2. The next 7 advances i to 3.

Reading 4 swaps slots 1 and 3, leaving `[2, 4, 7, 7, 1, 7, 9]`, lt = 2 and i = 4. Reading 1 swaps slots 2 and 4, giving `[2, 4, 1, 7, 7, 7, 9]`, lt = 3 and i = 5. The next 7 advances i to 6. Reading 9 decrements gt to 6 and exchanges slot 6 with itself. i stays 6. The unknown interval is now empty.

The completed equal band is `[3, 6)`. Smaller values occupy `[0, 3)` and the larger value occupies `[6, 7)`. No side is promised to be sorted. The equal band contains three copies of 7 because multiplicity belongs to positional rank.

## Three mutually exclusive outcomes

For rank 3, return 7 immediately because 3 is inside `[3, 6)`. It would also answer ranks 4 and 5. Do not treat gt = 6 as part of the equal band.

For rank 1, keep `[0, 3)`. Pivot 2 scans `[2, 4, 1]`. After classifying 2, the 4 swaps with the last unknown 1, giving `[2, 1, 4]`. The incoming 1 must still be inspected. It swaps before 2 and gives `[1, 2, 4]`. The equal band is `[1, 2)`, so return 2. Advancing i after the first right swap would have skipped that 1 and broken the proof.

For rank 6, keep `[6, 7)`, whose only value is 9. The diagnostic records the one-value equal band and returns 9. The randomized fast loop instead exits when its interval has one value. Both follow the same rank contract, but their trace record counts need not match.

## Prefix selection and costs

For exactly three smallest values, the library selects rank 2 and copies positions `[0, 3)`. Their order is unspecified. The demo with seed 25 prints `[2, 1, 4]`; sorting that result gives `[1, 2, 4]`. Returning all values at most the fourth-smallest threshold 7 would instead return six values, not three.

Each local scan takes time proportional to its active length. This diagnostic stores the entire array after every partition, so both retained space and total work can be quadratic. It rejects more than 48 values. The scalar randomized method has no snapshot history. The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/RankSelectionTest.java) check each region, decision and immutable snapshot, plus oracle results for every rank.

For revision, explain why the first partition's prefix is `[2, 4, 1]` rather than a sorted list. Predict what happens for an all-7 input. Convert third largest among seven values to rank 4. Then explain why no pivot can make rank 7 valid in this seven-value array. [Return to the main lesson](../07-sorting-algorithms/notes/15-quickselect.md).
