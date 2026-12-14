[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one pattern

The row's pattern is a walk that follows next references and a change that rewrites them in a safe order. The three problems below all walk a chain and all rewire it, and each one is free and unused in both repositories before this row.

All three are Medium. The page says so rather than reaching for an Easy that does not carry the rewiring: the Easy problems on this subject in both repositories are already used by one of them.

## Medium: 237, Delete Node in a Linked List

A node of a singly linked list is given, and it has to be deleted, with no access to the head. The official limits are a list of two to a thousand nodes, values from minus a thousand to a thousand, and a given node that is not the last one.

It fits the pattern closely and it is the shortest case of it. There is no walk at all: the next node's value is copied into the given node, and the next node is unlinked. The list keeps its shape and its length drops by one, which is why the problem is a pointer manipulation and not a traversal.

## Medium: 2181, Merge Nodes in Between Zeros

A list holds values separated by zeros, with a zero at each end. Every run of values between two zeros becomes one node holding their sum, and the zeros are dropped. The official limits are three to two hundred thousand nodes, values from zero to a thousand, no two zeros in a row, and a zero at each end.

It fits the pattern closely. The walk reads one node at a time, adds to a running total, and starts a fresh output node whenever it meets a zero. It is a traversal that writes a new chain instead of changing the old one, which is the safe way to build a result whose length is unknown at the start.

## Medium: 2487, Remove Nodes From Linked List

Every node that has a larger value somewhere to its right has to be removed. The official limits are one to a hundred thousand nodes with values from one to a hundred thousand.

It fits the pattern closely and it shows why the order of the work matters. A walk from the front cannot know what is to the right, so the list is reversed first: then the larger values on the right are the values already seen, one walk keeps the largest value seen so far and keeps only the nodes that reach it, and the kept nodes are reversed back. Two reverses and one walk, and each of the three is a case from the lesson.

## What the three do not do

None of the three is solved by copying the lesson's toolkit. The first has no walk, the second builds a new chain rather than changing the old one, and the third uses the reverse twice to turn a right hand question into a left hand one.

The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which the pages describe.

![Diagram: The practice route](../diagrams/list-walk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["237: delete a given node"] --> B["2181: merge runs of values"] --> C["2487: keep the largest to the right"] --> D["Same walk, other rule"]
```

</details>

## How to work through them

Start with 237 and write down why the copy comes before the unlink. Then do 2181 and note that a dummy head removes the special case of the first output node. Leave 2487 last, and before reading the solution ask what a single walk from the front would need to know, and why reversing answers that question.
