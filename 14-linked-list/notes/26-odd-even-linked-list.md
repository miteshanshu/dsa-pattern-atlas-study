[Linked List](../README.md) | [Repository root](../../README.md)

# Odd Even Linked List

## The row and what it asks

This row is the twenty sixth of the chapter and the twentieth about moving along a chain. The source maps it to one technique label, Pointer Rearrangement, and the name is exact: nothing is sorted, nothing is copied and no value moves. The links are rearranged so that the nodes in odd positions come first, in their own order, followed by the nodes in even positions, in theirs.

The question is a chain and the answer is the same chain read in that order, in place. Positions count from one, so the first node is odd, the second is even, and the pattern continues to the end. The number of nodes does not change and no node is created, which is what separates this row from the sorting rows before it: the order is a property of the links, and the values never move.

The row's own problem, 328 Odd Even Linked List, is already held in this chapter's solution set, so the practice slots go to two problems that rearrange links without reordering a chain.

![Diagram: Odd positions, then even positions](../diagrams/26-odd-even-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Odd positions first"]
 A --> B["Even positions after"]
 B --> C["Two chains walked at once"]
 C --> D["Join them at the end"]
 D --> E["No node is copied"]
```

</details>

## Why the order has to be built, not found

A chain has one link per node, so a node's position is only what its predecessor's link says it is. Putting the odd positions first therefore means rewriting links: the first node must point at the third, the third at the fifth, and the last odd node at the second node, which then points at the fourth and so on.

There is no way to do that by reading: the walk has to hold the two chains it is building. That is what the technique label means, and it is why the row's route keeps two pointers, one for the odd chain and one for the even chain, and moves both two nodes at a time.

## The lesson chain

Seven nodes: two, one, three, five, six and four, then seven. The odd positions are the first, third, fifth and seventh, which are two, three, six and seven. The even positions are the second, fourth and sixth, which are one, five and four.

The answer is two, three, six, seven, one, five, four. Four odd positions and three even ones, so the odd part takes the extra node, which is the case a route that assumes equal halves gets wrong.

## Three routes and what they cost

A pass is one walk over the input chain, a link write is one assignment to a next reference, and a value write is one assignment to a node's value.

- The two chain route walks once with two pointers, links each chain to its own successors, and joins the odd tail to the even head. One pass, seven link writes, nothing remembered.
- The collect then relink route reads the nodes into an array by parity and relinks the array. Two passes, seven link writes, one reference remembered per node.
- The move the values route reads the values out, reorders the values, and writes them back into the nodes where they are. Two passes, no link write, seven value writes, one value remembered per node.

The two chain route is the answer the row teaches: one pass and no memory, and the same seven writes the relink needs. The other two routes are the ones to recognize, one paying memory and passes for an easier relink, the other leaving every link exactly where it was.

## What the answer has to keep true

- The odd positions come first in their own order, then the even positions in theirs, checked against an order read from the original without touching a link.
- The node count does not change and the same nodes are reused, checked by reference.
- The chain ends, so the last even node points at nothing.
- A chain of one node and a chain of two nodes are already in the answer's order.
- An odd count gives the first part one more node than the second, and the join still works.

## The shape of the work

- An empty chain: no odd node, no even node, and nothing to join.
- One node: the odd part holds it and the even part is empty.
- Two nodes: the odd part holds the first, the even part the second, and the join is the link that was already there.
- An odd count: the odd part is one longer, and its tail is the node before the join.
- An even count: both parts are the same length, and the join is the last write.
- Values that repeat: nothing changes, because the order is positions and not values.
