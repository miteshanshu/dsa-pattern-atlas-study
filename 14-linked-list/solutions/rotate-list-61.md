[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 61. Rotate List

Medium. A list is rotated to the right by k places, so the last k nodes move to the front in their own order. The official limits are up to five hundred nodes, values from minus a hundred to a hundred, and a shift up to two billion.

## The examples

- The list one, two, three, four, five rotated by two answers four, five, one, two, three.
- The list zero, one, two rotated by four answers two, zero, one.

## The solution

The length is counted first, because a shift of two billion is a shift of two billion modulo the length. When that reduced shift is zero the list is already the answer.

Otherwise the last node's next reference is pointed at the head, which makes the list a circle in one write, and the walk moves to the node that becomes the new tail. The new head is the node after it, and the new tail's next reference is set to nothing, which cuts the circle at exactly the right place.

The circle is what makes the rotation cheap. Without it the last k nodes would have to be found from the front and moved one at a time, which is a different list and a different amount of work.

## What it costs

One walk to the tail, one walk to the new tail, and two writes. Memory is unchanged: the same nodes in a different order.

## How it relates to the row

This is the row's circle used as a tool rather than as a result. The join is a write to the last node's next reference, the walk is the counted walk, and the cut is the removal of one link.

![Diagram: The rotation](../diagrams/circle-walk-solution-61.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the length"] --> B["Reduce the shift"] --> C["Join the ends"] --> D["Walk to the new tail"] --> E["Cut the circle"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A shift larger than the list is not a longer walk. Ask what the shift means modulo the length, and what the answer is when that remainder is zero.

</details>

<details>
<summary>Hint 2</summary>

The last k nodes have to end up in front. Ask what single link, written once, makes every rotation a choice of where to cut.

</details>

<details>
<summary>Hint 3</summary>

Join the last node to the head, walk length minus shift minus one steps from the head to the new tail, take its next node as the new head, and set the new tail's next to nothing.

</details>

## The accepted source

The class is kept in the chapter at native/rotate-list/RotateList.java, and the judge adapter is judge/rotate-list/Solution.java.

```java
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        ListNode newTail = head;
        for (int step = 0; step < length - shift - 1; step++) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}
```
