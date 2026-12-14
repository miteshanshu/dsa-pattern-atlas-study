# Same result, three different write ledgers

## Fix the cost before comparing methods

For [0,7,7,7,7], the required output is [7,7,7,7,0]. This is a sequence of primitive int values. We count executed assignments to array slots in [ZeroRestoration](../src/main/java/atlas/twopointers/ZeroRestoration.java), including a self-copy when the implementation performs it. We do not count scalar temporaries, comparisons, reads, allocations or time. All methods still inspect every input item.

## Plain copy then fill

Start write 0. read 0 sees zero and writes nothing. read 1 sees 7 and writes slot 0; write becomes 1. read 2 writes 7 at 1, read 3 writes 7 at 2, read 4 writes 7 at 3. There are four assignments even though three destinations already held 7. After read reaches 5, write is 4. Fill slot 4 with zero. Total 5. The processed stale gap is not promised zero before this fill.

## Zero-gap swaps

At read 1, move 7 to 0 and zero 1, producing [7,0,7,7,7]. At read 2, move 7 to 1 and zero 2. Then move 7 to 2 and zero 3, then 7 to 3 and zero 4. Final [7,7,7,7,0], eight assignments. Each step is correct and the gap remains zero. But slots 1..3 are temporarily changed and later restored. A self-swap guard does not prevent those extra writes.

## Changed slots only

At read 1, slot 0 differs from 7, so assign 7. At read 2, the next destination 1 already contains 7, so skip the assignment and advance the writer. The same happens at destinations 2 and 3. After the scan, slot 4 differs from zero, so assign zero. Total 2. Skipping an equal-value write is safe because the output contract compares primitive values, not which identical 7 object moved.

![Diagram: Same result, three different write ledgers](../diagrams/zero-restoration-write-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["Plain copy/fill"] --> B["5 writes"]
 C["Zero-gap swaps"] --> D["8 writes"]
 E["Changed slots"] --> F["2 writes<br/>Indices 0 and 4"]
```

</details>

[Editable source](../diagrams/zero-restoration-write-ledger.mmd).

## The lower bound and its limits

There are exactly two indices where original and required arrays differ:0 and 4. No correct final output can avoid changing those two cells. The guarded overwrite touches each destination at most once and only when different, so it reaches 2. This proves minimum array assignments, not minimum comparisons, reads, CPU instructions or elapsed time. A loop with extra guards can take more work in another metric. There is no measured benchmark claim here.

A tutorial claim that guarded swaps never do worse than plain copy/fill is false on this very input:8 exceeds 5. Zero-heavy input [0,0,0,7] reverses that comparison: swap 2, plain 4, changed 2. An already-compacted input [7,7,0,0] costs 0 guarded writes versus 4 plain assignments. A second call to changed-slots-only also costs 0 assignments, but still scans every cell.

## Revision

For a length-n array, plain copy/fill always assigns n slots. Let d be the number of nonzeros with at least one earlier zero. Guarded zero-gap swaps assign 2d slots, counting repeated writes. Guarded overwrite assigns exactly the number of original/result mismatches. Adjacent shifts assign the sum of gap-length-plus-one over displaced nonzeros. Work counters use long because a quadratic count can exceed int even though array indices cannot.

Predict all four counts on [0,1,0,1] before running the demo: plain 4, swaps 4, changed 2, shifts 5. Read the [main proof](../notes/07-move-zeroes.md) and [pattern](../../patterns/read-write-restoration.md). [Chapter](../README.md) | [Root](../../README.md)
