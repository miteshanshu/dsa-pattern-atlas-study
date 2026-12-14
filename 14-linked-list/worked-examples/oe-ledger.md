[Linked List](../README.md) | [Repository root](../../README.md)

# The lesson chain, write by write

## The chain

Seven nodes: two, one, three, five, six, four, seven. Counting from one, the odd positions are the first, third, fifth and seventh, holding two, three, six and seven. The even positions are the second, fourth and sixth, holding one, five and four.

The answer is two, three, six, seven, one, five, four.

## Two chains

Three steps of two writes each. The first links two to three and one to five. The second links three to six and five to four. The third links six to seven and four to nothing, because the node after seven does not exist. Then the join: seven points at the saved even head, one.

Seven link writes, one pass, and nothing remembered beyond the two pointers and the saved head.

## Collect then relink

First pass fills an array of seven places: two at zero, three at one, six at two, seven at three, one at four, five at five, four at six. Second pass relinks it: six links plus the closing null, seven writes.

Two passes, seven link writes, seven remembered references.

## Move the values

Read the seven values out, reorder them to two, three, six, seven, one, five, four, then write them back into the same seven nodes in that order. No link is touched.

Two passes, seven value writes, no link write.

![Diagram: The same seven nodes at three prices](../diagrams/oe-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven nodes, four odd"]
 A --> B["One pass, seven writes"]
 B --> C["Two passes, seven writes"]
 C --> D["Two passes, seven value writes"]
 D --> E["No node is copied"]
```

</details>

## What the numbers say

- One pass and seven link writes is two chains, and the join is one of the seven.
- Two passes and seven link writes is collect then relink, and the array is what makes the relink arithmetic simple.
- Two passes and seven value writes is move the values, and every link stays where it was.

Every route holds the same seven nodes in the same order. What separates them is where the order comes from and whether the links or the values carry it.
