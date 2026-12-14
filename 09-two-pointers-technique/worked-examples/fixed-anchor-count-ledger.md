# Keep occurrence ownership while crediting whole blocks

[Two pointers](../README.md) | [Repository](../../README.md)

A trace should show what becomes impossible or counted after each move. I use small arrays so every credited block can be checked by hand. Sorted positions in these traces are not original-index witnesses.

## Exact equality with repeated anchors

Input [1,1,2,2,2,2], target 5 is already sorted. Anchor 0 holds 1. Left 1 holds 1,right 5 holds 2. The sum 4 is too small, and no partner at or below right 5 can complete this left. Retire left 1 without credit.

Now left 2 through right 5 all hold 2. Width 4 gives six distinct pairs: (2,3),(2,4),(2,5),(3,4),(3,5),(4,5). Each becomes a different triple when combined with anchor 0. Credit 6 and end this anchor. Anchor 1 also holds 1, but owns a separate set of six triples, all using index 1 instead of 0. Credit 6 again. Anchors 2 and 3 hold 2; every legal sum is 6, so they contribute 0. Total 12.

The unique value output would be [1,2,2] once. Do not import that output's equal-anchor skip into this trace. This [native multiplicity solution](../solutions/multiplicity-923.md) intentionally retains every occurrence anchor.

## Exact equality with two unequal runs

Input [1,2,2,3,3], target 6. Anchor 0/value 1 has left 1/value 2,right 4/value 3. The low run owns positions 1,2 and the high run owns 3,4. Product 2 times 2=4 counts exactly (0,1,3),(0,1,4),(0,2,3),(0,2,4). Consuming both runs finishes this anchor. Later anchors have minimum available sum 7, so no other triple qualifies.

One matching pair is not enough evidence to credit every partner between left and right. The legal exact partners are the matching runs. The all-equal case chooses two positions from one run instead of multiplying a run by itself.

## Strict-below row blocks

Input [-2,0,1,3], target 3. For anchor 0/value-2, left 1/value 0,right 3/value 3 gives sum 1. Every partner from 2 through 3 works. Credit 2 and move left 2. With value 1 and right 3/value 3 the sum 2 also qualifies. Credit 1 and move left 3,ending the scan.

Anchor 1/value 0 starts left 2/value 1,right 3/value 3,sum 4. It fails strict&lt;3,so retire right and finish. Total 3. The actual qualifying value triples are [-2,0,1],[-2,0,3],[-2,1,3]. This trace counts positions; repeated values would still own separate rows.

For a strict target 2, the equality sum 2 does not qualify, so total 2. For inclusive target 2,it does, giving 3. The [boundary template](../patterns/fixed-anchor-counting.md) changes the comparison explicitly.

## Inclusive interval without subtracting one

For [-1,0,1,2,-1,-4], the demo reports 3 exact-zero occurrence triples,12 strictly below 0 and 5 inside[-1,0]. The interval is atMost(0)-below(-1). An independent cubic position oracle computes each sum and applies both comparisons directly, not by calling the pointer implementation twice. That independence catches a shared off-by-one in both boundary functions.

With four zeros, atMost(0)=4 and below(0)=0. With fewer than three positions, both are 0. With the full long interval, every triple qualifies and choose(n,3) is evaluated in BigInteger. No lower-1 or target-minus-anchor subtraction is needed.

## Counterexamples worth tracing

In [0,0,0,0], skip the second anchor and the count drops from 4 to 3. Add right-left+1 in the strict-below example and self-pairs leak in. Keep old suffix endpoints after finishing anchor 0 andanchor 1 never sees its complete candidate family. Sort a contiguous-subarray problem and its position meaning disappears. Cast after an int addition and overflow may reverse the pointer decision.

Explain these failures before using the [complete Java class](../src/main/java/atlas/twopointers/FixedAnchorTriples.java). The [tests](../src/test/java/atlas/twopointers/FixedAnchorTriplesTest.java) include exhaustive small sequences, arbitrary long targets, full-int inputs, duplicate runs and input preservation. Local validations are not online verdicts.

![Diagram: fixed-anchor-count-ledger](../diagrams/fixed-anchor-count-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,1,2,2,2,2"] --> B["Anchor 0 owns six pairs"]
 B --> C["Anchor 1 owns six more"]
 C --> D["Later anchors own zero"]
 D --> E["Occurrence total 12"]
 E --> F["Unique-value total would be one"]
```

</details>

[Editable diagram](../diagrams/fixed-anchor-count-ledger.mmd).
