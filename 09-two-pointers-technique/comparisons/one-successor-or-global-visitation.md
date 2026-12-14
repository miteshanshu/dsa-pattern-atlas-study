# Choose between one successor walk and global visitation

[Chapter](../README.md) | [Repository](../../README.md)

## Start with the requested output

A linked-list cycle problem asks about references reachable from one head. A longest-cycle graph problem asks about every component. Both can have one outgoing edge per node, but the starting scope and output are different. The [main lesson](../notes/16-linked-list-cycle-detection.md) handles one stable chain. The [Hard extension](../solutions/current-walk-cycle-2360.md) needs global state.

## Visited identities for one head

Store each node reference and its first distance. The first repeated reference is exactly the entry. Its two positions give the period. Null means termination. This is straightforward to trace, can preserve the whole visited path if needed, and does not depend on sorted values. Expected O(r) time and O(r) storage follow from hash assumptions and r reachable nodes.

Use identity semantics when nodes may define value equality. A set of integer payloads answers a different question. The checked [identity baseline](../src/main/java/atlas/twopointers/ReachableCycle.java) makes this choice explicit. An ordinary identity-preserving node class also works in a HashSet, but that assumption belongs in its contract.

## Floyd for one finite stable successor chain

Two references and a reset recover the entry without recording all visited nodes. O(mu+lambda) time and O(1) extra storage are its main benefit. Detection alone stops at the first moved collision. Shape analysis also counts lengths. It does not output the complete route for free.

Prefer the [Floyd template](../patterns/collision-congruence.md) when memory matters and only the cycle shape is needed. Use stored identities when you need diagnostic history or the path is already being recorded. Neither method supports arbitrary concurrent link changes. No wall-clock benchmark in this repository establishes that one is always faster.

## Global traversal stamps for all components

For an indexed out-degree-at-most-one graph, stamp each node only on its first global visit. Save the start stamp of each fresh walk. A repeated node closes a new cycle only if its stamp belongs to that current walk. Entering a prior walk means this path merges into already examined structure.

The outer loop may start n times, but the inner loop stamps each node at most once across the entire run. The [checked graph implementation](../src/main/java/atlas/twopointers/SuccessorCycles.java) therefore takes O(n) time and O(n) auxiliary storage. Its full validation pass also takes O(n). A baseline that clears fresh path positions for every start takes O(n²) worst-case time and O(n) peak extra storage. A long chain shows why.

This extra memory is not an accidental loss of Floyd's guarantee. It buys global reuse across starts. Repeated head-only Floyd walks can revisit the same long tail many times, so merely putting an O(n) routine in an n-start loop is not linear total work.

## More than one outgoing edge changes the proof

A general directed graph may branch. Following one selected successor can miss a cycle on another edge. DFS colors or another graph algorithm needs its own edge and active-path invariant. An undirected graph has different parent-edge handling again. None of those are completed just because this lesson mentions them.

An immutable index array with constrained values can encode a successor function, as in the earlier [duplicate-number implementation](../../04-arrays/src/main/java/atlas/arrays/CycleDuplicate.java). It checks its own input domain before indirect indexing. A random integer array has no such guarantee. The linked-list algorithm uses objects, not array bounds, but still assumes stable finite links.

## Other variants and failure conditions

Brent's algorithm holds a reference still for blocks of doubling size. It uses a different invariant and can obtain the period during detection. This unit does not implement or benchmark it. Faster pointer speeds are also not automatically better: they change the collision congruence and can invalidate a familiar reset phase.

Destructive marking can detect revisits by altering nodes, but it violates a no-mutation contract and requires a reliable restoration plan. Value sentinels can collide with legal data. Recursion on a cycle does not terminate merely because the list is conceptually small.

## Decision check

For [141](../solutions/reference-cycle-141.md), return a boolean from one head, so Floyd detection is enough. For [142](../solutions/reference-entry-142.md), return the exact entry reference, so add the proven reset. For [2360](../solutions/current-walk-cycle-2360.md), consider every component and compare cycle lengths, so use global stamps. Later middle/intersection source rows remain separate work.

Before choosing, answer what a state is, whether successor is unique, whether it can terminate, whether all components matter, whether links may change and what output must be retained. The [practice route](../problem-sets/cycle-identity-practice.md) asks these questions before revealing solutions.

![Diagram: one successor or global visitation](../diagrams/one-successor-or-global-visitation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose ONE<br/>contract"] --> B["One head, shape only<br/>Floyd and reset<br/>constant extra space"]
 A --> C["OR one head, path history<br/>record identities<br/>linear extra space"]
 A --> D["OR all components<br/>outdegree at most one<br/>global stamps"]
 A --> E["OR branching graph<br/>different invariant<br/>one next is insufficient"]
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

[Editable diagram](../diagrams/one-successor-or-global-visitation.mmd) | [SVG](../diagrams/one-successor-or-global-visitation.svg)
