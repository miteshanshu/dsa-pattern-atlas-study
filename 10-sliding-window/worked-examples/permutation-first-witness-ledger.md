# Trace the first witness without losing later windows

[Chapter](../README.md) | [Repository](../../README.md)

## Inputs and target

Pattern is `aab`, text is `caaabac`, and width is 3. Target frequencies are a: 2, b: 1, c: 0. All other lowercase bins are zero on both sides unless an unrelated letter enters. The first three full candidates are enough for the decision, but the diagnostic trace keeps five to expose overlaps and later failure.

### Right index 2

Range: [0, 3).

Text: caa.

Counts for a, b, c: 2, 0, 1.

Unequal bins: 2.

Decision: Continue.

### Right index 3

Range: [1, 4).

Text: aaa.

Counts for a, b, c: 3, 0, 0.

Unequal bins: 2.

Decision: Continue.

### Right index 4

Range: [2, 5).

Text: aab.

Counts for a, b, c: 2, 1, 0.

Unequal bins: 0.

Decision: Return start 2.

### Right index 5

Range: [3, 6).

Text: aba.

Counts for a, b, c: 2, 1, 0.

Unequal bins: 0.

Decision: Trace only, later match.

### Right index 6

Range: [4, 7).

Text: bac.

Counts for a, b, c: 1, 1, 1.

Unequal bins: 2.

Decision: Trace only, no match.


## Before the first full range

Initialization has have all zero and unequal 2, because only a and b are required. Inserting c makes c unequal too, so unequal becomes 3. The first a still leaves a short, keeping 3. The second a makes a equal, reducing the total to 2. Only now is width 3 reached. The two failures are b missing and c surplus. Warm-up prefixes were never queried as candidates.

At right 3, another a enters. Its bin changes from equal to surplus, briefly making unequal 3. The old c then leaves and its bin becomes equal zero, returning unequal to 2. The settled candidate is `aaa`, not `caaa`. Querying before expiration would use a four-position range and the wrong predicate.

At right 4, b enters and its bin becomes equal, reducing unequal from 2 to 1. The outgoing a then leaves, taking a from 3 to 2 and reducing unequal to zero. The complete range is [2, 5), so firstStart returns 2. All earlier starts have already failed in order.

## Equal boundary letters

At right 5, an a enters and another a leaves. Between those changes the a count is 3 and the unequal counter is 1. After both changes the count returns to 2 and unequal returns to zero. The new range `aba` is another permutation. Its different order does not matter; its different start does matter if reporting every witness.

At right 6, c enters and a leaves. Both bins become unequal, producing 2. The final candidate `bac` lacks one a and has a surplus c. The trace has not silently assumed every range after the first success also succeeds.

## Reproduce the output

Run [PermutationWindowDemo](../src/main/java/atlas/window/PermutationWindowDemo.java) after compiling the module. It prints pattern/text, contains true, firstStart 2, and the five immutable WindowCheck records. Each record uses an exclusive end and states the settled unequal-bin count. The [tests](../src/test/java/atlas/window/PermutationWindowTest.java) compare every trace bin with a fresh independently rebuilt histogram.

Changing text to `aaab` with pattern `ab` makes the final width-two range `ab` the first witness. This catches code that forgets the final query. Changing to `abab` makes every width-two candidate a witness, including the overlapping `ba`; this catches code that jumps by the width after finding a match.

For revision, compute the counter before and after each update at right 4 and right 5. Explain why the decision can stop at 2 but the trace continues. Do not describe a bounded trace as proof that the algorithm scanned or returned every possible witness.

## Visual explanation

![Diagram: Trace the first witness without losing later windows](../diagrams/permutation-first-witness-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["caa: a2 b0 c1, unequal 2"] --> B["aaa: a3 b0 c0, unequal 2"]
 B --> C["Insert b: b reaches quota"]
 C --> D["Expire a: a reaches quota"]
 D --> E["aab: unequal zero, first start two"]
 E --> F["Trace continues: aba also matches"]
 F --> G["Final bac: a short, c surplus"]
```

</details>

[Editable source](../diagrams/permutation-first-witness-ledger.mmd) | [SVG](../diagrams/permutation-first-witness-ledger.svg)
