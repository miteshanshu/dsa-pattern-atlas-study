[Linked List](../README.md) | [Repository root](../../README.md)

# Reading the order first

## The idea

The two chain route builds the answer as it walks. A second route reads first: walk the chain once and write each node into an array at the place it will occupy, then relink the array from the front.

The place is known from the position alone. A node at an odd position goes to the next free place in the first part, whose size is half the count rounded up; a node at an even position goes to the next free place after it. When the array is full, it is already in the answer's order, and relinking it is one write per node.

## The route

Two passes: one to fill the array by parity, one to relink it. Seven link writes on the seven node lesson chain, which is six links plus the closing null, and one remembered reference per node.

The array is what the route buys: the placement rule is a single index arithmetic step per node, with no second pointer to advance and no join to make. It is also what it costs: memory that grows with the chain, which the two chain route does not spend.

![Diagram: Fill the array, then relink](../diagrams/oe-relink.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read nodes by parity"]
 A --> B["Place them in an array"]
 B --> C["Relink the array in order"]
 C --> D["Two passes, one array"]
```

</details>

## Where the index arithmetic comes from

With a count of n, the first part holds the positions one, three, five and so on, which is (n + 1) / 2 of them. That is the index where the second part starts, so an odd position writes at a counter that begins at zero and an even position at a counter that begins there.

Getting that starting index wrong is the mistake this route invites: a count of seven needs four places in the first part, and starting the second part at three would overwrite the fourth odd node.

## What the tests pin down

- The order matches the two chain route and the oracle on the lesson chain and on two hundred random chains.
- Two passes, seven link writes and seven remembered references, asserted as numbers.
- The node count is unchanged and the same nodes are reused.
- An empty chain answers nothing rather than an index out of range.

## When to choose it

Choose it when the order is needed as an array for another reason, or when the chain is short enough that the memory does not matter and the simpler relink is worth it. For a chain on its own it is a pass and an array more than two pointers, so it is the route to name and set aside.
