# Middle positions stay different even when every value is equal

[Chapter](../README.md) | [Repository](../../README.md)

## Six identities, one repeated value

The runnable [demo](../src/main/java/atlas/twopointers/MidpointQueryDemo.java) allocates six different nodes, each with payload 7. It links them in array order and never changes those links during a query. Array indices here name identities for the trace; the production query receives only head, not the array.

Lower starts slow 0/fast 1. Round 1 reaches slow 1/fast 3. Round 2 reaches slow 2/fast 5. Fast has no next, so the answer is node index 2. Upper starts slow 0/fast 0, then 1/2,2/4 and 3/null. It returns the different node index 3, although both answers print value 7.

This is why asserting only the returned value is a weak test. Every possible node here has the same value. The [core tests](../src/test/java/atlas/twopointers/MidpointQueryTest.java) assertSame for the target reference and every original next edge.

## Actual compiled output

The checked trace validates acyclicity first. The following is actual stdout, not a manually invented heap/list state:

```text
LOWER index=2 value=7
[Step[round=0, slowIndex=0, fastIndex=1], Step[round=1, slowIndex=1, fastIndex=3], Step[round=2, slowIndex=2, fastIndex=5]]
UPPER index=3 value=7
[Step[round=0, slowIndex=0, fastIndex=0], Step[round=1, slowIndex=1, fastIndex=2], Step[round=2, slowIndex=2, fastIndex=4], Step[round=3, slowIndex=3, fastIndex=-1]]
empty=null
```

Step.round is the completed round count. slowIndex equals that count. fastIndex is 2r for upper or 2r+1 for lower while fast exists. The displayed -1 denotes null, not a node carrying a negative value. Values are never used to determine progress.

## Odd, empty and suffix cases

For five nodes, lower fast indices 1,3,null give slow 2. Upper fast 0,2,4 gives slow 2. Odd answers therefore agree by identity. For one node, lower starts fast=null while upper starts fast=head; neither enters the loop. Empty input returns null with no trace states. Selecting a suffix as head renumbers positions from that suffix, not from a hidden original owner.

The returned trace list is an immutable snapshot of numeric positions. Its result field still refers to a borrowed node. Later caller mutation of that node's next field does not rewrite the saved Step records, but it can change the suffix reachable from the saved result. No immutable-list claim is made.

## Cost and review

Without diagnostics, [bySpeed](../src/main/java/atlas/twopointers/MidpointQuery.java) uses O(1) auxiliary space. Stored steps use O(n). Both include cycle validation and take O(n) total time, so the checked entry point is not a one-pass-total API. No timing comparison is implied by this ledger.

Explain the two-node case, reproduce the six-node states and identify the extra pass. Then compare [query, deletion and split](../comparisons/middle-query-splice-or-split.md). The same positional answer can be used under different mutation contracts, but that does not make their implementations interchangeable.

![Diagram: middle parity ledger](../diagrams/middle-parity-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["All payloads = 7<br/>indices distinguish objects"] --> B["Choose ONE trace"]
 B --> C["LOWER<br/>(0,1) then (1,3)<br/>then (2,5)<br/>answer index 2"]
 B --> D["OR UPPER<br/>(0,0) then (1,2)<br/>then (2,4), (3,null)<br/>answer index 3"]
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/middle-parity-ledger.mmd) | [SVG](../diagrams/middle-parity-ledger.svg)
