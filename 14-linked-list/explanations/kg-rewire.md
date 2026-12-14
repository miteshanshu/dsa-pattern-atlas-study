[Linked List](../README.md) | [Repository root](../../README.md)

# The sentinel that joins a group for free

## Four references, one of them borrowed

Reversing a group means pointing every node in it at the node behind it. The first node of the group has no node behind it inside the group, so the route has to decide what goes there, and that decision is what makes this rewiring different from a whole chain reversal.

A whole chain reversal starts the "behind" reference on nothing, because the chain's first node becomes its last and nothing follows it. A group is not the end of the chain: something follows it, and that something is the node after the group.

So the route starts "behind" on the node after the group. That node is not part of the group and is never written; it is only the first value of a reference that the group's old first node ends up holding.

![Diagram: Save, point back, step on](../diagrams/kg-rewire.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Save the node after"]
 A --> B["Point each node back"]
 B --> C["Group start joins next"]
 C --> D["No node is lost"]
```

</details>

## The walk, one node at a time

- Hold the node after the group, which is where the group's old first node must end up pointing.
- Start on the group's first node and keep a reference to it, because it becomes the group's last node and the node before the group has to point at the group's new first node.
- For every node in the group: save its next reference, point it at the reference held behind, move the behind reference onto it, and move onto the saved next reference.
- Stop when the node is the node after the group, which is the same test as running out of group.
- Point the node before the group at the group's last node, which is the last value the behind reference held.

Every node in the group is written once, and the node before the group is written once. That is k plus one writes per group, and it is why the in place route's write count on the lesson chain is eight: three nodes in each of two groups, plus one join for each.

## Why no node is lost

Two references are saved before anything is written, and each of them is the only way to something.

The node's next reference is the only way to the rest of the group, so it is saved before the node is pointed backwards. The node before the group is not saved at all, because nothing writes it until the end, and the group's first node is kept in its own reference because the join at the near end needs it.

The far end needs no join because of the borrowed reference. The group's old first node already points at the node after the group by the time the walk finishes, so the chain is continuous there without another write.

## Why the near end cannot be left for later

The node before the group still points at the group's old first node while the group is being rewired. That node is now the group's last node, and it points forwards at the node after the group. A route that moved on to the next group without writing the near end would leave the chain pointing at the last node of a reversed group, which is the same as losing the group's order and, worse, pointing backwards into the group from outside it.

That is why the near end write is part of the group's work rather than a cleanup at the end. It is one write, and it happens before the route looks for the next group.

## What the references are

- The node before the group, held across the whole group and written once at the end.
- The node after the group, borrowed as the first value of the behind reference.
- The behind reference, which walks the group and ends on its new first node.
- The node being rewired and the next node saved from it, which are two more references in the loop body.

That is constant space: five references whatever k is, where the stack route holds k references and the recursion holds a frame per group. The cost of that saving is the second walk over each group, which the [note](../notes/19-reverse-nodes-in-k-groups.md) measures.
