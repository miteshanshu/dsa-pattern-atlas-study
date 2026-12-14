[Linked List](../README.md) | [Repository root](../../README.md)

# Three routes and their costs

## The measured numbers

On the five node chain one, two, three, four, five, the demo prints these numbers and the tests assert them. All three routes answer one, five, two, four, three.

- Split and merge in place: ten moves, seven writes, and no allocation at all.
- Copy the values out and rebuild: ten moves, five writes, and five new nodes.
- Count, cut, push the back half and merge from a stack: twelve moves, five writes, and two references held.

![Diagram: Three routes on one chain](../diagrams/ro-compare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five nodes, one order"]
 A --> B["Split: 10 moves, 7 writes"]
 B --> C["Array: 10 moves, 5 writes"]
 C --> D["Stack: 12 moves, 5 writes"]
 D --> E["Only the split allocates nothing"]
```

</details>

## The number that surprises

The in place route writes more than either copying route: seven writes against five. The reason is that every merge step writes two references, one from each side, and the cut and the reversal write three more between them, while a rebuild writes one reference per node.

So the in place route does not win the write count. It wins the allocation count, which is the only thing it was ever meant to win: nothing is created and nothing is copied.

## The even chain

On four nodes the split route costs eight moves and seven writes, and the stack route costs ten moves and five writes.

The writes stay at seven because the same three steps happen with one node less in the back half and one pair less in the merge, so the two changes cancel.

## The edges, measured

- One node: no moves, no writes, the chain handed back as it arrived.
- An empty chain: the same, with the empty chain as the answer.
- Two nodes: three moves and four writes, because the cut, the reversal and both merge writes still happen.

## Choosing between them

- Use the split route when the chain may be rewritten and nothing may be allocated.
- Use the array route when the values are cheap to copy and a new chain is acceptable.
- Use the stack route when the length is worth counting anyway and half the chain may be held.
- Never merge without cutting first, which is the one mistake that produces a loop instead of an answer.
- Never walk the result to check it without a bound, because a mistake here does not answer wrong, it never answers.

## What all three share

All three are linear in the length and all three need the back half in reverse order, either by reversing it in place, by reading the values backwards, or by popping a stack.

The comparison is about which resource is being saved: references, values, or memory. On a short chain none of the three is visibly better, which is why the row prints the numbers instead of picking a winner.
