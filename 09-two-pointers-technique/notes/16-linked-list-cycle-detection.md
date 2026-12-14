# Linked list cycles, follow identity rather than repeated values

[Chapter](../README.md) | [Repository](../../README.md)

## Recognise the shape before choosing pointers

A cycle means following next can return to the same node object. Repeated values are not enough. Five separate nodes can all hold 7 and still end at null. Sorting their values cannot answer a question about their connections.

The useful condition is one stable successor per reachable node. From a chosen head, the walk either ends or reaches a previously visited object. In the second case, everything after that first repeat loops. Call the number of edges from head to entry mu and the loop length lambda. A pure circle has mu=0. A self-loop has lambda=1. These are not exceptional proofs, just small shapes.

Read [same-direction pointers](02-same-direction-two-pointers.md) for the idea of different jobs at different speeds. The earlier [array-cycle reduction](../../04-arrays/notes/10-duplicate-numbers.md) uses indices as states, but its checked value range is a separate requirement. The new linked-node implementation does not depend on payload values. The [comparison](../comparisons/one-successor-or-global-visitation.md) distinguishes a single successor chain from an arbitrary graph.

## Start with recorded identities

The straightforward method stores every visited node reference with its step number. Before following the next link, check whether the current object was already recorded. If it was first seen at step p and has returned at step t, it is the entry, mu=p and lambda=t-p. The first repeated node really is the entry: an earlier repeated node would already have stopped the traversal.

[ReachableCycle.byIdentity](../src/main/java/atlas/twopointers/ReachableCycle.java) uses IdentityHashMap, so identity does not accidentally turn into payload equality. Hash operations have expected constant cost under the identity-hash dispersion assumption. For r distinct reachable nodes the traversal takes expected O(r) time and O(r) auxiliary storage. It is a useful oracle and a clear solution when storing the path matters. The memory cost is the part Floyd removes.

An ordinary HashSet also works for a node class that keeps Object's identity equality. It becomes risky as a reusable template if nodes later gain value-based equals/hashCode. Comparing val fields directly is already wrong, regardless of the collection.

## Why two speeds must meet

Start both references at head. In each valid round, move slow once and fast twice, then compare references. Testing equality before the first move would claim every nonempty acyclic list has a cycle.

The fast-null and fast.next-null checks come before the double hop. If either fails, the reachable chain terminates. When a cycle exists, both references enter it. After d rounds their total distances are d and 2 d. At any meeting inside the loop their distance difference d is a multiple of lambda. For detection, the relative gap changes by one modulo lambda each round, so it cannot keep missing zero. A meeting occurs within O(mu+lambda) rounds, including a positive first round when mu=0.

This is not a claim that physical pointers move around a diagram at constant speed. It is arithmetic on repeated successor applications. The [collision pattern](../patterns/collision-congruence.md) proves reset-to-head separately and includes a complete ordinary template.

## Entry and length are separate outputs

The first collision need not be the entry. In the worked shape, head A leads to B, then a C-D-E-C loop. Slow and fast first meet at D, not C. To find the entry, put one reference back at head, leave the other at the meeting and move both once per round. The first equal node is C after mu rounds.

For length, keep one loop reference fixed and move another around until it returns. Count the first hop, otherwise a self-loop would look length zero. These passes are consecutive tasks after a confirmed collision. They do not mutate links or remove a cycle.

[ReachableCycle.analyze](../src/main/java/atlas/twopointers/ReachableCycle.java) returns a Shape record. A cyclic result contains the original entry reference, prefix length mu and cycle length lambda. An acyclic result has null entry, its full chain length as prefixLength and zero cycleLength. Null head therefore gives zero, zero, null. hasCycle stops at detection; analyze also counts the requested shape. Read the [actual compiled ledger](../worked-examples/identity-cycle-ledger.md) before treating a meeting node as an entry.

## Costs and ownership

Detection is O(n) for an acyclic n-node chain and O(mu+lambda) for a cyclic shape. Counting an acyclic length adds another linear traversal. Counting the loop and recovering the entry add O(lambda) and O(mu), so complete analysis keeps the same linear bound. The tracker uses a fixed number of references and long counters, O(1) auxiliary space. The input nodes are not that auxiliary space. The returned record is constant-size too.

Every next reference and value stays unchanged. The record is shallow: entry is the actual mutable input node, not a cloned list. If the caller later rewires the list, the saved counts do not update. Tests save every original next reference, compare it after analysis, and deliberately change a caller-owned link only after obtaining a result.

## Conditions and failure cases

This proof needs a finite stable reachable chain. Concurrent rewiring is not supported. No algorithm here detects cycles in all components from one head. General directed graphs can have several outgoing edges, so following one selected next edge can miss their cycles. Returning a path also needs storage or a separate output pass, not a claim that constant auxiliary space stores an entire trace.

Changing the speed or starting fast one hop ahead changes the collision congruence. Detection code with another initial phase cannot inherit the usual reset proof without checking it. With both starting together, speed 1 versus 3 still eventually collides, but reset can fail. The pattern gives a concrete counterexample rather than repeating the false claim that such pointers never meet.

Do not mark visited nodes by overwriting a value, nulling links or using a special integer sentinel. Those operations change the question and can destroy data. Do not use recursion to walk an unknown cycle. Do not pass pos to a judge method that takes only head.

## Practice and revision

The [practice route](../problem-sets/cycle-identity-practice.md) moves from Easy 141 detection to Medium 142 entry and Hard 2360 all-component functional graphs. Each has increasing hints and a separate original solution. The Hard extension uses global stamps, not repeated Floyd advertised as total O(n). Later source rows about the middle and intersection remain unfinished.

Explain why equal values do not prove a repeated node. Prove both collision and entry instead of treating them as one claim. Show null, one terminal node, a self-loop, a pure cycle and a long tail. Why can either collision pointer be reset in the standard version? Why does a single global visited flag need a current-walk distinction? These questions are better revision checks than reciting the loop.

![Diagram: 16 linked list cycle detection](../diagrams/16-linked-list-cycle-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A: value 7<br/>head"] --> B["B: value 7<br/>tail"]
 B --> C["C: value 7<br/>ENTRY"]
 C --> D["D: value 7<br/>first collision"]
 D --> E["E: value 7"]
 E -->|same C object| C
```

</details>

[Editable diagram](../diagrams/16-linked-list-cycle-detection.mmd) | [SVG](../diagrams/16-linked-list-cycle-detection.svg)
