# Practise shared-reference reasoning

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## A relevant route, without forced difficulty labels

Problem references were checked on 27 November 2026. Easy 160 directly practises this source row. Medium 142 is a cycle-boundary contrast, reused unchanged from the earlier cycle lesson. It does not use this pointer-switching loop and does not complete another source row. No unrelated Hard problem is included merely to fill a difficulty slot.

| Level | Problem | Reason |
| --- | --- | --- |
| Easy | [160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | Shared object suffix, unequal prefixes |
| Medium | [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | Identity and no mutation, but cyclic successor contract |

## Easy 160

The judge supplies two acyclic chains and asks for the intersected ListNode, not its value. It constructs the shared suffix from auxiliary input fields, but getIntersectionNode receives only the two heads. Preserve the original structure.

<details><summary>Hint 1: what exactly is equal?</summary>

Draw two different nodes both holding 7. Their values match, their references do not. Mark the shared node once, with two incoming edges.

</details>

<details><summary>Hint 2: what creates the mismatch?</summary>

The shared suffix has the same length from both entry points. Only the private prefixes differ. Length alignment can remove that difference explicitly.

</details>

<details><summary>Hint 3: how can the two walks cancel it?</summary>

After a cursor reaches null, move it to the other original head on the next update. Compare references at the guard, including null. Each cursor then contributes both private prefix lengths before the first shared entry.

</details>

The [original native solution](../solutions/shared-node-160.md) includes complete code and explains exact null-state transitions. Its [adapter tests](../src/test/java/atlas/twopointers/SharedNodePracticeTest.java) check returned identity and unchanged links on exhaustive and seeded shapes. Separate local execution is not an online submission verdict.

## Medium 142, a deliberate boundary contrast

This problem asks for the first cycle entry reachable from one head. It allows cycles, so the finite-chain switching proof does not apply. Use the earlier [cycle-entry explanation and native source](../solutions/reference-entry-142.md), not a forced conversion to two-list intersection.

<details><summary>Hint 1: why is null termination no longer available?</summary>

A cycle can keep a cursor moving forever. First detect an identity collision with different traversal speeds; equal stored values are still irrelevant.

</details>

<details><summary>Hint 2: what changes after collision?</summary>

Reset one cursor to the original head and move both one edge at a time. The earlier cycle proof relates prefix distance to the collision's offset modulo the period.

</details>

<details><summary>Hint 3: what must stay unchanged?</summary>

Do not cut or create a cycle to simplify the input. Return the entry object and check every next link against its original reference after the query.

</details>

Official 1650, Lowest Common Ancestor of a Binary Tree III, has a related parent-path idea, but its fetched official statement and Java starter were not accessible. It is not used as a verified implementation here. Array-value intersection and minimum index-sum problems also ask different questions. Recognition should narrow the contract, not match a word in the title.


## Visual reasoning

![Diagram: Practise shared-reference reasoning](../diagrams/shared-reference-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose the actual contract]
 B[Easy 160
Finite shared suffix]
 C[Medium 142 contrast
Cycle entry from one head]
 A -. finite paths .-> B
 A -. possible cycle .-> C
 B --> D[Switch or align
Compare identity]
 C --> E[Floyd detection then entry
Not suffix switching]
```

</details>
