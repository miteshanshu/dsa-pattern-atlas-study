# Practice the tail contract before choosing a writer

## One direct task and deliberately different transfers

[Move Zeroes, Easy 283](https://leetcode.com/problems/move-zeroes/) is the direct in-place stable task. Its [existing original explanation and solution](../../problem-sets/move-zeroes.md) stay unchanged. [Apply Operations to an Array, Easy 2460](https://leetcode.com/problems/apply-operations-to-an-array/) first performs all sequential adjacent equality operations and only then moves zeros. Its [existing solution](../../problem-sets/apply-operations-to-an-array.md) is reused unchanged. For [2,0,2], compacting first would create new adjacency and wrongly merge values.

[Duplicate Zeros, Easy 1089](https://leetcode.com/problems/duplicate-zeros/) is a reverse-expansion contrast. [Original solution](../solutions/duplicate-zero-1089.md). [Partition Array According to Given Pivot, Medium 2161](https://leetcode.com/problems/partition-array-according-to-given-pivot/) is a stable-buffer transfer. [Original solution](../solutions/stable-pivot-2161.md). [First Missing Positive, Hard 41](https://leetcode.com/problems/first-missing-positive/) uses value-derived cyclic placement. Its [existing original solution](../../solutions/first-missing-positive-placement-41.md) is linked unchanged as a contrast, not misclassified as stable compaction. A Hard label does not make the simple writer loop appropriate.

![Diagram: Practice the tail contract before choosing a writer](../diagrams/zero-restoration-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["283,direct"] --> B["Stable nonzeros<br/>Zero suffix"]
 C["1089,contrast"] --> D["Expand zeros<br/>Read backward"]
 E["2161,transfer"] --> F["Stable groups<br/>Output buffer"]
 G["41,contrast"] --> H["Value targets<br/>Not compaction"]
```

</details>

[Editable source](../diagrams/zero-restoration-practice.mmd).

## Direct Easy 283 and sequential Easy 2460

<details><summary>Hint 1, what is ordered?</summary>

Keep every nonzero occurrence in its original order. The suffix must actually be zero, not unspecified stale storage.

</details>

<details><summary>Hint 2, what can be overwritten?</summary>

The writer never passes the reader. Only consumed destinations or the saved current value are safe. The unread suffix is protected.

</details>

<details><summary>Hint 3, what happens after the scan?</summary>

Plain overwrite needs a zero-fill phase. A zero-gap swap maintains the zero suffix differently. For 2460, finish the sequential adjacency operations before either compaction. On [2,0,2], the answer is [2,2,0], not [4,0,0].

</details>

## Easy 1089, reverse expansion

<details><summary>Hint 1, why not reuse forward compaction?</summary>

A zero emits two cells. The writer can overtake unread input. Output length being fixed does not remove that hazard.

</details>

<details><summary>Hint 2, imagine more output than fits</summary>

Count zeros and work with virtual length n+z. The virtual result is a number, not allocated storage. Its rightmost positions may be discarded.

</details>

<details><summary>Hint 3, protect the unread prefix</summary>

Read backward. Save each current item. Emit once, then again if zero. Write only positions below the real length. The virtual writer is at or to the right of the current reader. A boundary zero may contribute only one retained copy.

</details>

## Medium 2161, stable three-class output

<details><summary>Hint 1, why is sorting wrong?</summary>

Both the less and greater subsequences have their own original order. Numeric sorting changes that order. Arbitrary Dutch-flag swaps can too.

</details>

<details><summary>Hint 2, what storage is permitted?</summary>

The official task does not require constant auxiliary space. A returned output buffer avoids overwriting input needed by later scans.

</details>

<details><summary>Hint 3, append each class in scan order</summary>

Allocate one output array. Append less values in a first scan, equal values in a second, and greater values in a third. Each occurrence is emitted exactly once. Three linear scans remain linear.

</details>

## Hard 41 is a failure boundary, not another compaction exercise

The smallest missing positive depends on set membership among 1..n+1, not original relative order. The existing O(n)/O(1) cyclic placement uses value-derived destinations and guards duplicates. It does not grow a stable kept prefix. A set/sort explanation can build intuition, but official time/space conditions need the placement proof. Read the original solution's own dry run and invariants rather than forcing this row's template onto it.

## Validation scope and revision

All five current official statements, difficulties and Java starters were read. Existing 283/2460/41 files are unchanged. Native 1089 and 2161 are newly authored and exact adapters participate in JUnit. Two full clean Java 17 validations pass 1492 tests in 201 suites across 35 modules, zero failures, errors or skips. Standalone core checks cover 379529 arrays including exact write counts and the complete template. Native 1089 passes 118576 independent official-domain cases; 2161 passes 115506. Local extension cases are labelled separately. No online verdict is claimed.

Before coding, explain the retained order, the full tail contract, the allowed storage, and whether each input can emit more than one output. If any answer changes, the loop proof must change too. Later source rows are not completed by these related problems. [Main note](../notes/07-move-zeroes.md) | [Pattern](../../patterns/read-write-restoration.md) | [Chapter](../README.md) | [Root](../../README.md)
