# Find Intersection of Linked Lists

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## Look for a shared object, not a repeated value

Two lists intersect when they reach the same node object. Two different nodes containing 7 do not intersect. Once two finite singly linked lists reach one shared node, every later node is shared because that node has only one next reference. The answer is the first node of that shared suffix, not the first equal payload.

I first separate the object graph from the printed values. Suppose A has private nodes A0 and A1, B has private node B0, and both then reach C0 followed by C1. All five objects can hold 7. The answer is still C0. There is no sorting requirement, numeric comparison or value-based deduplication here.

## Before this lesson

Read [reference identity and cycle detection](16-linked-list-cycle-detection.md), [middle queries](17-find-middle-of-linked-list.md) and [same-direction traversal](../notes/02-same-direction-two-pointers.md). A cursor is a reference variable; assigning a different node to a cursor does not change any next link. Changing node.next would change the input graph.

## Start with the obvious search

For every node of A, scan all nodes of B and compare references. If one is shared, return it. The first matching node in A is the first shared suffix node: the two unique prefixes contain no common object. With lengths m and n, the nested walk costs O(mn) and constant auxiliary state. Our checked version first validates both chains, giving O(m+n+mn) time even when one is empty.

An identity set stores A's node references and scans B until it finds one already present. This takes expected O(m+n) time and O(m+1) storage, with identity hashing assumptions. A normal HashSet happens to use identity for this Node class because it does not override equals, but that is a fragile explanation. The explicit IdentityHashMap-backed set states the intended comparison rule.

## Remove the length mismatch

Count both lengths, advance the longer head by their difference, then move both cursors together. They now have equal remaining distance to null. If the suffix is shared, both enter it at its first node together. Otherwise both reach null together. This is O(m+n) time and constant auxiliary state; no array, set or link reversal is needed.

Pointer switching gets the same alignment without measuring lengths. Start one cursor at each head. At each unequal guard, a non-null cursor moves to next; a null cursor moves to the other original head. Stop when both references are equal. The [dedicated pattern](../patterns/path-length-cancellation.md) proves why the mismatch cancels and why null is a real loop state.

## Runnable Java and contract

[SharedSuffix](../src/main/java/atlas/twopointers/SharedSuffix.java) implements all four approaches. switchChecked validates both chains with Floyd before calling switchTrusted. The trusted method assumes finite null-terminated chains. Every method forbids concurrent link changes; validation cannot make an asynchronously changing graph safe. Neither values nor links are written. The checked methods validate even when both heads are already equal or one is null, so a cyclic input is not silently accepted by a quick return.

The [checked implementation explanation](../explanations/shared-suffix-contract.md) contains the complete compiled core. The [standalone template](../patterns/path-length-cancellation.md) has its own Node and no dependency on this project. Its trust boundary is explicit. Native problem 160 uses the judge's ListNode instead.

## Dry run and exact cost

For A0,A1,C0,C1 and B0,C0,C1, the cursors reach C0 together after six updates. [The actual compiled ledger](../worked-examples/null-jump-ledger.md) shows every guard, including null and the cross-head jump. Let private prefix lengths be a and b, and common suffix length c. If a=b, the loop ends after a updates. If a differs from b, it ends after a+b+c+1 updates with this exact null-state implementation. The extra one is the null-to-head update. This is still O(m+n), since m=a+c and n=b+c. Do not silently turn an asymptotic bound into an exact count.

## Edge cases and mistakes

Two null heads meet immediately. One null head and one finite chain eventually meet at null. Identical heads return that object without moving in trusted mode. Disjoint equal-length lists meet at null after one pass. An unequal disjoint pair needs a reset, and a shared final node is a valid intersection. Negative, repeated and full-int payloads do not change anything.

Comparing values can return a false intersection. Switching on next==null skips the null state and changes termination. Resetting to the same head fails to cancel unequal lengths. Returning a newly allocated equal-valued node violates identity. Reversing a list or temporarily connecting a tail is unnecessary mutation and conflicts with a read-only query. Cycles invalidate the finite-path proof; use [Floyd's entry problem](../solutions/reference-entry-142.md) for that different contract.

## Practice and revision

[Practice hints](../problem-sets/shared-reference-practice.md) lead from Easy 160 to a Medium cycle-boundary contrast. No unrelated Hard exercise is inserted just to fill a label. Local tests and separately compiled native executions do not claim an online accepted verdict.

For revision, explain why shared nodes force a shared suffix, why unequal payloads are irrelevant, why the jump uses the original other head, and why a trace is not constant space. What exact loop update is missing from a+b+c? Why can checked mode reject a cyclic identical-head pair that trusted mode would return immediately? When would length alignment be easier to explain than switching?


## Visual reasoning

![Diagram: Find Intersection of Linked Lists](../diagrams/18-find-intersection-of-linked-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Two finite chains with stable links] --> B[Compare current references]
 B --> C{Same object or both null?}
 C -->|yes| D[Return that reference]
 C -->|no| E[Update both cursors once]
 E --> F[Non-null follows next
Null jumps to other original head]
 F --> B
```

</details>
