# Practise the middle convention before changing links

[Chapter](../README.md) | [Repository](../../README.md)

## Preparation and verified scope

Read [the main note](../notes/17-find-middle-of-linked-list.md), [the speed-offset pattern](../patterns/parity-anchored-middle.md) and [the contract comparison](../comparisons/middle-query-splice-or-split.md). Official statements, all examples, constraints, difficulty and ordinary Java starters were read on 27 November 2026. These are original local implementations, not personal solve history or online accepted verdicts.

## Easy, 876 Middle of the Linked List

[Official problem](https://leetcode.com/problems/middle-of-the-linked-list/). Return the middle node; even length selects the second. There are 1..100 nodes, with values 1..100. Return the actual node, whose suffix is displayed in examples. This is slow-fast midpoint selection with no required mutation.

<details><summary>Hint 1: What does even mean?</summary>

For six nodes, the required zero-based index is 3, not 2. Repeated values do not change the target identity.

</details>

<details><summary>Hint 2: Anchor both pointers</summary>

Start both at head. Slow takes one edge and fast two while fast and fast.next exist.

</details>

<details><summary>Hint 3: Prove the stopping state</summary>

For 2m nodes fast becomes null after m rounds. For 2m+1 it stops on the tail after m rounds. Read [the full solution](../solutions/middle-position-876.md).

</details>

## Medium, 2095 Delete the Middle Node of a Linked List

[Official problem](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/). Remove zero-based index floor(n/2). There are 1..100000 nodes and values 1..100000. This needs the upper-middle convention plus a predecessor and mutation.

<details><summary>Hint 1: A query alone is not enough</summary>

A singly linked list cannot move backward from the answer. Keep a reference immediately before slow.

</details>

<details><summary>Hint 2: Separate one node</summary>

A singleton becomes empty. On larger lists the loop makes the predecessor nonnull before the splice.

</details>

<details><summary>Hint 3: Preserve survivors</summary>

Set before.next to middle.next, then detach the removed node without changing any payload. Read [the original solution](../solutions/middle-splice-2095.md).

</details>

## Medium, 148 Sort List

[Official problem](https://leetcode.com/problems/sort-list/). Sort ascending, with 0..50000 nodes and values -100000..100000. The follow-up asks O(n log n) time and O(1) extra memory. Our top-down application uses a midpoint split and O(log n) stack, so it does not meet that space follow-up. It is still a relevant example of why the lower convention matters.

<details><summary>Hint 1: Check the smallest split</summary>

For two nodes, the split must create two one-node chains. Cutting after upper would fail to shrink the left call.

</details>

<details><summary>Hint 2: Save before cutting</summary>

Find lower with fast one node ahead, save its next as right, then set lower.next=null. Now sort independent halves.

</details>

<details><summary>Hint 3: Keep stability and stack cost honest</summary>

Merge with left winning equal values. Recursion depth is logarithmic, not constant space. Read [the full solution](../solutions/middle-split-148.md).

</details>

## Why no forced Hard label

[25 Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) was checked as a Hard candidate, but fixed-k block boundaries do not practise this half-speed midpoint. It is not selected or implemented in this unit. The relevant set is one Easy and two Medium problems. No direct Hard midpoint exercise is established here; an unrelated problem or false difficulty would weaken the route.

## Review

For each selected problem, state node versus chain output, parity convention, mutation, null handling, time and peak auxiliary storage. Trace official examples, two nodes, duplicates and odd lengths. Local tests include reference-identity assertions and preserve payloads. Later intersection and sorting source rows are not completed by these practice links.

![Diagram: middle position practice](../diagrams/middle-position-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose ONE practice contract"] --> B["Easy 876<br/>return upper<br/>no link writes"]
 A --> C["OR Medium 2095<br/>delete upper<br/>need predecessor"]
 A --> D["OR Medium 148<br/>split after lower<br/>recursive sort uses stack"]
 B ~~~ C
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/middle-position-practice.mmd) | [SVG](../diagrams/middle-position-practice.svg)
