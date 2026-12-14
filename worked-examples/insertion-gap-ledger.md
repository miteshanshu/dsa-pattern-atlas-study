# Insertion Passes and the Logical Gap

The input is [4a, 2b, 3c, 2d]. Labels identify occurrences, not additional comparison keys. I compare only their numbers. [Insertion Sort](../07-sorting-algorithms/notes/03-insertion-sort.md) consumes the prefix, while [shifting](../patterns/saved-key-shifting.md) opens each insertion place.

[Repository](../README.md) · [Sorting chapter](../07-sorting-algorithms/README.md) · [Sorted prefix](../patterns/incremental-sorted-prefix.md) · [Comparison](../comparisons/insertion-search-versus-movement.md)

## First insertion

At i=1 the consumed prefix is [4a]. Save 2b from index 1. Compare 4>2, which succeeds. Copy 4a from 0 to 1, so the logical array is [HOLE, 4a, 3c, 2d] with 2b saved. The physical stale value at 0 is still 4, but it does not represent a second live occurrence. hole=0 ends the loop without another key comparison. Place 2b at 0. After this pass, the raw array is [2b, 4a, 3c, 2d]. Work is 1 comparison, 1 shift and 2 writes.

## Second insertion

At i=2 the prefix is [2b, 4a]. Save 3c. Compare 4>3, copy 4a from 1 to 2 and move hole to 1. Compare 2>3, which fails. Put 3c at 1. Result [2b, 3c, 4a, 2d]. Work is 2 comparisons, 1 shift and 2 writes. There is no reason to move 2b, because every earlier prefix key is no larger than it.

## Third insertion, with an equal predecessor

At i=3 save 2d. Compare 4>2, shift 4a to 3. Compare 3>2, shift 3c to 2. Compare 2>2, which fails. Leave 2b where it is and place 2d at 1. Result [2b, 2d, 3c, 4a]. Work is 3 comparisons, 2 shifts and 3 writes. The two equal identities remain in original order.

![Diagram: insertion reasoning](../diagrams/insertion-gap-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4a, 2b, 3c, 2d"] --> B["Pass 1: key 2b<br/>shift 4a once<br/>2b, 4a, 3c, 2d"]
 B --> C["Pass 2: key 3c<br/>shift 4a once<br/>2b, 3c, 4a, 2d"]
 C --> D["Pass 3: key 2d<br/>shift 4a and 3c<br/>2b, 2d, 3c, 4a"]
 D --> E["4 strict inversions<br/>4 shifts, 7 array writes<br/>6 key comparisons"]
```

</details>

## Check every snapshot

The immutable pass trace contains the next input index, saved numeric key, insertion index, pass comparisons, pass shifts and detached before/after lists. These snapshots are real copies. Mutating the caller's array after tracing does not change them. Attempts to change the lists fail rather than changing a past state.

| Pass | Key | Place | Comparisons | Shifts | Array after |
| --- | --- | --- | --- | --- | --- |
|1|2|0|1|1|[2, 4, 3, 2]|
|2|3|1|2|1|[2, 3, 4, 2]|
|3|2|1|3|2|[2, 2, 3, 4]|

The original strict inversions are (4a, 2b), (4a, 3c), (4a, 2d), (3c, 2d). There are four, matching four shifts. Equal pair (2b, 2d) is not counted. Three keys moved, so writes=I+M=4+3=7. Six comparisons are four successful greater tests plus two failed greater tests. The first pass reaches index 0 and has no final key comparison.

## Replay independently

For each pass, sort a copy of the original consumed prefix with an independent oracle. It must match the corresponding result prefix and have the same occurrences. The untouched original suffix must remain unchanged. The tests also locate the first prefix value strictly greater than key, compare that index to the trace insertion index, and replay the overlapping range move. This checks more than sorting the final array.

The [runnable demo](../07-sorting-algorithms/src/main/java/atlas/sorting/PrefixInsertionDemo.java) prints the numeric trace. The [JUnit file](../07-sorting-algorithms/src/test/java/atlas/sorting/PrefixInsertionTest.java) checks 500 seeded pass ledgers as well as exhaustive values and tagged references. It tests trace size 64 and rejects 65 before mutation. Those are debugger limits, not ordinary sorter input limits.

## Use this example to catch wrong reasoning

If I forget to save 2d, the first shift destroys it. If I use greater-or-equal, the last 2 crosses 2b and stability fails. If I count the stale hole slot as another live key, I incorrectly claim occurrence duplication. If I count 7 writes as 4 swaps, I confuse different operations. If I call [2b, 3c, 4a] globally final after pass 2, the next pass disproves me.

A zero-shift pass only certifies the consumed key. For [1, 2, 0], inserting 2 makes no change; inserting 0 still shifts twice. A binary search can find the same stable insertion position in a different number of comparisons. It must produce the same boundary and movement, but it need not reproduce the linear trace's comparison schedule.

Snapshots cost O(n) each, so all pass snapshots cost O(n^2) space and copying. Ordinary sorting keeps only the key, hole and counters. The trace is useful because I can inspect it, not because that output is asymptotically free. For revision, cover the result column and derive every gap, comparison and copy before reading it again.
