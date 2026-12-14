[Trees](../README.md) | [Repository root](../../README.md)

# The two stack forms

## One stack that marks a node expanded

A postorder stack walk cannot record a node the first time it sees it, because its children are still unread. The one-stack form solves that by pushing the node twice: once as a node to expand, and once as a node to record. When a node is popped unexpanded, it is pushed back expanded and its right and left children are pushed in front of it, so the children are popped first and the node is popped again, this time expanded, and recorded.

On the lesson tree the stack pushes twelve times, twice per node, and holds at most five entries. The flag is what distinguishes the two visits, and without it the walk would push a node again every time it was popped and never finish.

## Two stacks that reverse a walk

The two-stack form takes a different route. The first stack walks the tree node, right, left, which is preorder with the children swapped, and pushes every node it pops onto the second stack. When the first stack is empty, the second holds the nodes in node-right-left order, so emptying it gives left-right-node, which is postorder.

On the lesson tree each stack is pushed six times and never holds more than two nodes, because the first stack only ever holds one level's worth of work and the second grows as the first drains.

## Which to write

The one-stack form uses one container and a flag; the two-stack form uses two containers and no flag. The two-stack form is the shorter one to get right, and the one-stack form is the one to use when a second container is not wanted.

## Where it goes wrong

- Pushing the left child before the right in the two-stack form, which reverses the wrong way.
- Dropping the flag in the one-stack form, which makes the walk run forever.
- Recording an unexpanded node, which puts the parent before its children.
- Emptying the second stack in the wrong direction.

![Diagram: one stack, two visits](../diagrams/ps-one-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the root, not yet expanded] --> B[Pop it and push it back expanded]
  B --> C[Push the right child, then the left]
  C --> D[An expanded node is recorded]
  D --> E[So children are recorded before parents]
```

</details>
