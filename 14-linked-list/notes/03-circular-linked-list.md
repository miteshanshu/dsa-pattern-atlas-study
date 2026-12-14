[Linked List](../README.md) | [Repository root](../../README.md)

# Circular Linked List

## The row and what it asks

The row of the PDF is Circular Linked List and its technique is Circular Traversal. A circular list is the chain of the first lesson with its last node pointing back at the head instead of at nothing. There is no end, so there is nothing that ends a walk: a traversal has to stop by counting nodes or by returning to the node it started from.

That single change moves every cost. A walk can no longer test for nothing, an insertion needs no tail field because the node after the last node is the head, a rotation costs one write because the circle is already joined, and the same list serves as the shape of a turn based game where every k th player leaves.

## The node and the head

The lesson node holds a value and a next reference, and the last node's next reference is the head. An empty list has no head at all, and a single node list is a node pointing at itself, which is the case that most of the mistakes in this row come from.

The list keeps the head and the size. The size is not a convenience here: it is the only way a walk knows when to stop, so every call that walks uses it, and the row checks after every change that the walk returns to the head in exactly that many steps.

## The reading calls

Two calls only read. Size walks from the head and stops when it arrives back at the head, counting as it goes. Sum walks the same nodes but stops after the size has been reached, which is the version that cannot spin forever if the links are wrong.

On the circle three, one, four, size answers three in three steps and sum answers eight in three steps. Neither writes anything, and neither can be written with the `while (node != null)` loop of a singly linked list, because no node is ever nothing.

## The changing calls

Three calls write. Insert after a node points the new node at the node after it and then points the node at the new node: two writes, and no tail field to update, because inserting after the last node makes the new node the last one and its next reference is already the head. Remove after a node points that node past its successor: one write, plus one more when the successor was the head, because then the head has to move. Remove after the only node empties the list with one write.

Rotate is the call this row is built around. Because the circle is already joined, turning it is not a rejoin at all: the walk finds the node that becomes the new head, and one write to the head field finishes the job. On the circle three, four, six a rotation by two costs one step and one write, where the same rotation on a straight list costs a walk to the tail, a walk to the new tail, and two writes to cut and rejoin.

## The lesson runs

The circle three, one, four answers size three in three steps, sum eight in three steps, an insert of six after the last node in two writes, a removal after the head in one write, and a rotation by two in one step and one write.

The single node circle seven answers a rotation by five with no step and no write, because the shift is a multiple of the size, and a removal after its only node empties the list in one write.

The empty circle answers sum with zero in no steps and a rotation with nothing at all.

The turn based removal called the Josephus problem is the last run: the circle one to five, every second node removed and counted from the node after the one removed, leaves the nodes in the order two, four, one, five and the survivor three.

![Diagram: The circular list](../diagrams/03-circular-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Last node points back at the head"] --> B["A walk stops by a count"] --> C["No tail field is needed"] --> D["A rotation writes only the head"] --> E["Every k th node leaves"]
```

</details>

## Why a circle is not a straight list

A straight list ends, and its end is what every walk tests. A circle has no end, so the test has to be replaced by a count or by a comparison with the starting node, and a walk written the old way does not fail loudly: it runs forever. That is why the lesson carries a size and why the tests check the count after every change rather than only the values.

What the circle buys is that the last node is the node before the head, in one step, without a tail field. Inserting after the last node, rotating the list and removing every k th node all become short walks and one or two writes.

## What the row does not promise

The lesson does not promise that a circle is always the right shape. A circle cannot be traversed once and left alone, so a question that only needs the values in order is answered by a straight list with less risk.

It does not promise anything about a node that has left the circle. The removed node still points at the node after it, and a caller who kept it can walk from it into a list it is no longer part of.

## Where the numbers come from

Every count on this page is printed by the demo class of the lesson against the three circles. An array reference answers the same changes and agrees with the list on six families of two hundred random circles, and the tests check the same agreement on the circles they build.

## What to read next

- [Why a walk needs a count](../explanations/circle-walk-invariant.md) argues what a circle promises after every change.
- [What the lesson code promises](../explanations/circle-walk-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one circle](../comparisons/circle-walk-forms.md) puts the counted walk, the size field, the rotation and the queue of a turn based game side by side.
- [The ledger of one circle](../worked-examples/circle-walk-ledger.md) follows one circle through every call.
- [The practice route](../problem-sets/circle-walk-practice.md) has three problems that use a circle or count their way around one.
