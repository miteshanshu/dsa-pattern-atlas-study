[Linked List](../README.md) | [Repository root](../../README.md)

# Two chains walked at once

## The idea

The odd positions and the even positions are each in the order they already have, so each part is a chain that can be built by following every second link. Two pointers, one on an odd node and one on an even node, walk the chain together and relink each part to its own successor.

When the walk runs out, the odd part is a chain of the odd positions and the even part is a chain of the even positions. One write joins the odd tail to the even head, and the answer is the original head.

## The route

The odd pointer starts on the head and the even pointer on the second node, and the even head is saved before anything is written. Each step links the odd node to the node after the even node, advances the odd pointer there, links the even node to the node after the odd node, and advances the even pointer there. The loop stops when the even pointer or its next is nothing, which is what makes an odd count work: the last odd node has no even node after it.

That is one pass and seven link writes on the seven node lesson chain: three steps of two writes each, and the join.

![Diagram: Two pointers, two chains, one join](../diagrams/oe-route.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Odd and even pointers"]
 A --> B["Link odd to next odd"]
 B --> C["Link even to next even"]
 C --> D["Join odd tail to even head"]
 D --> E["One pass, seven writes"]
```

</details>

## Why the even head has to be saved

Every write in the loop overwrites a link the walk still needs. The odd node's next is overwritten with the next odd node, so the even chain would be lost if the even head were not held separately.

Saving the even head before the first write is the whole trick: after that, the even chain is reachable from its own head, and the odd chain from the original head. The join at the end is one write from the odd tail to the saved head.

## What the tests pin down

- The answer matches an order read from the original without touching a link, on the lesson chain and on two hundred random chains.
- One pass and seven link writes and nothing remembered, asserted as numbers.
- The node count is unchanged and the head is the same node, so nothing was copied.
- An odd count and an even count both answer correctly, which is the case a loop with the wrong stopping condition gets wrong.
- A chain of one node, of two nodes and an empty chain are all answered.

## When to choose it

Choose it whenever a chain has to be reordered by position rather than by value, and the two groups are known from the position alone. It is one pass, no memory and no value moved, which is as cheap as a reorder of links gets.
