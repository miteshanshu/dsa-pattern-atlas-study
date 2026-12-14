[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Previous-Current Pointer Tracking

## What it is

A chain loses a node by repointing the reference that points at it. In a singly linked list no node knows its predecessor, so the walk has to carry two references: current, the node being examined, and previous, the node before it. Removing current is then one write, previous.next takes current.next. This guide is about that pair of references, the one place it does not cover, the head, and the saved successor that a walk removing more than one node needs.

The pattern is behind every filter over a chain, every removal by position, and the second half of every insertion, because an insertion is a removal's writes in the other order. It is also what a dummy node in front of the head is for.

[Editable diagram](diagrams/previous-current-pointer-tracking.svg)

![Diagram: The pattern](diagrams/previous-current-pointer-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain loses a node"] --> B["The walk keeps previous and current"] --> C["Save the successor before the unlink"] --> D["previous skips the node"] --> E["The head is the special place"] --> F["A dummy makes it ordinary"]
```

</details>

## When to use it

- Removing the first node with a value, where the walk stops on the match and needs no saved successor.
- Removing every node with a value, where the walk continues and needs the successor saved before each unlink.
- Removing the node at a position, where the walk counts to the node before the place.
- Removing a run of duplicates, where the walk compares each node with its predecessor and stays put after a removal.
- Removing a node at a distance from the end, where the distance is a gap between two pointers and the second one is the previous of the place.

## Template implementation

The class below is the row's template. It keeps the head, the tail and the count, removes the first node, the first match of a value and every match of a value, and counts the nodes visited, the references written and the references saved before an unlink.

```java
public final class DeleteTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    public Node tail;
    private int size;
    private long steps;
    private long writes;
    private long saves;

    public int size() {
        return size;
    }

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public long saves() {
        return saves;
    }

    public void reset() {
        steps = 0;
        writes = 0;
        saves = 0;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            tail = node;
            size++;
            return;
        }
        tail.next = node;
        writes++;
        tail = node;
        size++;
    }

    public int removeFirst() {
        if (head == null) throw new IllegalStateException("empty list");
        int value = head.value;
        head = head.next;
        writes++;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public boolean removeValue(int target) {
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            if (current.value == target) break;
            previous = current;
            current = current.next;
        }
        if (current == null) return false;
        if (previous == null) {
            head = current.next;
            writes++;
            if (head == null) tail = null;
        } else {
            previous.next = current.next;
            writes++;
            if (current == tail) tail = previous;
        }
        size--;
        return true;
    }

    public int removeAll(int target) {
        Node previous = null;
        Node current = head;
        int removed = 0;
        while (current != null) {
            steps++;
            if (current.value == target) {
                Node next = current.next;
                saves++;
                if (previous == null) {
                    head = next;
                    writes++;
                } else {
                    previous.next = next;
                    writes++;
                }
                if (current == tail) tail = previous;
                size--;
                removed++;
                current = next;
            } else {
                previous = current;
                current = current.next;
            }
        }
        return removed;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (Node node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }
}
```

## The three questions to answer before writing the unlink

1. Which reference is written? It is the reference that points at the node leaving: previous.next, or the list's own head when the node is first. A dummy node in front of the head turns the second case into the first.
2. Is the successor saved before the write? It has to be when the walk continues, because the local reference named current no longer reaches the successor after the unlink, and nothing raises an error.
3. Which other references change? A list with a tail has to move it when the last node leaves, and a doubly linked list has to repoint the successor's previous reference as well.

## What it does not promise

It does not make the walk cheaper: reaching a place still costs one step per node, and only the head is free. It does not remove a node that is given without its predecessor, does not clear a removed node's next reference, and does not keep two lists that share a node apart. It says nothing about the two extra writes a doubly linked list needs or the wrap a circular list needs.

## Where it is used

- Singly Linked List, the chapter's first lesson, uses the pair for its remove of a value.
- Doubly Linked List uses the same write plus one for the successor's previous reference.
- Circular Linked List uses it with the wrap, where the node before the head is the tail.
- This row's lesson list, which adds remove at a position and remove duplicates, and the three practice problems on its practice page.
