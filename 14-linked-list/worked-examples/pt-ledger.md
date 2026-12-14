[Linked List](../README.md) | [Repository root](../../README.md)

# The lesson chain, write by write

## The chain

Six nodes, one, four, three, two, five and two, with x of three. Reading them in order, the small ones are the one, the two and the last two, and the rest are the four, the three and the five.

The answer is one, two, two, four, three, five.

## Two dummies

Six attachments, one per node: the one, the two and the last two go to the small tail, the four, the three and the five to the big tail. Then the join, the small tail's next set to the big part's first node, and the close, the big tail's next set to nothing.

Eight link writes, one pass, and the two dummy nodes are dropped at the end.

## Count then place

First pass counts three small nodes. Second pass writes the six nodes into an array: the one at zero, the two at one, the last two at two, the four at three, the three at four, the five at five. Third pass relinks the array: five links plus the closing null, six writes.

Three passes, six link writes, six remembered references.

## Move the values

Read the six values out, partition them into one, two, two and four, three, five, then write them back into the same six nodes in that order. The links are never touched, so the chain's shape is exactly what it was.

Two passes, six value writes, no link write.

![Diagram: The same six nodes at three prices](../diagrams/pt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six nodes, x is three"]
 A --> B["One pass, eight writes"]
 B --> C["Three passes, six writes"]
 C --> D["Two passes, six value writes"]
 D --> E["No node is copied"]
```

</details>

## What the numbers say

- One pass and eight link writes is two dummies, and the two extra writes are the join and the close.
- Three passes and six link writes is count then place, and the array is what makes the relink shorter.
- Two passes and six value writes is move the values, and the chain's links are untouched.

Every route holds the same six nodes and the same order. What separates them is whether they move links or values, and what they remember to do it.
