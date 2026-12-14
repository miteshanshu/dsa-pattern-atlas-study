[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 143. Reorder List

Medium. The chain has to become its first node, then its last, then its second, then its second last, and so on to the middle. The chain holds between one and fifty thousand nodes and each value is between one and a thousand.

## The examples

- One, two, three, four answers one, four, two, three.
- One, two, three, four, five answers one, five, two, four, three.

## The solution

The recursion walks to the last node first and does its work on the way back. Each frame holds one node of the back half, and a cursor in an array holds the node that comes next from the front. The frame points the front node at its own node and its own node at the node after that front node, then moves the cursor on. When the unwinding reaches the middle, the cursor is the middle node, and the caller sets its next reference to nothing, which closes the list.

No node is copied and no second walk is needed. The array of one reference is the smallest piece of shared state that lets every frame see the same cursor, which is the one piece of state a recursion cannot pass down because it moves in the other direction.

![Diagram: Reorder the list](../diagrams/rec-solution-143.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk to the last node"]
 A --> B["Unwind and pair"]
 B --> C["The front cursor moves on"]
 C --> D["The middle closes the list"]
 D --> E["One pass, no rebuild"]
```

</details>

## What it costs

One call per node plus one, two writes per node of the back half and one write for the middle. The stack is as deep as the chain, which is the price of doing it this way; the walk with a reversed second half uses constant space and more code.

## How it relates to the row

This is the row's unwind used to reach the last node without reversing anything: the frame that holds the last node is the frame that pairs it with the first. It is the same dependency as the reversal, with a different pair of writes.

## Three hints

<details><summary>Hint 1</summary>

The node that has to be paired with the first node is the last one, and only the end of a recursion knows where that is. Ask what the frame has to do on the way back.

</details>

<details><summary>Hint 2</summary>

Every frame needs the same moving cursor into the front of the chain, and a cursor cannot be passed down because it moves the other way. Ask what can hold it so that every frame sees the same one.

</details>

<details><summary>Hint 3</summary>

After the last pair is made, one node still points at something it should not. Ask which node closes the list, and whether it is the same node for an odd and an even length.

</details>

## The accepted source

The class is kept in the chapter at native/reorder-list/ReorderList.java, and the judge adapter is judge/reorder-list/Solution.java.

```java
class Solution {
    public void reorderList(ListNode head) {
        if (head == null) {
            return;
        }
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        ListNode[] front = {head};
        interleave(front, head, size, 1);
        front[0].next = null;
    }

    private void interleave(ListNode[] front, ListNode node, int size, int index) {
        if (node == null) {
            return;
        }
        interleave(front, node.next, size, index + 1);
        if (index > (size + 1) / 2) {
            ListNode first = front[0];
            ListNode nextFirst = first.next;
            first.next = node;
            node.next = nextFirst;
            front[0] = nextFirst;
        }
    }
}
```
