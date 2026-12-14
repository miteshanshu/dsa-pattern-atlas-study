# Identity cycle ledger, distinguish collision from entry

[Chapter](../README.md) | [Repository](../../README.md)

## Keep node names separate from values

[ReachableCycleDemo](../src/main/java/atlas/twopointers/ReachableCycleDemo.java) creates five distinct nodes, all holding 7. Name them A through E in allocation order. Their links are A-B-C-D-E-C. The cycle entry is C, its prefix has two edges and its loop has three. Labels are for this explanation; the algorithm compares actual references.

The [main note](../notes/16-linked-list-cycle-detection.md) explains the output contract. The [pattern](../patterns/collision-congruence.md) proves why reset works. This page follows real states rather than assuming the first meeting is the entry.

## Detection, one completed round at a time

Initially both references are A. No comparison has established a cycle yet.

Round 1 moves slow to B and fast to C. Both hops are safe. B and C are different objects even though each holds 7.

Round 2 moves slow to C and fast through D to E. They are still different. Slow has reached entry, but the loop condition does not know that.

Round 3 moves slow to D and fast through C to D. This is the first moved equality. Total distances are 3 and 6, a difference of exactly one loop. Returning D as the entry would be wrong.

## Count the loop, then recover the prefix

The checked analyzer starts its length count at one and walks from meeting.next. From D, the sequence E, C, D closes a three-edge loop. A self-loop would close after one edge, not zero.

For reset, fromHead=A and meeting=D. First joint move gives B and E. Second gives C and C, so prefixLength=2 and entry is the original C reference. The returned Shape has cycleLength=3 and distinctReachable=5. This diagnostic pass does not store a full history.

## Actual compiled output

The following text comes from the Java 17 demo, not predicted output from diagram positions.

```text
entry is node 2: true
prefix=2, cycle=3, distinct=5
same payloads, acyclic=true, length=5
all-component longest=3
```

The demo then deliberately changes the caller-owned E.next to null. This is an explicit setup change after analysis, not a write performed by analyze. A second analysis sees five separate nodes ending at null. All values are still 7. The earlier result's entry reference still points to C, but its saved counts are a snapshot of the earlier shape, not live measurements.

## Check a second traversal independently

An identity map visits A at 0, B at 1, C at 2, D at 3 and E at 4. The next state is C, whose recorded position is 2. Thus prefix=2 and period=5-2=3. This route uses extra storage, so it is useful as an independent oracle rather than evidence of constant-space Floyd.

The [core tests](../src/test/java/atlas/twopointers/ReachableCycleTest.java) compare every tail/cycle split through length 100, equal-payload acyclic chains and 100000-node shapes. They save every original next reference before the call. The separate indexed oracle covers arbitrary successor maps and every root, so the expected answer does not come from another copy of Floyd.

## A global graph is a different output request

The final demo line applies [SuccessorCycles](../src/main/java/atlas/twopointers/SuccessorCycles.java) to edges [3,3,4,2,3]. Starting at 0 visits 0,3,2,4 then 3 again. The repeated node has current-walk stamp 2 and the last stamp is 4, so length=4-2+1=3. A later start 1 enters an already finished component; it must not invent a new cycle from that old stamp.

The [Hard solution](../solutions/current-walk-cycle-2360.md) explains this distinction. Running one head-only detector does not inspect disconnected components, and restarting a full Floyd walk at every node can cost quadratic time.

For revision, replace E.next with A and predict mu and lambda. Then replace it with E for a self-loop. Finally set head to null. State the identity-map and Floyd results before running the demo or tests. Neither method needs a special payload value.

![Diagram: identity cycle ledger](../diagrams/identity-cycle-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Initial A / A<br/>not tested as collision"] --> B["Round 1: B / C"]
 B --> C["Round 2: C / E"]
 C --> D["Round 3: D / D<br/>COLLISION, not entry"]
 D --> E["Reset: A / D"]
 E --> F["One move: B / E"]
 F --> G["Two moves: C / C<br/>ENTRY, mu 2, lambda 3"]
```

</details>

[Editable diagram](../diagrams/identity-cycle-ledger.mmd) | [SVG](../diagrams/identity-cycle-ledger.svg)
