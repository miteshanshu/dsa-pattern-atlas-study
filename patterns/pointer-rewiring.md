# Pointer Rewiring

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/19-reverse-nodes-in-k-groups.md) | [Root](../README.md)

## Central idea and why it works

Rewiring is the act of changing what a next reference points at, one node at a time, without losing the nodes that come after. Every rewiring has the same three beats: save the reference that is about to be overwritten, write the new reference, then move on to the saved node.

What makes a rewiring inside a group different from a rewiring of a whole chain is where the first "behind" reference starts. In a group it starts on the node after the group, which is not part of the work at all. The group's old first node ends up pointing there, so the far end of the group is joined before the walk begins.

## Recognition and preconditions

Use this when the next references of a run of nodes have to be turned round, and the run sits inside a longer chain.

- The run's ends must both be known before the first write: the node before it and the node after it.
- The node after the run must be held before anything is written, because it is the only way to the rest of the chain once the run is turned.
- The node before the run must not be written until the run is finished, because it still points at the run's old first node.
- Each node inside the run is written exactly once, and nothing outside the run is written except its two ends.

![Diagram: Save, point back, step on](diagrams/pointer-rewiring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Save the next node"]
 A --> B["Point this one back"]
 B --> C["Step both forward"]
 C --> D["Join the ends"]
 D --> E["Nothing is copied"]
```

</details>

## Template implementation

The template is the group rewiring from the linked-list chapter. The node after the group seeds the behind reference, the group's first node is kept for the near end join, and the loop stops when it reaches the node after the group.

```java
    public KNode reverseGroup(KNode before, KNode groupEnd) {
        KNode after = groupEnd.next;
        KNode previous = after;
        KNode node = before.next;
        KNode groupStart = node;
        while (node != after) {
            KNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        before.next = previous;
        writes++;
        return groupStart;
    }
```

## Where it applies

- Turning round a run of nodes inside a longer chain, which is row 14.19 and problem 25.
- Any reversal whose ends are known rather than counted, such as a reversal between two given nodes.
- Splitting and rejoining a chain, where the join at each end is one write.
- A route that must not allocate, where the alternative is rebuilding the run from an array or a stack.

## Where it does not apply

- A whole chain reversal, where the behind reference starts on nothing and no far end join exists.
- A doubly linked chain, where each node also has a back reference and every write needs a partner.
- A chain that must not change, where the values have to be moved instead of the references.
- A run whose end is not known before the write, where the count has to happen first.

## What it costs

One write and one move per node in the run, plus one write to join the near end. The far end needs no separate write, because the borrowed reference already points there.

The space is constant: the node before the run, the node after it, the behind reference, and two references in the loop body. That is the whole reason to prefer it over a stack when the run is long, and it is the reason the in place route in row 14.19 can be slower in moves and still be the constant space answer.

## Related guides

- [Group reversal](group-reversal.md) is the count that decides which runs this rewiring is applied to.
- [Three-pointer technique](three-pointer-technique.md) is the same save, write and step without a borrowed sentinel.
- [Previous-next pointer updates](previous-next-pointer-updates.md) is the doubly linked version, where every write has a partner.
- [Node traversal and pointer manipulation](node-traversal-and-pointer-manipulation.md) is the plain vocabulary of a next reference.
