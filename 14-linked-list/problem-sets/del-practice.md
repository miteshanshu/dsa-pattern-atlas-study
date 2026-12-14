[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one removal

The three problems on this page each take nodes out of a chain, and each needs one thing the lesson list does not have: a presence table, a prefix sum map, or a gap between two pointers. All three are Medium, and the page says where each fits weakly rather than claiming a clean match.

![Diagram: The practice route](../diagrams/del-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Filter a chain by an array"] --> B["3217: a presence table and a dummy"] --> C["1171: prefix sums and a last map"] --> D["19: two pointers with a gap"] --> E["Each checked against a reference"]
```

</details>

## Medium: 3217, Delete Nodes From Linked List Present in Array

An array of values and the head of a list are given. Every node whose value appears in the array leaves, and the rest keep their order. The values are at most a hundred thousand, so a table indexed by the value answers the question in constant time, and a dummy node in front of the head makes the head like any other node. The walk visits each node once and writes one reference per removal. The official cases answer four, five from one to five with one, two, three removed; three twos from alternating ones and twos with one removed; and the whole list unchanged when the array holds a value that is not in it.

This is the row's remove every match shape with the comparison replaced by a table lookup, which is the closest fit of the three. The page states its method: the result is checked against an array built by filtering the input on the table, on the official examples and on four hundred random lists with random arrays.

## Medium: 1171, Remove Zero Sum Consecutive Nodes from Linked List

Consecutive runs of nodes whose values sum to zero are removed repeatedly until none is left. The lesson list has no shape for this, and the page says so: the removal is one write, but finding what to remove needs prefix sums and a record of the last node at each prefix. Two walks over the chain do it: the first records the last node seen for each prefix sum, the second points each node at the node after its own run. The official cases answer three, one from one, two, minus three, three, one; one, two, four from one, two, three, minus three, four; and one from one, two, three, minus three, minus two.

This fits the row weakly, and the page says why: the technique is prefix sums, and the deletion is the last line. The page states its method: the result is compared with a reference that repeatedly removes the leftmost zero sum run until none is left, on the official examples and on four hundred random lists of values between minus three and three.

## Medium: 19, Remove Nth Node From End of List

The node at a distance from the end is removed, and the follow up asks for one pass. One pass is a gap: one pointer is moved n steps ahead, then both move until the first reaches the last node, and the second is then on the node before the place. A dummy node in front of the head is what makes the case of removing the head ordinary. The official cases answer one, two, three, five from one to five with the second from the end removed; an empty list from a single node with n of one; and one from one, two with n of one.

This is the row's remove at a position shape with the position counted from the end, and it fits well. The page states its method: the result is checked against an array with the same position removed, on the official examples and on four hundred random lists with every valid n.

## What the three do not do

None of them is solved by copying the lesson class. The first needs a table rather than a comparison, the second needs prefix sums and two walks, and the third needs two pointers moving together. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## How to work through them

Start with 3217 and write down why a dummy node is needed before writing any code. Then do 19 and note that the gap is fixed before the walk begins, so the two pointers move together. Leave 1171 last, and before reading the solution ask what a repeated prefix sum means about the nodes between the two occurrences.
