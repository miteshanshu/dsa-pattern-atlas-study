[Linked List](../README.md) | [Repository root](../../README.md)

# What each route keeps outside the chain

## Three storage bills

All three routes answer the same question and all three are linear in time. They differ in what they keep while they work.

- The array route copies every value, so it keeps seven ints on the lesson chain and pays seven moves to fill them.
- The stack route counts the chain and pushes the first half, so it keeps three node references on the same chain and pays fourteen moves in all.
- The reversed half route keeps two pointers and a counter, and pays twenty-two moves and eight writes.

The third bill is the only one that does not grow with the chain. The first two grow with the chain, at one value per node and at one reference per node of the first half.

![Diagram: What each route keeps](../diagrams/cp-space.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array keeps every value"]
 A --> B["Stack keeps half of them"]
 B --> C["Reversed half keeps nothing"]
 C --> D["But it rewrites the chain"]
 D --> E["Restoring pays the writes twice"]
```

</details>

## The writes

Only one of the three routes writes to the chain. Copying the values reads and never writes, and the stack route reads twice and never writes.

The reversed half route writes one next reference per node of the second half, and it writes them again to restore. On the odd chain that is four and four, eight in total; on the even chain three and three, six in total, and dropping the restore leaves three.

So the constant space route is also the route that changes the data structure while it answers. That is not a defect, it is the trade, but it has to be said out loud because a caller who receives the chain afterwards receives it reversed unless the route put it back.

## When the restore is worth its writes

- Restore when the chain belongs to the caller and the answer is the only thing that was asked for.
- Skip the restore when the reversal is wanted, as in a route that reverses the second half and then merges the two halves, which is the next row of this chapter.
- Restore before any comparison that expects the original order, including a second check with a different route.

## What the storage really costs

Constant space matters when the chain is long and memory is not free, which is the reason the technique exists. On a chain of a million nodes the array route keeps a million values and the stack route half a million references, while the reversed half route keeps two pointers.

On a chain of seven nodes the difference is invisible and the copying routes are plainly cheaper. The row states both, because the choice depends on which of the two costs the caller is paying: the extra moves, or the extra memory.
