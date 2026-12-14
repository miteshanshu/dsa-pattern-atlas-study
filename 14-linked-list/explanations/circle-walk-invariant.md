[Linked List](../README.md) | [Repository root](../../README.md)

# Why a walk needs a count

## The claim

After every call of the lesson the list is a single circle: the head is a node, every node is reachable from the head, the last node's next reference is the head, and the number of nodes is the size field. A walk that uses the size visits every node once and returns to the head, and no walk can run forever.

## What each call assumes

Insert after assumes only that the node is in the circle. The new node takes the node's next reference and the node takes the new node, so the circle stays closed whatever position was chosen, including the last one.

Remove after assumes the node is in the circle and that the list is not empty. When the list holds a single node, that node is both the node and its own successor, so the call empties the list instead of unlinking a node from itself; that special case is the only one in the lesson.

Rotate assumes the size, because the shift is taken modulo the size. It then walks to the node that becomes the new head and writes the head field once. The links of the circle are not touched at all, which is why the counter shows one write rather than two.

## Why the count is the invariant

A walk over a circle has no natural end, so the size is not a stored convenience but the thing that makes every walk terminate. Every call in the lesson either keeps the size correct or corrects it, and every check in the tests walks the circle and compares the number of steps with the field.

The size is also what makes a rotation well defined. Without it, a shift of five on a circle of three nodes would have to be reduced by walking, and the call would cost a walk it does not need.

## The mistake this row is about

The classic mistake is a walk copied from a singly linked list. `while (node != null)` never ends on a circle, and the program hangs rather than failing, which is the worst kind of error because nothing points at the line that caused it.

The second mistake is forgetting the single node case. A one node circle is a node whose next reference is itself, so a removal that unlinks a successor from a node that has no other successor leaves the node in place and the size wrong. The lesson handles that case explicitly and the tests check it.

## What the invariant does not say

It does not say the circle is short. A walk still costs one step per node, so finding the node before a position is a walk of up to n steps.

It does not say a removed node is empty. Its own next reference still points into the circle, and the page says so rather than clearing fields the row never asked for.

It does not say a circle is better than a straight list. It is better when the work is at the join: a rotation, an append without a tail field, or a turn based removal.

![Diagram: The invariant](../diagrams/circle-walk-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One circle, no end"] --> B["The size ends every walk"] --> C["A single node points at itself"] --> D["A rotation writes the head only"]
```

</details>

## Where it is checked

The list checks itself after every change in the tests: the walk returns to the head in exactly the size steps, the single node case is exercised on its own, and the array reference compares values in order on six families of two hundred random circles. The three practice designs are checked against references that do not use the lesson code.
