[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- Reverse answers the new head after turning the whole chain round.
- Reverse from a segment answers the head after turning one range of positions round and joining it back at both ends.
- Reverse in groups answers the head after turning each full group of a given size round and leaving the short leftover in its order.
- Reverse by values answers the head after moving values rather than links.
- To array, size, head, steps, writes, value writes and the reset answer the state.

## What it refuses

Reverse from a segment refuses a left position below one, a right position past the size, and a right position before the left one, before any node is visited. Reverse in groups refuses a group size below one. Every other call accepts any chain: the empty chain reverses to nothing in no step, and a segment of one node is accepted and changes no value.

## What the counters mean

A step is a node visited, including the nodes walked past before a segment starts and the nodes read to measure a group. A write is a next reference assigned, so a segment that is not at the head costs one write to join it in front and one to join its tail back. A value write is a value assigned into a node, and it is counted apart because the by-values form writes no link at all.

![Diagram: The contract](../diagrams/rev-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["reverse answers the new head"]
 A --> B["Empty chain answers nothing"]
 B --> C["Each node is rewired once"]
 C --> D["Old head becomes the tail"]
 D --> E["No node is created"]
```

</details>

## What it does not touch

The whole-chain reversal, the segment reversal and the group reversal create no node and change no value: they only repoint next references, and the size stays the same. The by-values form changes no link and changes every value it moves. No call sorts, copies the nodes, or keeps a second chain, and no call leaves a node pointing at itself.

## What the answer does not depend on

The values can be anything an integer can be, including duplicates and negatives, and a chain of repeated values reverses to the same values in the same order. The segment call depends on the positions being inside the chain, and the group call depends on the group size being at least one. Nothing checks that the chain is not circular, and a circular chain would make every call here loop for ever.

## What it does not promise

It does not promise a reversal cheaper than a walk, a chain that other references still see in the old order, or an online verdict for any practice problem.
