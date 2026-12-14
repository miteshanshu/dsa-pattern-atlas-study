[Trees](../README.md) | [Repository root](../../README.md)

# Root, parent, child and leaf

## One node, three relations

The tree in this lesson has six nodes. Node one sits on top, so it is the root. Nodes two and three hang directly below it, so they are its children and one is their parent. Node four hangs below two, so two is its parent and four is its child. Node four has nothing below it, so it is a leaf, and so are five and six.

Every relation here is about a single edge. A parent and a child are joined by one edge, and the word only says which end of that edge is being named. That is why a node can be one thing to the node above it and another thing to the nodes below it: two is a child of one and a parent of four and five at the same time.

## What the links already say

A node that stores a left and a right reference does not need to be searched to find its children: the two references are its children, and a missing reference means there is no child on that side. So children are read in no steps at all. The parent is the harder direction, because a node does not store the node above it. Finding a parent means walking down from the root until a node points at the value being asked about, which costs one step per node visited.

A leaf is decided by the same two references: a node with neither of them is a leaf. That is a property of the node, not of its position, so a leaf can sit at any depth.

## The root is the exception

The root is the only node with no parent. Code that walks upwards has to stop somewhere, and that somewhere is the root: asking for its parent returns minus one here, and any walk that reaches it has reached the top. Getting this wrong is how a tree turns into a loop, because a root that points at itself makes every upward walk run forever.

## Where it goes wrong

- Calling a node with one child a leaf, when a leaf has no children at all.
- Assuming a parent has two children, when a node can have one.
- Looking for a parent by value without saying what happens when the value is missing.
- Letting the root answer with a parent of its own.

![Diagram: root, parent, child, leaf](../diagrams/tt-parents.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The top node is the root] --> B[Each node below has one parent]
  B --> C[The nodes below a parent are its children]
  C --> D[A leaf has no children]
  D --> E[The root has no parent]
```

</details>
