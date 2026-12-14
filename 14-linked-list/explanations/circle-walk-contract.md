[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

The lesson class has one static build call, two reading calls and four changing calls. The reading calls are size and sum. The changing calls are insert after, remove after and rotate, and the static turn based removal builds its own circle and answers the order in which the nodes left.

Every changing call answers the node it made or removed, or nothing when it only moves the head, and the head and the size are readable after the call.

## What it refuses

A null node is refused by insert after and by remove after, with an exception and no write at all. A removal on an empty circle is refused for the same reason.

An empty circle is not refused by anything else: size and sum answer zero in no steps, a rotation does nothing, and a build call with no values makes an empty circle whose head is nothing.

## What the counters mean

The counters describe the last call on that object and nothing else. Steps counts the nodes visited and writes counts the next fields assigned, the head field of the list included.

A reading call has zero writes. An insert has two writes and no step. A removal has one write, or two when the head moves, and no step. A removal of the only node has one write. A rotation has one write and a walk of the size minus the shift, and a rotation whose shift is a multiple of the size has neither.

## What it does not touch

The build call copies the given values into fresh nodes, so the caller's array is never changed. The lesson does not clear a removed node's next reference, so a caller who kept the node can still walk from it.

## What the answer does not depend on

The sum is the same whatever node the circle starts from, because a full walk visits every node once. The size field and the number of nodes agree after every call, which the tests check by walking rather than by trusting the field.

## What it does not promise

It does not promise a running time beyond the walk a call performs: a rotation and a removal at a position cost one step per node before the writes.

It does not promise that the circle is safe for a reader who walks it without a count. A reader who writes the straight list loop will hang, and the page says so.

![Diagram: The contract](../diagrams/circle-walk-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Null node refused"] --> B["Counters of the last call"] --> C["Head field counted"] --> D["Removed node not cleared"] --> E["Empty circle answered"]
```

</details>
