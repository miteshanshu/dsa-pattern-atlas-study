[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2487. Remove Nodes From Linked List

Medium. Every node that has a larger value somewhere to its right has to be removed. The answer is the head of the list that remains.

## The examples

- The list five, two, thirteen, three, eight answers thirteen, eight, because thirteen is larger than five and two, and eight is larger than three.
- The list one, one, one, one answers the same list, because no node has a larger value to its right.

## The solution

A walk from the front cannot know what is to its right, and a walk from the back is impossible in a singly linked list. So the list is reversed first: the values that were on the right are now the values already seen.

One walk over the reversed list keeps the largest value seen so far and keeps only the nodes that reach it, which are exactly the nodes with nothing larger to their right. The kept nodes are collected in reverse order and the result is reversed back.

## What it costs

Two reverses and one walk, so three passes over the list and a new node for each kept value. No recursion is needed, and no node of the input is rewritten except by the two reverses.

## How it relates to the row

It uses the row's reverse twice to turn a question about the right into a question about the left. Each pass is the three pointer reverse of the lesson, one save and one write per node, and the middle pass is a traversal that decides what to keep. The row's rule that a save comes before a write is what makes the two reverses safe.

![Diagram: Remove the smaller nodes](../diagrams/list-walk-solution-2487.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reverse the list"] --> B["Keep the largest seen"] --> C["Reverse the kept nodes"] --> D["Nodes with a bigger right"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A node stays when nothing larger is to its right. Ask which direction a walk would need to move to know that, and which direction a singly linked list allows.

</details>

<details>
<summary>Hint 2</summary>

After a reverse, the values that were to the right are the values already passed. Ask what one number carried along the walk is enough to decide about the current node.

</details>

<details>
<summary>Hint 3</summary>

Reverse, keep the nodes that are at least the largest seen so far, then reverse the kept nodes back.

</details>

## The accepted source

The class is kept in the chapter at native/remove-nodes-from-linked-list/RemoveNodes.java, and the judge adapter is judge/remove-nodes-from-linked-list/Solution.java.

```java
class Solution {
    public ListNode removeNodes(ListNode head) {
        ListNode node = reverse(head);
        ListNode guard = new ListNode(0);
        ListNode tail = guard;
        int best = -1;
        while (node != null) {
            if (node.val >= best) {
                best = node.val;
                tail.next = new ListNode(node.val);
                tail = tail.next;
            }
            node = node.next;
        }
        return reverse(guard.next);
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }
        return previous;
    }
}
```
