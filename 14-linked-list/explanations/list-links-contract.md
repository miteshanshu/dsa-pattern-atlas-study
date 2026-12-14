[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

The lesson class has one static build call, three reading calls and six changing calls. The reading calls are size, sum forward and sum backward. The changing calls are add first, add last, insert after, insert before, remove node and move to front, and a seventh call removes the first node holding a given value by walking to it and then calling remove node.

Every changing call answers the node it made or the list it changed, and the head and the tail of the list are readable after the call.

## What it refuses

A null node is refused by insert after, insert before, remove node and move to front, with an exception and no write at all. That is the only refusal, because every other case has an answer: an empty list answers size and both sums with zero, an add first or add last on an empty list makes a one node list, and a removal of the only node leaves an empty list with both ends nothing.

Moving the node that is already at the head is not a refusal. It is a no op, and the counters stay at zero, which the demo prints as its own line.

## What the counters mean

The counters describe the last call on that object and nothing else. Steps counts the nodes visited, saves counts the references read into a local variable before a field was overwritten, and writes counts the pointer fields assigned, including the head, the tail and the size field of the list.

A reading call has zero writes and zero saves. Add first and add last have zero steps and three writes. Insert after and insert before have zero steps, one save and four writes. A removal has two saves and two writes. A move to the front has two saves, six writes and no step. A remove by value adds one step per node walked before those two saves and two writes.

## What it does not touch

The build call copies the given values into fresh nodes, so the caller's array is never changed, and no call shares a node with a list built by an earlier call. The tests check that a caller's array comes back unchanged.

The lesson does not clear a removed node's own references. A caller who kept the node can still walk from it, and the node's value is still there. The page says so because a reader who expects a cleared node would be wrong about what the code does.

## What the answer does not depend on

The forward and backward sums agree whatever order the values were added in, because both walks read the same nodes. The size field, the node count and the walk length agree after every call, which the tests check by walking rather than by trusting the field.

## What it does not promise

It does not promise a running time beyond the walk a call performs. A change at a node in hand is constant; a change at a value or a position pays one step per node first.

It does not promise that the list is faster than a singly linked one. Every change writes twice as many fields, and every node carries one more reference.

![Diagram: The contract](../diagrams/list-links-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Null node refused"] --> B["Counters of the last call"] --> C["Head and tail fields counted"] --> D["Caller values unchanged"] --> E["Removed node not cleared"]
```

</details>
