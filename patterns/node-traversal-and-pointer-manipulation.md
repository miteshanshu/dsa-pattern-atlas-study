[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Node Traversal and Pointer Manipulation

## What it is

Two halves of one idea. A traversal follows the next reference from the head until it runs out, reading values and changing nothing. A pointer manipulation changes what a next reference points to, so the chain that follows is a different chain while every node stays where it is. Every list operation is some mix of the two: finding a position is a traversal, and changing the list is one or two writes.

## When to use it

Use a traversal when the question is about the values in the list and the list itself does not change. Use a rewire when a change can be made at a node already in hand, because then the change costs a constant number of writes instead of a copy of the tail. Do not use either when the work needs an index, since a list reaches the k th node only by walking, and do not rewire a chain you do not own, since two lists can share a tail.

[Editable diagram](diagrams/node-traversal-and-pointer-manipulation.svg)

![Diagram: The pattern](diagrams/node-traversal-and-pointer-manipulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read with next"] --> B["Save next before a write"] --> C["Rewire one link"] --> D["Counters show the cost"] --> E["Same list, new shape"]
```

</details>

## Template implementation

The template is a standalone class over a node with a value and a next reference. It holds a size walk that only reads, an insert after a node, a remove by value and a reverse. Each call keeps three counters: steps counts the nodes visited, writes counts the next fields assigned, and saves counts the next references read into a local variable before a field was overwritten. A reader swaps the change for another one and keeps the save before the write.

```java
/**
 * Walking and rewiring a singly linked list, standalone: a size walk that only reads links, an insert after a node, a
 * remove by value and a reverse. Every call keeps its counters: steps counts the nodes visited, writes counts the link
 * assignments, and saves counts the next references read into a local variable before they were overwritten.
 */
public final class ListPointerTemplate {
    /** One node: a value and the node after it. */
    public static final class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    private int steps;
    private int writes;
    private int saves;

    public static Node build(int[] values) {
        Node head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            Node fresh = new Node(values[i]);
            fresh.next = head;
            head = fresh;
        }
        return head;
    }

    public int size(Node head) {
        reset();
        int count = 0;
        for (Node node = head; node != null; node = node.next) {
            steps++;
            count++;
        }
        return count;
    }

    public Node insertAfter(Node node, int value) {
        reset();
        if (node == null) {
            return null;
        }
        Node fresh = new Node(value);
        Node following = node.next;
        saves++;
        fresh.next = following;
        writes++;
        node.next = fresh;
        writes++;
        return fresh;
    }

    public Node removeValue(Node head, int value) {
        reset();
        while (head != null && head.val == value) {
            steps++;
            head = head.next;
            writes++;
        }
        Node node = head;
        while (node != null && node.next != null) {
            steps++;
            if (node.next.val == value) {
                node.next = node.next.next;
                writes++;
            } else {
                node = node.next;
            }
        }
        return head;
    }

    public Node reverse(Node head) {
        reset();
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            Node following = current.next;
            saves++;
            current.next = previous;
            writes++;
            previous = current;
            current = following;
        }
        return previous;
    }

    public int steps() { return steps; }

    public int writes() { return writes; }

    public int saves() { return saves; }

    private void reset() {
        steps = 0;
        writes = 0;
        saves = 0;
    }
}
```

## The three questions to answer before writing the change

Which reference would be lost if the write happened first. That reference is the one to save, and the save is what the counters count.

Which node has to be in hand before the walk stops. A removal needs the node before the match, an insert needs the node before the new one, and an append needs the last node, so the walk is written to end on the node the change needs rather than on the value it looked for.

Whether the front of the list can change. When it can, the call returns the new head, and when a result is built from scratch a dummy head removes the special case of the first node.

## What it does not promise

It does not promise a running time beyond the walk: a change at a node in hand is constant, and a change at a position costs one step per node before it. It does not promise that a removed node is gone for a reader who kept a reference to it, and it does not promise that two lists never share nodes.

## Where it is used

- The first lesson of the chapter, [Singly Linked List](../14-linked-list/notes/01-singly-linked-list.md), prints the counters of every call on three lists.
- [Why a walk needs a saved reference](../14-linked-list/explanations/list-walk-invariant.md) argues the order of writes.
- [What the lesson code promises](../14-linked-list/explanations/list-walk-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one list](../14-linked-list/comparisons/list-walk-forms.md) puts the traversal, the array copy, the prepend, the insert and the reverse side by side.
- The practice route uses three different changes: [237](../14-linked-list/solutions/delete-node-in-a-linked-list-237.md), [2181](../14-linked-list/solutions/merge-nodes-in-between-zeros-2181.md) and [2487](../14-linked-list/solutions/remove-nodes-from-linked-list-2487.md).
