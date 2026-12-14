[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Previous-Next Pointer Updates

## What it is

One reference per node makes a chain that can only be walked one way, so a change behind a node is out of reach. A second reference, from each node to the one before it, makes every node a complete description of its place: it knows both neighbours, so it can leave the chain without a walk to find them. The technique is the pair of writes that keeps both references true at once. An insertion fills the new node and then rewrites its two neighbours. A removal reads both neighbours and then joins them. A move to the front is a removal followed by an attach at the head.

## When to use it

Use it when a change has to happen at a node already in hand: a cache that has to move an entry to the front, a history that has to cut everything after the current page, a bucket that has to hand a key to the next bucket. Use it when the end of the list matters, because the tail is reachable in one step from the last node instead of a walk from the head. Do not use it for a chain that is only ever walked forward: the extra reference costs a field in every node and a second write in every change, and a singly linked list pays neither.

[Editable diagram](diagrams/previous-next-pointer-updates.svg)

![Diagram: The pattern](diagrams/previous-next-pointer-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two references per node"] --> B["Save both neighbours"] --> C["Fill the new node"] --> D["Rewrite both neighbours"] --> E["Check both directions"]
```

</details>

## Template implementation

The template is a standalone class over a node with a value, a previous reference and a next reference. It holds an append, an insert after a node, an insert before a node, a removal, a move to the front and a size walk. Each call keeps three counters: steps counts the nodes visited, saves counts the references read into a local variable before a field was overwritten, and writes counts the pointer fields assigned, the head and tail fields included. A reader swaps the change for another one and keeps the rule that the new node is filled before either neighbour is rewritten.

```java
/**
 * Linking and unlinking nodes of a doubly linked list, standalone: an append, an insert after a node, an insert before
 * a node, a removal, a move to the front and a size walk. Every call keeps its counters: steps counts the nodes
 * visited, saves counts the references read into a local variable before a field was overwritten, and writes counts the
 * pointer fields assigned, the head and tail fields included.
 */
public final class PrevNextTemplate {

    /** One node: a value, the node before it and the node after it. */
    public static final class Node {
        public int value;
        public Node prev;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;
    private int steps;
    private int saves;
    private int writes;

    public Node head() {
        return head;
    }

    public Node tail() {
        return tail;
    }

    public int size() {
        return size;
    }

    public int steps() {
        return steps;
    }

    public int saves() {
        return saves;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        saves = 0;
        writes = 0;
    }

    public void addLast(int value) {
        Node fresh = new Node(value);
        writes++;
        fresh.prev = tail;
        if (tail == null) {
            writes++;
            head = fresh;
            writes++;
            tail = fresh;
        } else {
            writes++;
            tail.next = fresh;
            writes++;
            tail = fresh;
        }
        size++;
    }

    public void linkAfter(Node anchor, Node fresh) {
        if (anchor == null || fresh == null) {
            throw new IllegalArgumentException("linkAfter needs two nodes");
        }
        Node next = anchor.next;
        saves++;
        writes++;
        fresh.prev = anchor;
        writes++;
        fresh.next = next;
        writes++;
        anchor.next = fresh;
        if (next == null) {
            writes++;
            tail = fresh;
        } else {
            writes++;
            next.prev = fresh;
        }
        size++;
    }

    public void linkBefore(Node anchor, Node fresh) {
        if (anchor == null || fresh == null) {
            throw new IllegalArgumentException("linkBefore needs two nodes");
        }
        Node previous = anchor.prev;
        saves++;
        writes++;
        fresh.next = anchor;
        writes++;
        fresh.prev = previous;
        writes++;
        anchor.prev = fresh;
        if (previous == null) {
            writes++;
            head = fresh;
        } else {
            writes++;
            previous.next = fresh;
        }
        size++;
    }

    public void unlink(Node node) {
        if (node == null) {
            throw new IllegalArgumentException("unlink needs a node");
        }
        Node previous = node.prev;
        saves++;
        Node next = node.next;
        saves++;
        if (previous == null) {
            writes++;
            head = next;
        } else {
            writes++;
            previous.next = next;
        }
        if (next == null) {
            writes++;
            tail = previous;
        } else {
            writes++;
            next.prev = previous;
        }
        size--;
    }

    public void moveToFront(Node node) {
        if (node == null) {
            throw new IllegalArgumentException("moveToFront needs a node");
        }
        if (node == head) {
            return;
        }
        Node previous = node.prev;
        saves++;
        Node next = node.next;
        saves++;
        writes++;
        previous.next = next;
        if (next == null) {
            writes++;
            tail = previous;
        } else {
            writes++;
            next.prev = previous;
        }
        writes++;
        node.prev = null;
        writes++;
        node.next = head;
        writes++;
        head.prev = node;
        writes++;
        head = node;
    }

    public Node find(int value) {
        for (Node node = head; node != null; node = node.next) {
            steps++;
            if (node.value == value) {
                return node;
            }
        }
        return null;
    }

    public boolean linksOk() {
        if (head == null) {
            return tail == null && size == 0;
        }
        if (head.prev != null || tail.next != null) {
            return false;
        }
        Node last = null;
        int count = 0;
        for (Node node = head; node != null; node = node.next) {
            if (node.prev != last || (last != null && last.next != node)) {
                return false;
            }
            last = node;
            count++;
        }
        return last == tail && count == size;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int index = 0;
        for (Node node = head; node != null; node = node.next) {
            out[index++] = node.value;
        }
        return out;
    }
}
```

## The three questions to answer before writing the change

Which references would be lost if the writes happened in the wrong order. A removal needs both neighbours in hand before either is rewritten, and an insertion needs the anchor's next reference before the anchor is rewritten.

Whether either end of the list can be the place of the change. If it can, either the head or the tail field is one of the writes, and a sentinel node at that end turns it into an ordinary position.

Whether the node has to be made at all. A move to the front reuses a node that is already in the list, so it is a removal and an attach with no new node, and it costs six writes rather than the seven a removal and an insertion would cost.

## What it does not promise

It does not promise a shorter walk. Finding the node by value still costs one step per node, so the constant time of the writes is only realised when the node is already in hand, which is why every design in this row carries a map beside the list.

It does not promise that a removed node is empty. Its own references still point into the list, and a caller who kept it can walk from it.

It does not promise that two lists never share a node, and a write through one would be visible in the other.

## Where it is used

- The second lesson of the chapter, [Doubly Linked List](../14-linked-list/notes/02-doubly-linked-list.md), prints the counters of every call on three lists.
- [Why both directions have to agree](../14-linked-list/explanations/list-links-invariant.md) argues the order of the four writes.
- [What the lesson code promises](../14-linked-list/explanations/list-links-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one chain](../14-linked-list/comparisons/list-links-forms.md) puts the forward walk, the backward walk, the sentinels, the buckets and the map side by side.
- The practice route uses three designs on this structure: [146](../14-linked-list/solutions/lru-cache-146.md), [1472](../14-linked-list/solutions/design-browser-history-1472.md) and [460](../14-linked-list/solutions/lfu-cache-460.md).
