[Linked List](../14-linked-list/README.md) | [Repository root](../README.md)

# Insertion Pointer Updates

## What it is

A chain grows by joining a new node to it. The join is one or two writes of a next reference, and where it happens decides both the writes and the walk. This guide is about the three places a join can happen in a singly linked list, the order of the writes that keeps the rest of the chain reachable, and the two references a list keeps so that the ends are cheap.

The pattern is the one behind a stack, a queue, a sorted chain built as values arrive, and every layer of a skiplist. It is also the first half of every removal, because a removal is a join that skips a node.

[Editable diagram](diagrams/insertion-pointer-updates.svg)

![Diagram: The pattern](diagrams/insertion-pointer-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain grows by a join"] --> B["Head: one write, no walk"] --> C["Tail: one write if the tail is kept"] --> D["Middle: walk to the node before"] --> E["Two writes in the safe order"] --> F["A removal is the same writes reversed"]
```

</details>

## When to use it

- A new node at the front of a sequence, which is a stack push or a result list built backwards.
- A new node at the end of a sequence, which is a queue push and needs the tail reference to stay cheap.
- A new node at a position that is already known, which is an insert into the middle of a sequence.
- A new node in the place that keeps a sorted chain sorted, which is the same middle insert with a comparison for the walk.
- A whole chain spliced into another, which is the same two writes with the second chain's tail needed as well.

## Template implementation

The class below is the row's template. It keeps the head, the tail and the count, joins at the front and at the end, joins after a value with the two writes in the safe order, and counts the nodes visited and the references written.

```java
public final class InsertTemplate {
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

    public int size() {
        return size;
    }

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

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        writes++;
        head = node;
        if (tail == null) tail = node;
        size++;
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

    public boolean insertAfter(int target, int value) {
        Node before = head;
        while (before != null && before.value != target) {
            before = before.next;
            steps++;
        }
        steps++;
        if (before == null) return false;
        Node node = new Node(value);
        node.next = before.next;
        writes++;
        before.next = node;
        writes++;
        if (before == tail) tail = node;
        size++;
        return true;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (Node node = head; node != null && i < size; node = node.next) out[i++] = node.value;
        return out;
    }
}
```

## The three questions to answer before writing the join

1. Which node is the join written on? For a head insert it is the list's head reference; for a middle insert it is the node before the place, which the walk has to stop on; for a tail insert it is the last node, which the tail reference gives.
2. What is the new node's next reference, and is it written before anything is repointed at the new node? If it is not, the rest of the chain is lost and nothing raises an error.
3. Which other references change? A list with a tail has to move it when the join is at the end, and a doubly linked list has to move the previous reference of the node after the new one.

## What it does not promise

It does not make the walk cheaper: reaching a position still costs one step per node, and only the head and the tail are reachable without a walk. It does not sort, does not check for duplicates, and does not keep two lists that share a node apart. It says nothing about removal, which is the next row and the same writes in reverse.

## Where it is used

- Singly Linked List, the chapter's first lesson, uses the head insert and the middle insert for its append and its insert after.
- Doubly Linked List uses the same two joins with two extra writes for the previous references.
- Circular Linked List uses the tail join with no tail reference at all, because the node after the last node is the head.
- This row's lesson list and the three practice problems on its practice page.
