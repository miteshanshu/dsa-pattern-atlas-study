[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to partition a chain

## The three routes

- Two dummies build both parts in one walk and join them. One pass, eight link writes, nothing remembered.
- Count then place counts the small nodes, writes every node into an array at its index, and relinks. Three passes, six link writes, one reference per node.
- Move the values reads the values out, partitions the values, and writes them back into the nodes. Two passes, no link write, one value per node.

## The numbers on the lesson chain

The chain is six nodes, one, four, three, two, five and two, with x of three. Every route answers one, two, two, four, three, five.

- Two dummies: one pass, eight link writes, nothing remembered.
- Count then place: three passes, six link writes, six remembered references.
- Move the values: two passes, zero link writes, six value writes, six remembered values.

![Diagram: Three routes to the same order](../diagrams/pt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Two dummies"]
 B --> C["Count then place"]
 C --> D["Move the values"]
 D --> E["Same order, different cost"]
```

</details>

## Reading the numbers

The two dummy route is the cheapest in passes and memory and the most expensive in link writes, by exactly two: the join to the big part and the close of the big tail. Those two writes are what a stable partition costs.

Count then place trades passes and memory for a shorter relink, and the relink is shorter only because the array already holds the order. Move the values trades links for values: the chain's shape never changes, which is right when the nodes are shared with something else and wrong when the answer is supposed to be a rearrangement.

## Which one to write

Write two dummies. It is one pass, it needs two nodes, and it has one case to get right, which is the join. Say what it costs, and name the other two as the routes that trade memory for passes or links for values.

The one route not on this page is the in place splice: it is correct, and it needs a boundary that has to be found again after every move, which is the search two dummies remove.
