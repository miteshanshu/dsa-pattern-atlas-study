# Returning a middle, removing it and splitting after it are different contracts

[Chapter](../README.md) | [Repository](../../README.md)

## Same positional primitive, different effects

All three tasks follow forward references and use an explicit even-length convention. Their outputs and ownership differ. A read-only query returns one existing node. Deletion changes one predecessor link and may return null when the only node is removed. Splitting cuts a next edge so recursive calls receive independent finite chains.

The [checked core](../src/main/java/atlas/twopointers/MidpointQuery.java) returns either lower or upper without payload/link writes. Null is allowed and cycles are rejected. Its result is borrowed; it does not allocate a replacement suffix. The [876 native](../solutions/middle-position-876.md) trusts the nonempty official list and returns upper.

## Deletion needs the predecessor

[2095](../solutions/middle-splice-2095.md) removes floor(n/2), which is upper for even lengths. Keep before one step behind slow. At loop exit, before.next is the node to remove. A singleton has no predecessor, so return null before that splice. The new native also clears the removed node's next edge. All surviving node identities and values remain the same.

Returning only the middle reference does not let a singly linked list move backward to its predecessor. Copying a next node's value is not the same deletion contract and fails at the tail. Use actual references and state which aliases may observe the splice. Mutation requires exclusive access during the operation.

## Recursive split needs progress

[148](../solutions/middle-split-148.md) uses lower, saves lower.next and then clears it. For n>=2, left length ceil(n/2) and right floor(n/2) are both at least 1 and strictly less than n. Odd left can be longer by one. On two nodes, lower is first and each part has one node. Using upper and cutting after it leaves the entire two-node chain on the left, so recursion fails to shrink.

Stable iterative merge chooses left on equal values. Payloads stay unchanged while links are rearranged. Recursive top-down split/merge takes O(n log n) time and O(log n) call-stack space. It does not satisfy the official constant-extra-memory follow-up. Bottom-up merge sorting is a different implementation, not secretly provided by this recursion.

## Counting versus double speed

Count-then-walk is O(n) time/O(1) space and easy to prove. Double speed removes explicit length counting from the positional kernel, not an asymptotic factor. Our checked core adds cycle validation. Trace output adds O(n) storage. Neither method computes a numeric median, and neither promises correct progress when another thread changes links.

## Choose from the contract

Ask whether the caller wants a node or a changed chain. Ask which even node is wanted and whether empty input is allowed. For a split, prove both parts shrink. For deletion, track the predecessor and handle its absence. For a pure query, no temporary reversal is justified. For cycles, use [09.16](../notes/16-linked-list-cycle-detection.md) rather than waiting for a null that never arrives. The [practice route](../problem-sets/middle-position-practice.md) keeps these effects separate; later source rows stay unfinished.

![Diagram: middle query splice or split](../diagrams/middle-query-splice-or-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose ONE operation"] --> B["Query<br/>return borrowed node<br/>write no links"]
 A --> C["OR delete upper<br/>save predecessor<br/>splice and detach"]
 A --> D["OR split after lower<br/>save right head<br/>cut edge, prove shrink"]
 B ~~~ C
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/middle-query-splice-or-split.mmd) | [SVG](../diagrams/middle-query-splice-or-split.svg)
