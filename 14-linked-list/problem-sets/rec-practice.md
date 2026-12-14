[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one recursion

The three problems on this page are all written as a call that answers a pointer, and each one needs that answer before it can do its own work. That is the shape this row teaches: recurse first, then rewire with what came back.

![Diagram: The practice route](../diagrams/rec-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion over a chain"]
 A --> B["2: the carry comes back"]
 B --> C["143: pair from both ends"]
 C --> D["114: return the tail"]
 D --> E["Each checked against a reference"]
```

</details>

## Medium: 2, Add Two Numbers

Two chains hold the digits of two numbers, least significant first, and the answer is the chain of digits of their sum. The digits line up, so one call adds the two digits it was given plus the carry it was handed, recurses on the next pair, and builds its node when the answer comes back. A carry left over at the end becomes one more node.

This fits the row well, and the recursion is the natural form because the carry travels back up the unwind. The page states its method: the answer is checked against an array that adds from the first digit, on the three official cases and on three hundred random pairs of digits.

## Medium: 143, Reorder List

The chain has to become its first node, then its last, then its second, then its second last, and so on. One recursion walks to the last node, and each frame on the way back pairs its own node with a front cursor that moves forward; the middle node closes the list. Nothing is copied and no second pass is needed.

This fits the row well, and it is the clearest example of a recursion that is used for the walk rather than for the reversal: the pointer work happens on the way back, exactly as it does in the lesson. The page states its method: the answer is checked against an array built by taking from both ends, on the three official cases and on three hundred random chains.

## Medium: 114, Flatten Binary Tree to Linked List

A binary tree has to become a chain of its nodes in the order a pre-order walk gives them, using the right references and with every left reference cleared. One call flattens the left part, flattens the right part, joins the flattened left to the flattened right, and answers the last node of what it built.

This fits the row's technique and not the row's data structure, and the page says so: the node has two references rather than one, and the answer is a tree reshaped into a chain. The technique is the same one, because the call answers a pointer that the frame above needs, which is the whole idea of a recursive pointer reversal. The page states its method: the answer is checked against the pre-order walk of the tree before the call, on the official case, on an empty tree, on a single node and on four hundred random shapes.

## What the three do not do

None of them is solved by calling the lesson class. The first adds as it unwinds, the second pairs as it unwinds, and the third joins two flattened parts as it unwinds. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## Why there is no Easy problem

Every free Easy problem about reversing or reordering a chain is already used by one of the two repositories: 206 and 234 in the Handbook, and 24 in the Atlas. The three picks above were checked against both repositories' practice records, and the page says plainly that the row starts at Medium rather than stretching a weak fit to claim an Easy.

## How to work through them

Start with 2 and write down what the call has to be handed before it can add anything. Then do 143 and note that the front cursor is the only thing that moves forward. Leave 114 last, and before reading the solution ask what the call has to answer so that the frame above can join its two parts.
