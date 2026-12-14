# A ledger for retained output and closed runs

I use the same input for three contracts so the changing output rule stays visible. Original positions are 0..6 and original values are [-3,-3,0,2,2,2,7]. Every range below is half-open. read names the next unread position. write is both the accepted count and the next output slot.

![Diagram: A ledger for retained output and closed runs](../diagrams/run-retention-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["-3,-3,0,2,2,2,7; write=0"] --> B["Run [0,2): reject -3; write=0"]
 B --> C["Run [2,3): retain0; write=1"]
 C --> D["Run [3,6): reject2; write=1"]
 D --> E["Run [6,7): retain7; write=2"]
 E --> F["Answer [0,2): 0,7"]
```

</details>

[Editable source](../diagrams/run-retention-ledger.mmd).

## One copy per run

At read 0, write 0<1, so keep -3 at index 0 and set write 1. read 1 is -3 and values [write -1] is -3, so reject it. read 2 is 0 and the last retained value is -3, so keep 0 at index 1 and set write 2. read 3 is 2, keep it at index 2 and set write 3. read 4 and read 5 are 2, both equal the last retained value, so reject them. read 6 is 7, keep it at index 3 and set write 4. Return 4 with prefix [-3,0,2,7].

A rejection advances read but not write. That is why read -1 is not the general output comparison. The writer's history contains retained values only.

## At most two copies

Accept read 0 and read 1 because write<2. At read 2, compare 0 with output [0]=-3, accept and set write 3. At read 3, compare 2 with output [1]=-3, accept and set write 4. At read 4, compare 2 with output [2]=0, accept and set write 5. At read 5, compare 2 with output [3]=2, reject and leave write 5. At read 6, compare 7 with output [3]=2, accept and set write 6. Return 6 with prefix [-3,-3,0,2,2,7].

The rejected third 2 did not consume another allowance slot. This comparison is based on committed output, not the original run index. With allowance greater than n every value is retained; the short-circuit test prevents a negative indexed access.

## Only original singleton runs

Close start 0/read 2 with length 2 and reject both -3 values. Close start 2/read 3 with length 1 and commit 0 at output 0. Close start 3/read 6 with length 3 and reject all 2 values. Close start 6/read 7 with length 1 and commit 7 at output 1. Return 2 with prefix [0,7].

Immediately before processing the final 7, [0,1) is committed output [0], [1,6) is consumed scratch and [6,7) is still unread. Writing at index 1 after read advances to 7 is safe. Writing arbitrary cells from write onward before discovery would not be safe.

## Why shifting needs a recheck

For [1,1,1,2], size 4/read 1 sees a duplicate. Shift original positions 2 and 3 left, producing a live prefix [1,1,2] and size 3. Keep read 1. That slot now contains the third original 1, which is also a duplicate. Shift again, producing live [1,2], size 2, read 1. Now the value differs, so increment read 2 and finish. If read advanced after the first deletion, an extra 1 would remain.

There are two shifts in the first deletion and one in the second. For n equal values, shifting sums a descending series, while the frontier implementation reads n values without moving the entire suffix. It is the repeated physical movement that creates the quadratic baseline.

## Node identities are another output contract

Name list objects A1(1), A2(1), B(2), C1(3), C2(3). [83](../solutions/keep-one-83.md) returns A1 then B then C1, with those exact retained objects. [82](../solutions/singletons-82.md) returns only B. Equal values do not make objects interchangeable when the implementation promises reuse. Tests therefore check identity, values, order, exact next links and null termination, not only printed numbers.

## Checks to repeat by hand

Try empty input, a final repeated run, a repeated head followed by two singletons and both int extremes. Explain which cells can be overwritten at each boundary. Compare [the complete note](../notes/06-remove-duplicates.md) and [the standalone pattern](../patterns/slow-fast-run-frontiers.md) if the run-closing step still feels implicit. The [practice route](../problem-sets/run-deduplication-practice.md) keeps direct array tasks separate from linked-node and window contrasts.

[Chapter](../README.md) | [Repository](../../README.md)
