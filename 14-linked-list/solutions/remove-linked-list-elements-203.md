[Linked List](../README.md) | [Repository root](../../README.md)

# 203 Remove Linked List Elements

## What the problem asks

A chain and a value, and the answer is the chain with every node holding that value taken out, in the same order. The official examples are `[1,2,6,3,4,5,6]` with value six answering `[1,2,3,4,5]`, an empty chain answering empty, and seven sevens with value seven answering empty. The official statement is at https://leetcode.com/problems/remove-linked-list-elements/ and the method name removeElements is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Removing a node needs the node before it, because the link that has to change is the one pointing at it.

</details>

<details>
<summary>Hint two</summary>

The head has no node before it, so put one there yourself: a dummy node whose next is the head makes the head removable like any other node.

</details>

<details>
<summary>Hint three</summary>

After a removal the node in front of the walk is a new node, so it has to be tested again before the walk steps forward.

</details>

## The solution

A dummy node is created in front of the head, and the walk starts on the dummy. At each step the walk looks at the node after it: if that node holds the value, the walk's next becomes that node's next and the walk does not move, because the node now in front has not been tested. Otherwise the walk moves forward. The answer is the dummy's next.

That single loop removes the head, a run of matching nodes at the start, matching nodes in the middle and matching nodes at the end, with no case written for any of them. A run of sevens is removed by testing the same position repeatedly, and an empty chain is the dummy with nothing after it.

![Diagram: A dummy node, then one loop](../diagrams/cl-solution-203.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A dummy node in front"]
 A --> B["Walk with a tail"]
 B --> C["Skip a matching node"]
 C --> D["Return after the dummy"]
```

</details>

## Complexity

One pass over the chain, so time is the node count. The extra space is one node, the dummy, and no recursion. Every node is visited once and every matching node is unlinked with one write.

## Where it goes wrong

- Removing the head with a separate branch, which then has to be repeated for a run of matching nodes at the start.
- Stepping forward after a removal, which skips the node that moved into the tested position.
- Returning the head instead of the dummy's next, which returns a removed node when the head matched.
- Comparing values while walking past nodes, which is the same mistake as stepping forward after a removal.
