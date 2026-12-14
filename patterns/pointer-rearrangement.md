# Pointer Rearrangement

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/26-odd-even-linked-list.md) | [Root](../README.md)

## Central idea and why it works

A chain's order is not a property of its values: it is what its links say. Rearranging pointers is therefore the way to reorder a chain without touching a value and without creating a node, and it costs one write per link that changes.

The work is to hold, at every moment, the links that are about to be overwritten. Two pointers that walk together, a saved head, a previous node kept one step behind: each of them is a reference kept only because the write that comes next would otherwise destroy it. Once the walk knows which link goes where, the join at the end is one write.

![Diagram: Move links, not values](diagrams/pointer-rearrangement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Order lives in the links"]
 A --> B["Move links, not values"]
 B --> C["Hold what you overwrite"]
 C --> D["Join the pieces"]
 D --> E["One pass if planned"]
```

</details>

## Recognition and preconditions

Use this when the answer is the same nodes in a different order, and the order can be described by position rather than by value.

- The new order has to be decided from the positions the walk already knows, or from a rule the walk can apply as it goes.
- Every link that is overwritten has to be reachable somewhere else before the write, or a part of the chain is lost.
- The last node of the answer has to be closed, or the answer inherits a link that points into it.
- The answer must reuse the nodes, which is what makes the route constant space.
- A chain of one node, of two nodes and an empty chain are the cases where a two pointer walk stops before it starts.

## Template implementation

The template is the two chain route from the linked-list chapter: an odd pointer, an even pointer and the saved even head, with the join as the last write.

```java
    public ListNode twoChains(ListNode head) {
        reset();
        if (head == null) {
            return null;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            linkWrites++;
            odd = odd.next;
            even.next = odd.next;
            linkWrites++;
            even = even.next;
        }
        passes++;
        odd.next = evenHead;
        linkWrites++;
        return head;
    }
```

## Complexity and when to choose it

One pass over the chain, so time is the node count, and the writes are one per link that changes, which is the node count for a full reorder. The extra space is the pointers the walk holds, which is constant.

Choose it whenever a chain has to be reordered in place and the nodes are shared or the memory is counted. Choose an array or a copy when the answer may be a new chain, because rearranging pointers is only worth its care when the nodes have to stay.

## Where it goes wrong

- Overwriting a link before saving what it pointed at, which loses the rest of the chain.
- Stopping the walk on the wrong pointer, so an odd count leaves the last odd node unlinked.
- Forgetting the join, so the second part is unreachable from the answer's head.
- Forgetting to close the answer, so the last node points back into the chain.
- Moving values instead of links, which answers the same order and leaves the nodes where they were, which is not always what was asked.
