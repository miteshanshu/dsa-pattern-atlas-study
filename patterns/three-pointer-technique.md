[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Three-Pointer Technique

## What it is

A chain has no way back. To turn one round in place, the loop has to hold the node it is working on, the node behind it that is already reversed, and the node in front that would otherwise be lost when the working node is repointed. That is the whole technique: three references, one write per node, and an order of statements that never drops the rest of the chain.

The pattern is the one behind reversing a chain, reversing a range of positions, reversing in groups, and any job that needs to read a chain from the far end. It is also the first half of a palindrome check on a chain and of the pair sum that walks a chain from both ends.

[Editable diagram](diagrams/three-pointer-technique.svg)

![Diagram: The pattern](diagrams/three-pointer-technique.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three references per step"]
 A --> B["prev holds the reversed part"]
 B --> C["curr is the first unreversed"]
 C --> D["next is saved before the write"]
 D --> E["Stop when curr is empty"]
 E --> F["Splice a segment with two writes"]
```

</details>

## When to use it

- A whole chain has to be turned round, which is the plain form and the one to write first.
- A range of positions has to be turned round and the chain joined back at both ends, which adds two writes to the plain form.
- Groups of a given size have to be turned round and the short leftover left alone, which adds a measure before each reversal.
- A chain has to be read from the far end, which is the plain form followed by a walk and then the plain form again.
- A chain has to be compared with its own reverse, which is a reversal of half the chain and a walk from both ends.

## Template implementation

The class below is the row's template. It keeps the head and counts the nodes visited and the next references written, reverses the whole chain, and reverses a range of positions and joins it back at both ends.

```java
public final class ThreePointerTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    private long steps;
    private long writes;

    public long steps() {
        return steps;
    }

    public long writes() {
        return writes;
    }

    public void reset() {
        steps = 0;
        writes = 0;
    }

    public Node reverse() {
        Node previous = null;
        Node current = head;
        while (current != null) {
            steps++;
            Node next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        head = previous;
        return head;
    }

    public Node reverseFrom(int left, int right) {
        Node before = null;
        Node current = head;
        for (int index = 1; index < left; index++) {
            steps++;
            before = current;
            current = current.next;
        }
        Node segmentTail = current;
        Node previous = null;
        for (int i = 0; i <= right - left; i++) {
            steps++;
            Node next = current.next;
            current.next = previous;
            writes++;
            previous = current;
            current = next;
        }
        if (before == null) {
            head = previous;
        } else {
            before.next = previous;
            writes++;
        }
        segmentTail.next = current;
        writes++;
        return head;
    }
}
```

## The three questions to answer before writing the loop

1. Where does previous start? For a whole chain it starts at nothing, because the first node has nothing behind it. For a range it starts at nothing as well, because the range is reversed as if it were a chain of its own.
2. Is next read before the write? It has to be. The write that points the current node back is the write that would lose the rest of the chain, and no error is raised when it does.
3. Which two nodes are outside the range, and are both joined? The node before the range points at the new first node, and the range's old first node, which is now its last, points at the node after the range. A loop that joins only the first of them loses the tail silently.

## What it does not promise

It does not make the walk cheaper: every node that is repointed is visited, and a range still costs the walk to its start. It does not allocate a node, and a chain reversed in place is reversed for every reference that points into it. It does not check that the chain is not circular, and a circular chain would make the loop run for ever. It says nothing about reversing by recursion, which reaches the same order from the other end, and nothing about the form that moves values instead of links.

## Where it is used

- Reverse Linked List, the chapter's seventh lesson, uses the plain form, the range form and the group form on one chain and prints the cost of each.
- Problem 2074 uses the group form with groups of growing size.
- Problem 2130 reverses the second half of a chain and reverses it back.
- Problem 2816 reverses a chain, doubles its digits and reverses it back.
