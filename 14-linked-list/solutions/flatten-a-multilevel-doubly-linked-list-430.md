[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 430. Flatten a Multilevel Doubly Linked List

Medium. Each node of a doubly linked list carries a child reference that may hold another list of the same kind, and those lists may carry children of their own. The result is one level: every child chain sits directly after its parent node and before that node's successor, every child reference is cleared, and every previous reference still points at the node before. The list has at most a thousand nodes.

## The examples

- The list one to six with a child chain seven to ten under three and eleven and twelve under eight answers one, two, three, seven, eight, eleven, twelve, nine, ten, four, five, six.
- The list one, two with a child three under two answers one, three, two.
- The empty list answers the empty list.

## The solution

One walk per level, and a recursive call when a child is found. The walk keeps the node it is on. When that node has a child, the call flattens the child's level and returns the child's last node, which is the tail the join needs. Then four references move: the node's next takes the child, the child's previous takes the node, the child's tail's next takes the old successor, and that successor's previous takes the child's tail. The child reference is cleared and the walk continues from the child's tail, so the successor is visited once.

## What it costs

One visit per node and four writes per child chain, plus the recursion depth of the nesting. Nothing is copied and the child references are cleared as the walk passes.

![Diagram: The splice](../diagrams/insert-solution-430.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find a node with a child"] --> B["Flatten the child and keep its tail"] --> C["Join the child in front"] --> D["Join the successor behind"] --> E["Clear the child and continue"]
```

</details>
## How it relates to the row

This is the row's middle insert where the thing inserted is a chain, and where the chain is doubly linked so the previous references have to move as well. It is also the row's clearest case for the order of the writes: the child's tail has to be found before the successor can be joined to it.

## Three hints

<details><summary>Hint 1</summary>

A child chain has to be flattened before it can be joined, because its own last node is what the rest of the list attaches to. Ask what the recursive call has to return.

</details>

<details><summary>Hint 2</summary>

Four references move at each child: the two of the join in front and the two of the join behind. Ask which of them can be written without a saved reference.

</details>

<details><summary>Hint 3</summary>

Clear the child reference as you pass it, and continue from the child's tail rather than the node you started on, or the successor is visited twice.

</details>


## The accepted source

The class is kept in the chapter at native/flatten-a-multilevel-doubly-linked-list/Flatten.java, and the judge adapter is judge/flatten-a-multilevel-doubly-linked-list/Solution.java.

```java
class Solution {
    public Node flatten(Node head) {
        flattenLevel(head);
        return head;
    }

    private Node flattenLevel(Node node) {
        Node current = node;
        Node last = null;
        while (current != null) {
            if (current.child != null) {
                Node childTail = flattenLevel(current.child);
                Node next = current.next;
                current.next = current.child;
                current.child.prev = current;
                childTail.next = next;
                if (next != null) {
                    next.prev = childTail;
                }
                current.child = null;
                last = childTail;
                current = childTail;
            } else {
                last = current;
            }
            current = current.next;
        }
        return last;
    }
}
```
