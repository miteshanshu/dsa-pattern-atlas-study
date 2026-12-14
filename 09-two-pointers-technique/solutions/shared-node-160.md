# Easy 160, return the shared node object

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

Official reference: https://leetcode.com/problems/intersection-of-two-linked-lists/ . Current official classification is Easy and the statement is free. Each chain has between 1 and 30,000 nodes, payloads are 1 through 100,000, no cycles occur anywhere in the combined structure, and original links must remain intact. The implementation also works for null heads, but that extension is not a claim about the official generator.

## From all pairs to aligned walks

Nested reference scans give a direct O(mn) baseline. An identity set gives expected linear time with linear extra storage. Counting and aligning removes the private length difference with constant state. Pointer switching achieves the same cancellation without measuring it. The returned object is already in the input graph; allocating a replacement cannot satisfy the output contract.

## Complete ordinary Java solution

The judge supplies ListNode. This native file has no project package or helper dependency.

```java
/** The judge supplies ListNode. Inputs are acyclic and remain unchanged. */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}
```

The [compiled adapter](../src/main/java/atlas/twopointers/adapters/shared160/Shared160.java) changes only its package and outer class name. The local [ListNode scaffold](../src/main/java/atlas/twopointers/adapters/shared160/ListNode.java) is separate from the native answer. No validation walk is hidden in this native code: it trusts the official no-cycle promise. The checked core has a different contract.

## Why it stops at the first shared node

Private prefixes cannot contain a shared object. Equal prefixes reach the junction together in one pass. Unequal prefixes send each cursor through its own path, a null-to-other-head jump and the other private prefix. Both then enter the common suffix together. If no suffix exists they instead meet at null. The [pattern proof](../patterns/path-length-cancellation.md) accounts for the extra reset update and explains why no earlier common guard can occur.

## Official examples and tests

The official first shape has private lengths 2 and 3 with a shared suffix of length 3; the second has private lengths 3 and 1 with a suffix of length 2. Both return the first shared object, regardless of repeated payloads before it. The third has disjoint chains of lengths 3 and 2 and returns null. The [practice test](../src/test/java/atlas/twopointers/SharedNodePracticeTest.java) covers those shapes, exhaustive short prefixes/suffixes, seeded full-int values, large disjoint chains and exact link preservation. Values outside the official range are a local robustness extension, not a changed official constraint.

Time is O(m+n) and auxiliary state is O(1). There are no visited maps, allocated output nodes or recursive frames. Native tests compile separately from the adapter. No online accepted verdict is claimed.


## Visual reasoning

![Diagram: Easy 160, return the shared node object](../diagrams/shared-node-160.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Judge supplies two acyclic heads] --> B[a equals b by reference?]
 B -->|yes| C[Return a, including null]
 B -->|no| D[Update a from old a
Update b from old b]
 D --> E[Use next when non-null
Otherwise other original head]
 E --> B
```

</details>
