[Linked List](../README.md) | [Repository root](../../README.md)

# Copying without a map

## The idea

The map route needs a second structure because the copy of a node is not reachable from the original. The interleaving route makes it reachable: put each copy directly after its original, so the chain becomes original, copy, original, copy, all the way down.

Now the copy of any node is that node's own next link, and the copy of a node's random target is the random target's next link. Both links can be wired with no lookup at all, because the neighbour relationship already carries the answer.

## Three passes

The first pass weaves: for each original, make a copy, put it after the original, and step to the next original. The chain is now twice as long and the copies sit in place. The second pass wires the random links: for each original, if it has a random link, its copy's random is the copy of that target, which is the target's next. The third pass splits: for each original, its next becomes its copy's next, and its copy's next becomes the copy of the next original.

Three passes, twenty five writes on the lesson chain: ten to weave, five to wire the random links, ten to split. Nothing is remembered, which is the whole point.

![Diagram: Weave, wire, then split](../diagrams/cl-interleave.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Weave a copy after each node"]
 A --> B["Copies sit in the chain"]
 B --> C["Wire randoms from neighbours"]
 C --> D["Split the two chains apart"]
 D --> E["Three passes, no map"]
```

</details>

## Why the split has to be exact

The split is where this route goes wrong, because the chain is one list while it is woven. The original's next has to be read before it is overwritten, or the walk steps into a copy and treats it as an original. Reading the copy, then the copy's next, then writing both links, keeps the two chains separate from the first node onward.

At the end, every original's next is the next original and every copy's next is the next copy, so the original chain reads exactly as it did before the weaving and the copy is a chain of its own.

## What it buys and what it costs

It buys memory: no map, no list, one node per copy and nothing else. It costs writes: twenty five against ten, because every node is touched in three passes and the split rewrites both chains.

The trade is worth it when the chain is long and memory is the constraint, and it is the answer to give when an interviewer asks for a copy in constant extra space. It is not worth it when the chain is short, because the map route is shorter to write and easier to check.

## What the tests pin down

- The shape of the copy matches, and the original's shape still matches after the split.
- Three passes and twenty five writes, asserted as numbers.
- No copy node is an original node, and every random link of the copy stays inside the copy.
- Two hundred random chains agree with the map route on every one of those checks.
