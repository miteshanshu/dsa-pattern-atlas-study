[Linked List](../README.md) | [Repository root](../../README.md)

# Five readings of one list

## One question, five answers

The question is what a list looks like after a change, and the lesson answers it five ways: a traversal that only reads, a copy into an array, a prepend, an insert after a node, and a reverse. The first two never write a link, the next two write one and two links, and the last writes one link per node.

## The traversal

Size and sum follow the next reference from the head until it is nothing, and they never write. On the five node list that is five steps, no save and no write, and the answer is five nodes and the value fourteen. A traversal is the cheapest thing a list can do, and it is the operation every other one is built on.

## The array copy

An array needs its length before it exists, so the copy walks twice: once to count and once to fill. It writes nothing into the list and it allocates one array of n values. It is the reading the tests and the references use, because an array can be compared in one call.

## The prepend

A prepend makes a node and points it at the old head. There is no walk at all, one write, and the head changes. It is the only insert that costs nothing in steps, which is why a stack built on a list pushes at the head.

## The insert after a node

An insert after a node saves that node's next reference, points the new node at the saved node, and then points the node at the new node. One save and two writes, and no walk, because the node is already in hand. It is the operation that shows why a save comes before a write.

## The reverse

A reverse keeps two references, the previous node and the current one, and turns one link per node while it moves both forward. On the five node list that is five steps, five saves and five writes, and the head changes to the old last node. It is the clearest case where the counters of the three kinds are equal.

## What the five share

All five answer for the same chain and all five agree with an array reference on six lists in the demo and two hundred random lists in the tests. What separates them is where the cost sits: the traversal pays in steps, the prepend pays in a node, the insert pays in a save and two writes, and the reverse pays one of each per node.

![Diagram: Five readings](../diagrams/list-walk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Traversal: read only"] --> B["Array copy: no links"] --> C["Dummy head: fixed front"] --> D["Three pointers: reverse"] --> E["Same list, other cost"]
```

</details>

## When to reach for which

Reach for a traversal when the question is about values and not about shape. Reach for a prepend when the front is where the work happens, and for a dummy head when the front itself may be removed. Reach for the three pointer reverse when the order has to change and no new nodes are wanted. The array copy is for tests and for callers who need indexing.
