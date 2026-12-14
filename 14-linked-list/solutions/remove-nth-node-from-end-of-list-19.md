[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 19. Remove Nth Node From End of List

Medium. The head of a list and a count n are given. The node at n places from the end is removed, and the head of the result is returned. The list holds between one and thirty nodes, each value is between zero and a hundred, and n is between one and the length. The follow up asks for one pass.

## The examples

- One to five with n of two answers one, two, three, five.
- A single node with n of one answers an empty list.
- One, two with n of one answers one.

## The solution

One pass, with a gap. A dummy node is put in front of the head, and one pointer is moved n steps ahead of a second one, so the gap between them is exactly n. Then both move one step at a time until the first is on the last node; the second is then on the node before the place, and its next reference takes the node after. One write, and the walk never needs the length.

The dummy node is what makes removing the head ordinary: with n equal to the length, the second pointer stays on the dummy, and the dummy's next reference is the one that changes.

## What it costs

One walk to open the gap of n steps and one walk of length minus n steps to close it, so the list is traversed once and the length is never counted. The gap is fixed before the second pointer moves, which is why the two walks cannot be merged into a single counting pass.

![Diagram: The gap](../diagrams/del-solution-19.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add a dummy in front"] --> B["Move one pointer n steps ahead"] --> C["Move both until the end"] --> D["Remove the node behind"] --> E["Answer after the dummy"]
```

</details>

## How it relates to the row

This is the row's remove at a position shape with the position counted from the end instead of the front, and it fits well. The pointer that ends up on the node before the place is the row's previous, and the single write is the same write. The dummy node does the work the row's head branch does.

## Three hints

<details><summary>Hint 1</summary>

A single pass cannot know the length first, so the distance from the end has to be carried as a gap between two pointers.

</details>

<details><summary>Hint 2</summary>

Move the first pointer n steps, then move both until the first is on the last node. Ask where the second one is then.

</details>

<details><summary>Hint 3</summary>

A dummy node in front of the head is what lets the head itself be removed without a branch. Ask which reference changes when n equals the length.

</details>

## The accepted source

The class is kept in the chapter at native/remove-nth-node-from-end/RemoveNth.java, and the judge adapter is judge/remove-nth-node-from-end-of-list/Solution.java.

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode ahead = dummy;
        for (int i = 0; i < n; i++) {
            ahead = ahead.next;
        }
        ListNode behind = dummy;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        behind.next = behind.next.next;
        return dummy.next;
    }
}
```
