[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2807. Insert Greatest Common Divisors in Linked List

Medium. Between every pair of neighbouring nodes a new node is inserted, holding the greatest common divisor of the two values. The question asks for the chain after the insertions. The chain holds between one and five thousand nodes.

## The examples

- Eighteen, six, ten, three becomes eighteen, six, six, two, ten, one, three.
- Seven alone is unchanged, because there is no pair.

## The solution

Walk the chain and stop when the current node has no successor. Compute the divisor of the two values, make a node for it, point it at the successor and point the current node at it, then continue from the new node's successor so that each original pair is handled once.

![Diagram: Insert divisors](../diagrams/rm-solution-2807.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk to each neighbour pair"]
 A --> B["Compute the divisor"]
 B --> C["Insert the new node"]
 C --> D["Continue after the new node"]
```

</details>

## What it costs

One pass of the original chain, one new node per pair, and a divisor computed in logarithmic time per pair. Time is linear in the chain's length and space is one node per gap.

## How it relates to the row

An insert is two writes on two nodes, and the order matters: the new node has to point at the successor before the current node points at the new one, or the rest of the chain is lost. That is the same discipline the row's cut uses when it decides which single reference to change.

## Three hints

<details>
<summary>Hint one</summary>

Draw three nodes and do one insertion by hand. The order of the two writes is the whole problem.

</details>

<details>
<summary>Hint two</summary>

After inserting, move to the new node's successor, not to the new node, or the next pair is the new node and the old successor.

</details>

<details>
<summary>Hint three</summary>

A chain of one node never enters the loop body, which is why the second official example is unchanged.

</details>

## The accepted source

The accepted source inserts in place and continues past the inserted node, and the suite checks the length, the unchanged ends and every inserted divisor against the official example and random chains.
