# Partition boundaries and stable slots

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/31-rearrange-by-sign-parity.md) | [Root](../README.md)

## Inward parity trace

The unknown interval is half-open. A right value in this table is a boundary, not an element already read.

| Before L/R | Action | Array | After L/R |
| --- | --- | --- | --- |
| 0/4 | 3 is odd, shrink right and swap 0/3 | 4, 1, 2, 3 | 0/3 |
| 0/3 | 4 is even, grow prefix | 4, 1, 2, 3 | 1/3 |
| 1/3 | 1 is odd, shrink right and swap 1/2 | 4, 2, 1, 3 | 1/2 |
| 1/2 | 2 is even, grow prefix | 4, 2, 1, 3 | 2/2 |

Return 2. There are two evens and two odds, with every original occurrence retained. Even order changed, so no stability promise is made.

## Why an incoming value stays unknown

A buggy loop that increments left after each odd swap can stop with an odd value in its claimed even prefix. For `[1,2,3]`, swapping index 0 with 2 gives `[3,2,1]`. If left advances to 1, it skips the incoming 3. It can then advance over 2, meet right 2 and return 2, falsely declaring both 3 and 2 even. The correct loop inspects 3 again and moves it to the odd suffix. An all-odd array is another short counterexample. The problem is not the swap; it is the unjustified claim that the incoming item was settled.

![Diagram: partition-recheck-and-slots](diagrams/partition-recheck-and-slots.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Buggy skip on 1, 2, 3<br/>Swap first and last: 3, 2, 1"] --> B["Wrongly advance left past incoming 3<br/>Then advance over even 2"]
 B --> C["Boundaries meet at 2<br/>Claimed even prefix is 3, 2: invalid"]
 C --> D["Correct loop rechecks incoming 3<br/>Swaps again; only 2 enters even prefix"]
 D --> E["Alternation is another contract<br/>Positive slots 0,2,4; negative slots 1,3,5"]
```

</details>

[Editable source](diagrams/partition-recheck-and-slots.mmd).

## Scan/write sign trace

For `[1,-1,2,-2]`, write starts 0 and read grows from 0.

| read | value seen | action | write | Array |
| --- | --- | --- | --- | --- |
| 0 | 1 | Extend false middle | 0 | 1,-1, 2,-2 |
| 1 | -1 | Swap | 1 | -1, 1, 2,-2 |
| 2 | 2 | Extend false middle | 1 | -1, 1, 2,-2 |
| 3 | -2 | Swap | 2 | -1,-2, 2, 1 |

The negative sequence is still -1,-2. The nonnegative sequence changed from 1, 2 to 2, 1. This one-sided order behavior is not a stable partition.

## Stable parity trace

For `[3,1,2,4]`, the count pass finds two evens. EvenWrite 0 and oddWrite 2 start disjoint output regions. Read 3 into slot 2, read 1 into slot 3, read 2 into slot 0 and read 4 into slot 1. Final output `[2,4,3,1]` preserves both subsequences. No input slot is overwritten.

## Stable alternation trace

For `[3,1,-2,-5,2,-4]`, validation finds length 6, three positives, three negatives and no zero.

| Value | Pos seen | Neg seen | Slot |
| --- | --- | --- | --- |
| 3 | 0 | 0 | 0 |
| 1 | 1 | 0 | 2 |
| -2 | 2 | 0 | 1 |
| -5 | 2 | 1 | 3 |
| 2 | 2 | 2 | 4 |
| -4 | 3 | 2 | 5 |

The result is `[3,-2,1,-5,2,-4]`. Each count advances only for its own category. This is destination placement, not contiguous partitioning. On `[1,2,-1,-2]`, a negative-first partition could give `[-1,-2,1,2]`, which does not alternate. On `[1,1,1,-1]`, positive-first complete alternation is impossible without changing or omitting values. The reusable helper rejects it before allocating the output rather than dropping leftovers.

## Check the result, not one sample arrangement

For arbitrary parity output, check the boundary categories and compare sorted copies as multisets. For stable parity, also compare each output group's sequence with an independently filtered input sequence. For alternation, compare positive and negative input queues against even and odd output positions. Check that copies do not alias input. The [JUnit suite](../04-arrays/src/test/java/atlas/arrays/BinaryPartitionsTest.java) uses these separate oracles; the [comparison](../comparisons/partition-stability-vs-alternation.md) explains when each is required.
