# Cycle practice, identity first and scope second

[Chapter](../README.md) | [Repository](../../README.md)

## Prerequisites and route

Read [node-cycle detection](../notes/16-linked-list-cycle-detection.md), the [collision proof](../patterns/collision-congruence.md) and [scope comparison](../comparisons/one-successor-or-global-visitation.md). The current official statements, examples, constraints, difficulties and ordinary Java starters are saved with this review. Local tests are not online accepted verdicts.

## Easy: 141 Linked List Cycle

[Official problem](https://leetcode.com/problems/linked-list-cycle/). Return whether the chain from head revisits a node. The list has 0 through 10000 nodes; payloads range from-100000 through 100000. pos describes how a test list is connected and is not an input parameter. The constant-memory follow-up fits Floyd detection. [Separate solution](../solutions/reference-cycle-141.md).

<details><summary>Hint 1, identify the repeated thing</summary>

Two nodes may hold the same value. A cycle repeats a node reference. Start with a set of visited identities, not a set of values.

</details>
<details><summary>Hint 2, remove the stored path</summary>

Move one reference once and another twice. A terminating chain makes the fast double hop impossible. Guard both fast and fast.next before moving.

</details>
<details><summary>Hint 3, justify the comparison position</summary>

Compare references after moving. In a loop, relative offset changes by one modulo its length, so it reaches zero. Initial equality at head is not evidence of a cycle.

</details>

## Medium: 142 Linked List Cycle II

[Official problem](https://leetcode.com/problems/linked-list-cycle-ii/). Return the original entry node or null without modifying the list. Node counts and value bounds match 141. The first collision may be elsewhere in the loop. [Separate solution](../solutions/reference-entry-142.md).

<details><summary>Hint 1, collision is not the requested output</summary>

On A-B-C-D-E-C, the first standard moved collision is D. The entry is C. Keep these roles separate.

</details>
<details><summary>Hint 2, keep total distances</summary>

After d rounds, distances are d and 2 d. At collision their difference is divisible by lambda. Do not assume slow made no full loops.

</details>
<details><summary>Hint 3, recover the head anchor</summary>

The collision offset is(d-mu) modulo lambda. Another mu hops brings it to entry. Reset one reference to head and move both once until equal.

</details>

## Hard: 2360 Longest Cycle in a Graph

[Official problem](https://leetcode.com/problems/longest-cycle-in-a-graph/). Nodes have at most one outgoing edge. edges[i]=-1 means no successor. n is 2 through 100000, other values are valid indices and official inputs exclude self-loops. Return the largest cycle length across every component, or-1. This extends the one-successor idea but needs global reuse, not just one Floyd walk. [Separate solution](../solutions/current-walk-cycle-2360.md).

<details><summary>Hint 1, question the starting scope</summary>

One root may miss a disconnected cycle. Restarting a full walk from every node can repeatedly scan a long chain. Keep global first-visit state.

</details>
<details><summary>Hint 2, distinguish old visits</summary>

A walk can merge into an earlier completed component without creating a new cycle. Save the first possible stamp of the current walk and compare the repeated node's stamp with it.

</details>
<details><summary>Hint 3, count only a current-walk loop</summary>

Assign increasing timestamps to globally unseen nodes. If the final node belongs to this walk, subtract its timestamp from the last one and add 1. Every node is stamped once, which pays for the nested loops.

</details>

## Independent revision checks

The [core tests](../src/test/java/atlas/twopointers/ReachableCycleTest.java) include every tail/loop split through 100, long tails, self-loops, null and acyclic chains with equal payloads. The [practice tests](../src/test/java/atlas/twopointers/SuccessorCyclePracticeTest.java) use current official examples, exhaustive partial successor maps and long iterative paths. Separate native executions use their own reference/position oracles.

Explain why returning a value is insufficient for 142. Show why revisiting any globally marked node is not enough for 2360. Prove the total timestamp count stays at most n even with many components. Finally explain why this work does not finish later source rows about middle nodes or intersections.

![Diagram: cycle identity practice](../diagrams/cycle-identity-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the requested scope and output"] -->|141| B["One head<br/>boolean cycle<br/>moved reference collision"]
 A -->|142| C["One head<br/>original entry reference<br/>collision then head reset"]
 A -->|2360| D["Every component<br/>maximum cycle length<br/>global current-walk stamps"]
 B ~~~ C
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/cycle-identity-practice.mmd) | [SVG](../diagrams/cycle-identity-practice.svg)
