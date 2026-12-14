[Linked List](../README.md) | [Repository root](../../README.md)

# Copying with a map of pairs

## The problem with one pass

The copy of a node is easy: read the value, make a node. The random link is the hard part, because at the moment the walk stands on a node, the node its random link points at has not necessarily been copied yet, and nothing in the chain says which copy belongs to which original.

A map answers both halves of that. While the first walk copies, it also records the pair: this original node, that copy node. Once the walk is over, every original has a copy, so every random link can be resolved by asking the map.

## The two passes

The first pass makes one copy per original and puts the pair in a map keyed by the original node. The second pass stands on each original again, takes its copy out of the map, and writes two links: the copy's next is the copy of the original's next, and the copy's random is the copy of the original's random. Both reads are the same lookup, so a random link needs no special case.

That is two passes and two writes per node, which is ten writes on the five node lesson chain, with five remembered pairs.

![Diagram: Two passes and a map of pairs](../diagrams/cl-route.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk once, copy each node"]
 A --> B["Map original to copy"]
 B --> C["Second walk wires next"]
 C --> D["Random read from the map"]
 D --> E["Two passes, ten writes"]
```

</details>

## Why the identity is the key

The map is keyed by the original node itself, not by its value and not by its position. Values repeat in a chain like this and positions are not what a random link holds: a random link holds a reference. Keying by reference means the lookup answers exactly the question asked, with no second structure and no counting.

It also means the map holds one entry per node, which is the extra space the route costs. On a chain of a million nodes that is a million entries, which is the honest price of the second pass.

## What the tests pin down

- The shape of the copy matches the original on the lesson chain and on two hundred random chains.
- No node of the copy is a node of the original, and no random link of the copy points into the original.
- The two passes and ten writes are asserted as numbers, so a route that quietly walks a third time fails.
- A single node whose random link points at itself copies to a node pointing at itself.
- An empty chain copies to nothing.

## When to choose it

Choose the map route when the chain is short enough that one entry per node is cheap, which is almost always in an interview. It is the route to write first because it is the easiest to get right, and the one to name when the interviewer asks what the copy costs in memory.
