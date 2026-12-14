[Linked List](../README.md) | [Repository root](../../README.md)

# What the removal promises

## The range of n

The operation is defined for n from one to the length of the chain, counting nodes from the end. n equal to one means the last node, and n equal to the length means the head.

Outside that range the operation has no answer. A chain of length three with n equal to four asks for a node that does not exist, and a route that walks anyway removes something else or nothing. The tests stay inside the range, and a caller that cannot promise it must check first.

## Nodes, not values

The count is over nodes. A chain of one, two, one, two, one with n equal to two drops the second node from the end, which is a two, and the answer is one, two, one, one. Duplicate values do not collapse, and the node identity is what moves.

## The chain is relinked

The route returns the new head and changes one reference inside the chain. The nodes themselves are not copied and their values are not written. A caller that still needs the old chain needs its own copy first, which is what the lesson code does with a copy before each route runs.

That is also why the value route exists as a contrast: it writes a new node per survivor and leaves the input untouched, which is a different promise with a different cost.

## The empty answer

A single node chain with n equal to one leaves nothing. The route returns null, and the caller must accept an empty chain as a normal answer rather than an error.

![Diagram: What the operation promises](../diagrams/rn-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n counts nodes from the end"]
 A --> B["n equal to length removes the head"]
 B --> C["n equal to one removes the tail"]
 C --> D["The chain is relinked, not copied"]
```

</details>

## What is not promised

The route says nothing about the node that was dropped. It is not cleared, not freed and not marked; it is simply unreachable from the returned head, and anything else that still holds it keeps it alive. In Java that is the garbage collector's business, and the lesson does not pretend otherwise.

The route also says nothing about time beyond the count: the gap route is one pass and about two moves per node, the two-pass route is two passes and about two moves per node, and both are linear in the length.
