# Two frontiers expose every exact start

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Recognition and maintained state

Use two maps if I need per-right exact contributions in one forward traversal. The wide map describes [leftK, right+1), with at most K distinct values. The narrow map describes [leftFewer, right+1), with at most K-1. Add each incoming value to both. Repair each independently, erasing zero keys. The [core scan](../src/main/java/atlas/window/ExactDistinctWindow.java) records only settled boundaries.

## Why the boundaries are minimal

A start is discarded only when its current window contains too many types. Extending right cannot remove those types. A start discarded on an earlier read remains invalid for every later right. Once repair stops, the current left is valid, and every earlier start is invalid. This historical argument is needed in addition to checking the current map size.

## Derive the band

The wide valid starts are [leftK, right+1). The narrow valid starts are [leftFewer, right+1). The second is a subset of the first, so leftK is no greater than leftFewer. Exactly K starts are [leftK, leftFewer). Its width is leftFewer-leftK. It is a count of starts, not necessarily the number of distinct values or the current window length.

At right 3 of [1, 2, 1, 2], K 2, leftK is 0 and leftFewer is 3. The three valid starts are 0, 1, 2. At right 4 after appending 3, leftK becomes 3 and leftFewer 4. Old starts do not come back. The [ledger](../worked-examples/exact-distinct-ledger.md) traces all five reads.

## K zero and trace semantics

There is no nonempty exactly-zero-distinct range. The core returns zero and represents the empty band at every read as [right+1, right+1). It does not try to repair an impossible negative-support map. A trace cap limits retained events but not the input traversal. Trace input is copied first, then returned events are immutable. There is no promise about callers mutating the array during that copy.

## Cost, failures and alternatives

Each of three indices, right and two left boundaries, advances at most n times. Two maps give expected O(n) time and O(min(n, K+1)) auxiliary space for positive K. Trace copying and output cost are separate. Sharing one map between the thresholds destroys the state. A one-expiry-per-read variant does not generally settle a valid suffix. Compare [two-pass and direct-prefix choices](../comparisons/exact-distinct-counting-choices.md). To revise, explain every exact start at a repeated-value read and why the band can be empty.

## Visual explanation

![Diagram: Two frontiers expose every exact start](../diagrams/exact-distinct-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one token"] --> B["Add to wide map"]
 A --> C["Add to narrow map"]
 B --> D["Repair support to K"]
 C --> E["Repair support to K-1"]
 D --> F["leftK"]
 E --> G["leftFewer"]
 F --> H["Qualifying starts: leftK inclusive"]
 G --> I["Stop before leftFewer"]
 H --> J["Contribution = leftFewer - leftK"]
 I --> J
```

</details>
