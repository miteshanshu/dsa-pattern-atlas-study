[Linked List](../README.md) | [Repository root](../../README.md)

# Three routes and their costs

## The measured numbers

On the seven node lesson chain, one, two, three, four, three, two, one, the demo prints these numbers and the tests assert them.

- Array: seven moves, three comparisons, no writes, and a copy of all seven values.
- Stack: fourteen moves, three comparisons, no writes, and three references held.
- Reversed half: twenty-two moves, eight writes, four comparisons, and nothing held.

All three answer true.

![Diagram: Three routes on one chain](../diagrams/cp-compare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven nodes, one middle"]
 A --> B["Array: 7 moves, 3 comparisons"]
 B --> C["Stack: 14 moves, 3 comparisons"]
 C --> D["Reversed half: 22 moves, 4 comparisons"]
 D --> E["Only the last keeps no storage"]
```

</details>

## The comparison that surprises

The reversed half route spends one more comparison than the other two, not fewer. The reason is the middle node: the second half starts at the middle on an odd length, so the walk compares that node with itself.

The array and stack routes both stop when the pointers meet in the middle and never pair a node with itself. That is the one comparison the in place route pays for its constant space.

## The even chain changes the middle, not the shape

On six nodes, one, two, three, three, two, one, the reversed half route costs eighteen moves, six writes and three comparisons. The two halves come out the same length there, so no node is compared with itself and the comparison count matches the other routes.

Dropping the restore on that chain leaves three writes, which is the first reversal alone.

## The edges, measured

- A single node: four moves, two writes, true. The reversal and the restore are each one write.
- Two equal nodes: two writes, one comparison, true.
- Two different nodes: false on the first comparison, with no walk of a half at all.
- The broken chain, one, two, three, four, two, one: false on the third comparison, which is the pair that differs.

## Choosing between them

- Use the array route when the values are cheap to copy and the chain must not change.
- Use the stack route when half the chain may be held and the length is worth counting anyway.
- Use the reversed half route when space must stay constant, or when the reversed half is wanted afterwards.
- Restore the chain whenever the caller expects it unchanged.
- Never compare a chain with a copy of itself, which answers true for any chain at all.

## What all three share

All three are linear in the length, all three answer by value and not by node identity, and all three stop early on a mismatch, so the worst case is the full length and the best case is the first pair.

The comparison is about where the constant is spent: on a copy of the values, on half a copy of the references, or on rewriting half the chain twice.
