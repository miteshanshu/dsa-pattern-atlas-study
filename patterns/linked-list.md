# Linked List

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/01-stack-implementation.md) | [Root](../README.md)

## Central idea and why it works

A linked list stores each value in its own node and joins the nodes with references. There is no block and no index arithmetic, so reaching the k th node costs k steps, and changing the structure at a node already in hand costs a fixed number of link writes.

The trade is the exact opposite of an array's. Nothing is ever copied, because nothing is ever contiguous, and every value pays for its own node. A structure built on a chain is therefore cheap wherever the change happens at the node in hand, and expensive wherever it has to find that node first.

![Diagram: Nodes joined by links](diagrams/linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nodes joined by links"]
 A --> B["The head is the entry"]
 B --> C["Insert and remove are writes"]
 C --> D["No copying, one node each"]
```

</details>

## Recognition and preconditions

Use a chain when the structure changes at positions that a walk already holds, when the values must not move, or when the size is unknown and a growth copy is unacceptable.

- The entry point has to be a reference the structure owns, usually a head, or the chain becomes unreachable.
- Every link that is overwritten has to be saved somewhere first, or the rest of the chain is lost.
- The end of the chain is a reference that is nothing, and every walk has to stop on it.
- A node in the middle cannot be removed without a reference to the node before it, which is what a doubly linked chain adds.

## Template implementation

The template is the stack's push from this chapter: a new node in front of the head, which is two writes and no walk.

```java
    public void push(int value) {
        head = new Node(value, head);
        writes += 2;
        nodes++;
        size++;
    }
```

## Complexity and when to choose it

Reaching the k th node is linear in k. Inserting or removing at a node in hand is constant, and so is a change at either end when the structure keeps a reference to it. The space is one node per value, which is more than an array's slot and never needs a copy.

Choose a chain when the structure changes in the middle, when the nodes have to stay where they are because something else points at them, or when the size is unknown and grows one value at a time. Choose an array when the access is by index and the values are read in order.

## Where it goes wrong

- Overwriting a link before saving what it pointed at, which loses the rest of the chain.
- Forgetting to move the head on a removal at the front, which leaves the removed node reachable.
- Walking past the end because the loop tests the wrong reference, which is the most common null failure in this chapter.
- Keeping a tail reference and forgetting to update it when the last node is removed.
- Assuming a chain can be indexed, which turns every access into a walk and hides a linear cost inside a loop.
