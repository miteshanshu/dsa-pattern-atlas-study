[Stack](../README.md) | [Repository root](../../README.md)

# The lesson stack, operation by operation

## The operations

Six operations against a stack whose array starts with a capacity of two: push three, push four, push five, pop, peek, push six.

## The array, one write at a time

- Push three. One write at index zero. Size one, capacity two.
- Push four. One write at index one. Size two, capacity two, which fills the block.
- Push five. The block is full, so it grows to four, copies two values and writes the new one at index two. Size three.
- Pop. No write. The size drops to two and the value read is five.
- Peek. No write. The value read is four.
- Push six. One write at index two, because the grown block has room. Size three.

Four writes, one growth, two copies, and a capacity of four for three values.

## The chain, one link at a time

- Push three. A node holding three, its link nothing, and the head pointing at it. Two writes.
- Push four. A node holding four whose link is the first node, and the head pointing at it. Two writes.
- Push five. The same again, in front of the node holding four. Two writes.
- Pop. The value read is five, and the head moves to the node holding four. One write.
- Peek. The value read is four, and nothing is written.
- Push six. A node holding six in front of the node holding four. Two writes.

Nine writes and four nodes, one of which the stack can no longer reach.

![Diagram: Six operations at two prices](../diagrams/st-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six operations, capacity two"]
 A --> B["Array 4 writes, 2 copies"]
 B --> C["Linked 9 writes"]
 C --> D["One growth"]
 D --> E["Same contents"]
```

</details>

## Where the counts come from

The array's four writes are the four pushes, because a push is one write and a pop and a peek write nothing. Its two copies are the two values that existed when the third push found the block full.

The chain's nine writes are two for each of the four pushes and one for the pop, and its four nodes are the four pushes, of which the last two are still reachable. The peek writes nothing in either structure, which is what makes it a read.

## What the same script does at scale

A hundred pushes followed by a hundred pops changes the sizes of the numbers without changing their shapes.

- The array makes a hundred writes, one per push, and copies a hundred and twenty six values across six growths. The capacity at the end is a hundred and twenty eight.
- The chain makes three hundred writes, two per push and one per pop, and holds a hundred nodes.

The array's writes did not grow with the copying, because a push is one write whatever happens. What grew is the copies, and they grew because the block doubles and every growth copies what is held at that moment.

## What the numbers say

- Four writes and two copies is the array on six operations, and the one growth is the only expensive moment.
- Nine writes and four nodes is the chain on the same six operations, with no expensive moment at all.
- A hundred writes and a hundred and twenty six copies is the array on two hundred operations, where the copying is larger than the pushing.
- Three hundred writes is the chain on the same operations, and it has nothing to compare with the copying because it never copies.
