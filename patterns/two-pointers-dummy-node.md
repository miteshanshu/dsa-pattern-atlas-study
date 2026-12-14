# Two Pointers with a Dummy Node

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/13-merge-two-sorted-lists.md) | [Root](../README.md)

## Central idea and why it works

A dummy node is a placeholder placed in front of a chain that does not exist yet. Its only job is to give the first real write a target, so the write that places the first node is the same kind of write as every later one.

Two pointers read, one pointer writes. The two reading pointers walk the two inputs and each moves only when its node is taken. The writing pointer is the tail of the answer, and it always names the last node placed. Starting it on the dummy means the answer needs no head variable and no branch that exists only for the first node.

## Recognition and preconditions

Use this when a chain is being built from other nodes and the first node has no predecessor.

- Every input must be a chain that ends. Two pointers that walk a loop never finish.
- The inputs must already be in the order the answer needs, or the comparison has nothing to decide.
- The nodes must be reusable. This technique relinks the nodes it is given; a caller that needs the inputs intact needs a copying form instead.
- The dummy's value must never be read. It is a placeholder, and the answer starts at its next reference.

![Diagram: Two pointers with a dummy node](diagrams/two-pointers-dummy-node.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Make a dummy node"]
 A --> B["tail starts at the dummy"]
 B --> C["Attach the smaller head"]
 C --> D["Advance only that chain"]
 D --> E["Link the survivor"]
 E --> F["Return dummy.next"]
```

</details>

## Template implementation

```java
    public static Node merge(Node a, Node b) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (a != null && b != null) {
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }
```

The compiled class that owns this method is native/merge-template/MergeTemplate.java in the linked-list chapter, and the block above is an exact excerpt of it.

## Invariant and proof

Before each turn, `dummy.next` through `tail` holds the nodes taken so far in their final order, that chain is sorted, `tail` is its last node, and the two reading pointers name the first untaken node of each input. A turn attaches the smaller head and moves only that pointer, so the prefix stays sorted and both pointers still name first untaken nodes. When a pointer runs out, the other chain is sorted and its head was just compared and not taken, so its head is at least `tail`'s value and the whole remainder belongs after `tail`. One reference places it.

## Detailed dry run

One, two, four and one, three, four. The heads are both one; the left is taken because the comparison is `<=`. Then two against one takes the right one, two against three takes the left two, four against three takes the right three, four against four takes the left four, and the right chain's last four is attached by the survivor link. Five comparisons, six writes, five turns, answer one, one, two, three, four, four.

## Where it is used

The linked-list chapter uses it for merging two sorted chains. The same shape builds a reversed chain, a filtered chain, or a chain assembled from several sources: any place where the answer has no node until the first one is chosen.
