[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one middle

Each problem on this page needs the middle of a chain, or the same two-rate progress that finds it, before it can do its own work.

![Diagram: The practice route](../diagrams/mid-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["109: middle splits the list"]
 A --> B["328: two chains in one pass"]
 B --> C["86: two chains by value"]
 C --> D["Each checked against an array"]
 D --> E["Each keeps every node"]
```

</details>

## Medium: 109, Convert Sorted List to Binary Search Tree

A sorted chain has to become a height balanced search tree. The middle node becomes the root, the part before it becomes the left subtree and the part after it becomes the right, and each part is built the same way. The middle is found by the slow and fast references, and the chain is cut at the middle so the two halves are independent.

This fits the row closely: the middle is not a step towards the answer, it is the answer's shape. The page states its method: the tree is checked to hold the same values in order, to be a search tree, to be balanced at every length up to thirty three, and to match the official example's shape for the given list.

## Medium: 328, Odd Even Linked List

The nodes in odd positions have to come before the nodes in even positions, in their own order, with no new nodes. Two references walk the chain together, one taking the odd positions and one taking the even ones, and the two chains are joined at the end.

This fits the row's idea rather than its question: two references advance over one chain at different rates and the answer is where each of them stopped. The page states its method: the answer is checked against an array built by taking every second value and then the rest, on the official examples and on three hundred random chains.

## Medium: 86, Partition List

Every node below a value has to come before every node at or above it, keeping the order inside each part. Two chains are built with dummy heads in one pass and then joined, which is the same two-reference progress with a different rule for which chain a node joins.

This fits the row's idea and not its question, and the page says so. The page states its method: the answer is checked against an array built by taking the small values and then the rest, on the official examples and on three hundred random chains, and every node is checked to survive.

## What the three do not do

None of them is solved by calling the lesson class. The first uses the middle and cuts the chain, the second and third keep two chains and join them. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## Why there is no Easy problem

The two Easy problems that belong to this row are already used: 876 Middle of the Linked List and 2095 Delete the Middle Node of a Linked List are used by both repositories, and 234 Palindrome Linked List is used by the Handbook. The three picks above were checked against both repositories' practice records, and the page says plainly that the row starts at Medium rather than stretching a weak fit.

## How to work through them

Start with 109 and write down what the middle does to the shape of the answer. Then do 328 and note that neither reference ever moves backwards. Leave 86 last, and before reading the solution ask what has to be true of a node before it joins the small chain.
