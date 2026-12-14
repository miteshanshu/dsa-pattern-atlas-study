# Six inversions through actual merge batches

[Main note](../07-sorting-algorithms/notes/14-count-inversions.md) | [Sorting chapter](../07-sorting-algorithms/README.md) | [Root](../README.md)

## Keep original pairs separate from working positions

The [compiled demo](../07-sorting-algorithms/src/main/java/atlas/sorting/InversionCounterDemo.java) uses [3, -1, 3, 2, -1]. Name the occurrences by original position only for checking: index 0 contributes pairs with 1,3,4; index 2 contributes pairs with 3,4; index 3 contributes one pair with 4. There are six. The two 3 s and two -1 s remain distinct occurrences, but equal-valued pairs do not qualify.

![Diagram: inversion-batches-ledger](../07-sorting-algorithms/diagrams/inversion-batches-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 3, -1, 3, 2, -1"] --> B["Left child adds 1<br/>Right subtree adds 3"]
 B --> C["Final halves: -1, 3 and -1, 2, 3"]
 C --> D["Right -1 beats remaining 3: add 1<br/>Right 2 beats remaining 3: add 1"]
 D --> E["Total 6<br/>Sorted: -1, -1, 2, 3, 3"]
```

</details>

## Read each emitted record

Ranges are half-open. A batch records lo, mid, hi, the current leftStart, the selected right value, a copied sorted left suffix, the batch size and the running total across completed batches. Its indices describe the current recursive working interval. They are not a reconstructed original pair list.

Each line below is one emitted batch. The range is [lo, hi), followed by mid and the selected right value.

- Range [0, 2), mid 1. Right -1 beats suffix [3]. Add 1, total 1.
- Range [3, 5), mid 4. Right -1 beats suffix [2]. Add 1, total 2.
- Range [2, 5), mid 3. Right -1 beats suffix [3]. Add 1, total 3.
- Range [2, 5), mid 3. Right 2 beats suffix [3]. Add 1, total 4.
- Range [0, 5), mid 2. Right -1 beats suffix [3]. Add 1, total 5.
- Range [0, 5), mid 2. Right 2 beats suffix [3]. Add 1, total 6.

The first child sorts [3, -1] to [-1, 3] and contributes one. In the right subtree, [2, -1] contributes one, then merging [3] with [-1, 2] contributes two. The final halves are [-1, 3] and [-1, 2, 3]. Their first -1 tie takes the left occurrence and contributes zero. The right -1 then beats the remaining 3, and right 2 beats that same remaining 3. The final 3 tie takes left and contributes zero.

The result is Counted with inversions 6 and sorted [-1, -1, 2, 3, 3]. The original input still prints [3, -1, 3, 2, -1]. The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/InversionCounterTest.java) assert that each suffix value exceeds its selected right value, each suffix is sorted and each added count equals mid-leftStart. They also compare the sum with an independent original-pair enumeration.

## A larger batch makes the reason visible

For sorted halves [1, 4, 4] and [2, 4], take 1 first. Right 2 then beats the whole suffix [4,4], contributing two distinct original pairs. Both ties with right 4 contribute zero. Grouping counts occurrences, not distinct numeric values. A set would incorrectly lose one of the two qualifying 4 occurrences.

## What the trace costs

The fast counter does not retain suffix lists. The trace does, so a single merge may copy suffixes of lengths m, m-1 and so on. Its worst-case retained data and construction work are quadratic. Length 48 is a hard teaching cap, not a claim that a large production count needs such a small limit. The count and immutable sorted-result methods accept larger arrays subject to memory limits.

For revision, recompute the ledger after replacing the last-1 with 3. Identify which batches disappear, which recursion boundaries remain and why the original index 0 still precedes values that move into different working slots. Do not infer original identities from leftStart alone. See the [batch invariant guide](../07-sorting-algorithms/patterns/strict-cross-inversion-batches.md) when the grouped addition is unclear.
