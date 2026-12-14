[Linked List](../README.md) | [Repository root](../../README.md)

# Five readings of one circle

## One question, five answers

The question is how a walk ends when there is no end, and this row answers it five ways: a walk that stops by the size, a walk that stops by returning to the start, a rotation that writes only the head, a turn based removal that shrinks the circle, and the array form of the same walk in a circular array of jumps.

## The walk that stops by the size

Size and sum visit exactly as many nodes as the size field says. It is the safest form, because a wrong link makes the walk short or long rather than endless, and the tests compare the count with the field after every change.

## The walk that stops by returning to the start

A walk that remembers the node it started from and stops when it arrives back there needs no size field. It is the form a circle with no bookkeeping can use, and it is the form the array problem of this row takes, where the start is an index and the move is a jump.

## The rotation that writes only the head

Because the circle is already joined, a rotation is a choice of a new head. The walk finds the node size minus k places after the head, and one write finishes it. On a straight list the same rotation has to join the ends, find the new tail and cut, which is two writes and two walks.

## The turn based removal

Removing every k th node keeps the circle closed and shrinks it by one each time, so the same list answers the whole game. The lesson removes the node after the one in hand, which is the same two writes as a removal anywhere else.

## The circular array of jumps

The array problem of this row is the same shape without nodes: every index names the next index, the walk wraps at the ends, and a cycle is a walk that returns to an index it has already seen. It is a circle whose next references are computed instead of stored.

## What the five share

All five end a walk by a count or by a return, and all five are checked against references that do not use the lesson code: an array for the list, an array of pages for the rotation, a map of positions for the cycle, and the arithmetic of part sizes for the split. What separates them is where the circle lives: in the nodes, in the indices, or in the head field alone.

![Diagram: Five readings](../diagrams/circle-walk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Stop by the size"] --> B["Stop at the start node"] --> C["Rotate by moving the head"] --> D["Remove every k th node"] --> E["Jump by computed indices"]
```

</details>

## When to reach for which

Reach for the counted walk when the circle is yours and carries a size. Reach for the return to the start when it does not. Reach for a head only rotation when the question is where the circle begins rather than what it holds. Reach for the shrinking circle when the question is an order of removal, and for the array form when the next node is arithmetic rather than a reference.
