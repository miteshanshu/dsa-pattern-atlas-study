# Earliest-prefix boundary ledger

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: Earliest-prefix boundary ledger](../diagrams/earliest-prefix-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three zeros, target zero<br/>Four equal prefix boundaries"]
 B["Longest length is 3<br/>Keep boundary zero"]
 C["Number of ranges is 6<br/>Add frequencies 1, 2 and 3"]
 D["Shortest nonempty length is 1<br/>Query the latest earlier boundary"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

The trace uses boundary indices. Boundary r means r items have been consumed. The interval [start, end) includes start and excludes end. Prefix values are long; the map values are int boundaries. Input order is never changed.

## Signed input and an overwritten-zero bug

Input [1,-1, 5,-2, 3], target 3. Seed first = {0:0}, prefix 0, best [0, 0).

1. End 1 reads 1. Prefix 1 needs -2, absent. Store 1 at boundary 1. No matching range yet.
2. End 2 reads -1. Prefix 0 needs -3, absent. Preserve the original zero at boundary 0. Best remains [0,0).
3. End 3 reads 5. Prefix 5 needs 2, absent. Store 5 at boundary 3. Best remains [0,0).
4. End 4 reads -2. Prefix 3 needs 0, found at boundary 0. Candidate [0,4) has length 4 and becomes best. Store 3 at boundary 4.
5. End 5 reads 3. Prefix 6 needs 3, found at boundary 4. Candidate [4,5) has length 1, so best stays [0,4). Store 6 at boundary 5.

After end 2, prefix zero repeats. Do not replace boundary 0. At end 4, that old representative gives length 4. Overwriting zero at end 2 would produce only length 2 there. The later singleton at end 5 does not improve best. The final range contains 1,-1, 5,-2 and sums to 3.

The map ends with keys 0, 1, 5, 3, 6 and respective earliest boundaries 0, 1, 3, 4, 5. Printed key order may differ. The invariant concerns associated values, not display order.

## Three zeros and three output contracts

Input [0, 0, 0], target 0. For longest, first [0] remains 0 and distances become 1, 2, 3. For count, frequency of earlier zero boundaries grows 1, 2, 3 and contributions sum to 6. For shortest exact equality, querying the latest earlier zero then replacing it gives distance 1 each time. Querying after overwrite would manufacture empty distance 0.

A longest-only implementation that returns on the first match reports 1 instead of 3. A latest map used as longest also loses 2 and 3. A set reports existence but cannot recover a start boundary. These failures share an equation but retain the wrong information.

## Ties, absence and wide sums

For [2, 9, 2], target 2, both singletons qualify. The helper returns [0, 1), choosing the earlier start on equal length. The final [2, 3) candidate ties but does not replace it. If there is no matching range, the result is [0, 0), length 0. That sentinel is not a nonempty successful interval.

For [Integer.MAX_VALUE, 1], target 2147483648, the full range length 2 is valid. An int prefix would wrap and break the key equation. The reusable method accumulates into long from the first addition. For target Long.MIN_VALUE on [1, 2], the conservative target guard returns the no-match range before subtracting it.

## Restricted window counterexample

On [3,-2], target 1, the valid answer is [0, 2). A window that sees sum 3 and removes 3 has discarded the necessary start before the next value repairs the sum. The prefix method retains zero at boundary 0, reaches prefix 1 at end 2, queries zero and obtains length 2.

On nonnegative [0, 1, 0, 2, 0], target 3, all five values qualify. Keeping leading zeros on equality matters. The verified restricted implementation returns [0, 5), not a shortened suffix.

## Reproduce the states

Run `mvn -pl 04-arrays,08-hashing -am clean verify`, then `java -cp 04-arrays/target/classes atlas.arrays.LongestRangesDemo`. Its first two outputs are the same Range [startInclusive=0, endExclusive=4] from running sums and earliest prefixes. The remaining outputs include the length 5 nonnegative range, all-zero length 3, signed [3,-2] length 2, balanced binary length 2 and impossible-target no-match. The full output is checked separately rather than inferred from the diagram.

[Main note](../notes/08-longest-subarray-with-sum-k.md) | [Pattern](../patterns/first-occurrence-dominance.md) | [Comparison](../comparisons/prefix-first-last-and-frequency.md)
