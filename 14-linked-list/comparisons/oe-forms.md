[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to reorder by position

## The three routes

- Two chains walk the chain once with an odd pointer and an even pointer, then join. One pass, seven link writes, nothing remembered.
- Collect then relink reads the nodes into an array by parity and relinks. Two passes, seven link writes, one reference per node.
- Move the values reads the values out, reorders the values, and writes them back. Two passes, no link write, one value per node.

## The numbers on the lesson chain

The chain is seven nodes, two, one, three, five, six, four and seven, and every route answers two, three, six, seven, one, five, four.

- Two chains: one pass, seven link writes, nothing remembered.
- Collect then relink: two passes, seven link writes, seven remembered references.
- Move the values: two passes, no link write, seven value writes, seven remembered values.

![Diagram: Three routes to the same order](../diagrams/oe-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Two chains"]
 B --> C["Collect then relink"]
 C --> D["Move the values"]
 D --> E["Same order, different cost"]
```

</details>

## Reading the numbers

The two chain route and the relink route write the same seven links, because the answer needs the same six links plus the closing null either way. What separates them is where the order comes from: two pointers that walk the chain, or an array that was filled by index. The array costs a pass and one reference per node, and buys an easier relink.

The value route is the odd one: it writes nothing to a link, so the chain's shape never changes and only the values move. That is right when the nodes are shared and wrong when the answer is supposed to be the same nodes in a new order of links.

## Which one to write

Write two chains. It is one pass, it needs two references, and the only case to get right is the stopping condition, which is what makes an odd count work. Name the array route as the one that trades memory for simpler arithmetic, and the value route as the one that leaves the links alone.
