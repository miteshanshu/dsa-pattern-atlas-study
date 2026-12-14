[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one list

## The list

The list starts empty. Five values are added at the tail, in the order three, one, four, one, five, and the result is the chain three, one, four, one, five with its last next reference pointing at nothing. The list keeps a head, a tail and a count of five, and building it costs four writes, because the first node writes no node field.

## The first node

The first node leaves. There is no previous node, so the reference that changes is the list's own head: it takes the second node, one. No node is visited, because the node leaving is the one already in hand, so the call reports 0 steps and 1 write. The chain reads one, four, one, five and the tail is still five.

## The first match of a value

The value four leaves. The walk starts at the head with previous nothing and current on the first node. It visits one, which is not four, so previous moves to it and current moves on; it visits four, which is the match, and stops. Two nodes visited, and the write is previous.next taking current.next, which is the five. The chain reads one, one, five, the count is three, and the call reports 2 steps and 1 write with no saved reference.

## Every match of a value

The value one leaves twice. The walk visits one, which matches, so it saves that node's next reference, which is one, writes the list's head to it, and moves on to the saved node. That second one matches as well, so it saves its next reference, which is five, writes previous.next, which is the head again because there is still no previous node, and moves to five. Five does not match, so previous becomes five and the walk ends. Three nodes visited, 2 writes, 2 saves, and the chain reads five.

## A position counted from zero

On a fresh copy of the same five node list, position zero leaves. The count stops before any move, so the walk costs 1 step rather than 0, and the write is the head, so the chain reads one, four, one, five. Then position three of the four node chain leaves: the walk counts to the node before the place, which is 4 steps, and the write is that node's next reference, which takes the last node. The chain reads one, four, one.

## A run of duplicates

On the list one, one, two, three, three, three the walk compares each node with the node before it. It visits the first one, which has no predecessor, so nothing happens; it visits the second one, which equals its predecessor, so it saves its successor and the predecessor skips it, and the walk stays on the same predecessor; it visits two, which differs, so previous moves on; then three, three and three, with the first kept and the next two removed. Five nodes visited, 3 writes, 3 removals, and the chain reads one, two, three. The walk ends after the last removal without visiting a node again, which is why the count is five rather than six.

![Diagram: The ledger](../diagrams/del-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build three, one, four, one, five"] --> B["Remove the first node"] --> C["Remove the value four"] --> D["Remove every one"] --> E["Remove a position"] --> F["Remove duplicates"]
```

</details>

## What the ledger says

Every number in the demo is a count of nodes visited and references written, and the shape of the cost is the place of the removal. The head is one write and no walk. The first match is one write and a walk that stops on it. Every match is one write per removal plus one saved reference per removal, because the walk continues. A position is the same one write with a count instead of a comparison, and a run of duplicates is the same saved reference used on a comparison with the predecessor.
