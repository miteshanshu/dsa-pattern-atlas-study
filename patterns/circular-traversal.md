[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Circular Traversal

## What it is

A chain whose last node points back at the head. There is no nothing at the end, so a walk cannot stop by running out of nodes: it stops by a count it was given, or by arriving back where it started. Everything else follows from that one change. An insertion after the last node needs no tail field, a rotation is a choice of a new head, and a turn based game that removes every k th node is one shrinking circle.

## When to use it

Use a circle when the work is at the join: appending without a tail field, rotating the list, or removing nodes in turn until one is left. Use a count with it, because a circle with no size field cannot be walked safely and a walk written for a straight list will hang rather than fail.

Do not use a circle for a question that only needs the values in order. A straight list ends by itself, and an accidental loop in one is caught by the first null test instead of running forever.

[Editable diagram](diagrams/circular-traversal.svg)

![Diagram: The pattern](diagrams/circular-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Last node points back at the head"] --> B["A walk stops by a count"] --> C["Insert after the last node"] --> D["Rotate by moving the head"] --> E["Remove every k th node"]
```

</details>

## Template implementation

The template is a standalone class over a node with a value and a next reference, kept as one circle. It holds an append, a counted walk, a sum, an insert after a node, a removal after a node, a rotation and a check that the circle is closed. Each call keeps two counters: steps counts the nodes visited and writes counts the next fields assigned, the head field of the list included.

```java
/**
 * Walking and turning a circular singly linked list, standalone: an append, a counted walk, a sum, an insert after a
 * node, a removal after a node and a rotation that costs one write. Every call keeps its counters: steps counts the
 * nodes visited and writes counts the next fields assigned, the head field of the list included.
 */
public final class CircularTemplate {

    /** One node: a value and the next node. The last node points back at the head. */
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }
    private Node head;
    private int size;
    private int steps;
    private int writes;

    public Node head() {
        return head;
    }

    public int size() {
        return size;
    }

    public int steps() {
        return steps;
    }

    public int writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        writes = 0;
    }

    public static CircularTemplate of(int... values) {
        CircularTemplate list = new CircularTemplate();
        for (int value : values) {
            list.addLast(value);
        }
        list.reset();
        return list;
    }

    public Node addLast(int value) {
        Node fresh = new Node(value);
        if (head == null) {
            writes++;
            head = fresh;
            writes++;
            fresh.next = fresh;
        } else {
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            writes++;
            fresh.next = tail.next;
            writes++;
            tail.next = fresh;
        }
        size++;
        return fresh;
    }

    public int walkSize() {
        int count = 0;
        Node node = head;
        if (node != null) {
            do {
                steps++;
                count++;
                node = node.next;
            } while (node != head);
        }
        return count;
    }

    public int sum() {
        int total = 0;
        Node node = head;
        for (int visited = 0; visited < size; visited++) {
            steps++;
            total += node.value;
            node = node.next;
        }
        return total;
    }

    /** Inserts after a node. No tail field is needed: inserting after the last node makes the new node the last. */
    public Node insertAfter(Node node, int value) {
        if (node == null) {
            throw new IllegalArgumentException("insertAfter needs a node");
        }
        Node fresh = new Node(value);
        writes++;
        fresh.next = node.next;
        writes++;
        node.next = fresh;
        size++;
        return fresh;
    }

    public Node removeAfter(Node node) {
        if (node == null || size == 0) {
            throw new IllegalArgumentException("removeAfter needs a node in a list");
        }
        if (size == 1) {
            writes++;
            head = null;
            size--;
            return node;
        }
        Node victim = node.next;
        writes++;
        node.next = victim.next;
        if (victim == head) {
            writes++;
            head = victim.next;
        }
        size--;
        return victim;
    }

    /** Turns the circle so that the node size minus k places after the head becomes the new head. */
    public void rotate(int k) {
        if (size == 0) {
            return;
        }
        int shift = k % size;
        if (shift == 0) {
            return;
        }
        Node node = head;
        for (int moved = 0; moved < size - shift; moved++) {
            node = node.next;
            steps++;
        }
        writes++;
        head = node;
    }

    public boolean isCircular() {
        if (head == null) {
            return size == 0;
        }
        int count = 0;
        Node node = head;
        do {
            count++;
            if (count > size) {
                return false;
            }
            node = node.next;
        } while (node != head);
        return count == size;
    }

    public int[] toArray() {
        int[] out = new int[size];
        Node node = head;
        for (int index = 0; index < size; index++) {
            out[index] = node.value;
            node = node.next;
        }
        return out;
    }

    /** Removes every k th node of the circle one, two, ..., n and answers the order, the survivor last. */
    public static int[] josephus(int n, int k) {
        CircularTemplate circle = CircularTemplate.of(sequence(n));
        int[] order = new int[n];
        int at = 0;
        Node before = circle.head;
        while (before.next != circle.head) {
            before = before.next;
        }
        while (circle.size > 1) {
            for (int step = 1; step < k; step++) {
                before = before.next;
            }
            Node victim = before.next;
            order[at++] = victim.value;
            before.next = victim.next;
            if (victim == circle.head) {
                circle.head = victim.next;
            }
            circle.size--;
        }
        order[at] = before.value;
        return order;
    }

    private static int[] sequence(int n) {
        int[] values = new int[n];
        for (int index = 0; index < n; index++) {
            values[index] = index + 1;
        }
        return values;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        Node node = head;
        for (int index = 0; index < size; index++) {
            if (index > 0) {
                text.append(", ");
            }
            text.append(node.value);
            node = node.next;
        }
        return text.append("]").toString();
    }
}
```

## The three questions to answer before writing the walk

What ends this walk. A circle has no end, so the answer is either a count carried with the list or a comparison with the node the walk started from, and the choice has to be made before the loop is written.

Whether the change can move the head. A removal after the last node and a rotation both move the head, so the call has to write the head field and the counter has to include it.

What the single node case does. A one node circle is a node pointing at itself, so a removal after it empties the list and a rotation by any multiple of one does nothing. Both cases are cheap to handle and expensive to debug.

## What it does not promise

It does not promise a shorter walk. A rotation and a removal at a position still cost one step per node before the write.

It does not promise that a removed node is empty, and it does not promise that a reader who walks the circle without a count will stop.

It does not promise that a circle is the right structure for the question; it is the right structure when the join is what the question is about.

## Where it is used

- The third lesson of the chapter, [Circular Linked List](../14-linked-list/notes/03-circular-linked-list.md), prints the counters of every call on three circles.
- [Why a walk needs a count](../14-linked-list/explanations/circle-walk-invariant.md) argues what a circle promises after every change.
- [What the lesson code promises](../14-linked-list/explanations/circle-walk-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one circle](../14-linked-list/comparisons/circle-walk-forms.md) puts the counted walk, the return to the start, the head only rotation, the shrinking circle and the array of jumps side by side.
- The practice route uses three walks on this idea: [61](../14-linked-list/solutions/rotate-list-61.md), [457](../14-linked-list/solutions/circular-array-loop-457.md) and [725](../14-linked-list/solutions/split-linked-list-in-parts-725.md).
