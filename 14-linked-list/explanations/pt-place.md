[Linked List](../README.md) | [Repository root](../../README.md)

# Counting first, then placing

## The idea

The two dummy route builds the answer as it walks. A second route measures first: count how many nodes are below x, and that count is the index where the second part starts.

With that index known, every node has a destination. A small node goes to the next free place below the count, a big node to the next free place at or above it, and the walk writes references into an array rather than links. Then the array is relinked in order.

## The route

Three passes: one to count the small nodes, one to place every node at its index, one to relink the array. Six link writes on the six node lesson chain, because relinking an array of six writes five links and closes the last one, and one remembered reference per node.

The array is what it buys and what it costs. It buys a relink that touches each node once and needs no join, and it costs memory that grows with the chain, which the two dummy route does not spend.

![Diagram: Count, place, then relink](../diagrams/pt-place.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the small nodes"]
 A --> B["Place each node by index"]
 B --> C["Relink the array in order"]
 C --> D["Three passes, six writes"]
 D --> E["One array of references"]
```

</details>

## What the order comes from

The order comes from the placement rule: the walk reads the chain in its original order, and each part fills from its own starting index upward. A small node written at index two and a small node written at index three stay in the order they were read, so the partition is stable without a sort.

The rule is the same one a counting sort uses, which is why this route is worth reading even though it is not the answer: it shows the partition as a placement problem rather than a link problem.

## What the tests pin down

- The order matches the original's stable partition on the lesson chain and on two hundred random chains.
- Three passes, six link writes and six remembered references, asserted as numbers.
- The node count is unchanged and the same nodes are reused.
- An empty chain answers nothing rather than an empty array index.

## When to choose it

Choose it when the order has to be placed rather than linked, or when the answer is an array of nodes for another reason. For a chain on its own it is more passes and more memory than two dummies for no gain, so it is the route to name and then set aside.
