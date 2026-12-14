[Trees](../README.md) | [Repository root](../../README.md)

# What a threaded walk costs

## Time

Each node's left edge is crossed once going down and once coming back, and each right edge is crossed once, so every edge is crossed a constant number of times. The time is linear in the nodes.

The inner search for the rightmost node looks free but is not: it walks a right spine, and on a tree whose left subtrees are deep it adds steps. The count stays linear because each of those walks ends at a thread that is then used once.

## Space

Two references, one for the current node and one for the search. No stack, no recursion, no list beyond the answer itself. That is the whole point of the walk.

## The steps of the lesson

The fifteen-node tree takes twenty-two outer steps, which is more than its fifteen nodes, because seven nodes have a left subtree and each of them is visited twice: once to make the thread and once to give it back.

A right chain takes seven steps, one per node, because no thread is ever made. A left chain of three takes five steps, because two threads are made and given back.

## The price

The tree is modified while the walk runs. A second reader started in the middle would follow a thread and could loop, and a walk that returns early leaves threads behind. So the walk is for a single reader that finishes, or for a problem that stops early and gives the threads back on the way.

![Diagram: what the walk costs](../diagrams/mor-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every edge crossed twice] --> B[Linear time]
  B --> C[Two references of space]
  C --> D[The tree changes while it runs]
```

</details>
