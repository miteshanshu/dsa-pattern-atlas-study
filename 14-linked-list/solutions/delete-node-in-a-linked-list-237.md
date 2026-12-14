[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 237. Delete Node in a Linked List

Medium. A node of a singly linked list is given, and it has to be deleted. The head of the list is not given, and the given node is never the last one. The list keeps its order and loses that one value.

## The examples

- The list four, five, one, nine with the second node given answers four, one, nine.
- The list four, five, one, nine with the third node given answers four, five, nine.

## The solution

There is no walk to the node before the given one, so the node cannot be unlinked directly. Instead the next node's value is copied into the given node, and then the given node is pointed past the next node.

After the two steps the list holds the same values in the same order minus one, and the given node now carries the value that used to sit in the node after it. The problem asks for the list, not for the identity of the nodes, which is what makes the copy acceptable.

## What it costs

Two operations, and neither of them is a walk: one value copy and one link write. The length is not known and is not needed.

## How it relates to the row

The row separates a walk from a change. This problem has no walk at all, and it is the smallest case of a change that has to read a reference before it writes one: the next reference is read to find the node to unlink, and the given node's next field is overwritten only after its value has been copied out. The row's other lesson, that a removal needs the node before the match, is exactly what the problem takes away.

![Diagram: Delete the given node](../diagrams/list-walk-solution-237.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Only the node is given"] --> B["Copy the next value"] --> C["Unlink the next node"] --> D["Chain keeps its shape"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

You cannot reach the node before the given one, so you cannot point it past the given node. Ask what else can be made to disappear.

</details>

<details>
<summary>Hint 2</summary>

The given node holds a value and a next reference. Ask which of the two you can change so the list looks as if the node after it had been removed.

</details>

<details>
<summary>Hint 3</summary>

Copy the next node's value into the given node, then point the given node at the node after the next one. Two steps, no walk.

</details>

## The accepted source

The class is kept in the chapter at native/delete-node-in-a-linked-list/DeleteNode.java, and the judge adapter is judge/delete-node-in-a-linked-list/Solution.java.

```java
class Solution {
    public void deleteNode(ListNode node) {
        if (node == null || node.next == null) {
            return;
        }
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
```
