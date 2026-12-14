[Trees](../README.md) | [Repository root](../../README.md)

# Three ways to walk inorder

## The forms

The same order has three forms, and they differ in what they spend to remember the way back.

| Form | Remembers by | Extra space |
| --- | --- | --- |
| Recursion | Call frames | The height |
| Explicit stack | A stack of nodes | The height |
| Threads | The tree's empty references | Two references |

## Recursion

The shortest form to read. It pays a frame per level, so a deep tree can overflow the stack, and it cannot pause between nodes without keeping the frames alive.

## Explicit stack

The same order written with a loop and a stack. It can pause and resume, which is what an iterator needs, and it still pays the height in memory.

## Threads

The walk borrows each node's empty right reference to find its way home, so it pays nothing beyond two references. It changes the tree while it runs, so it cannot share the tree with another reader, and it has to give every thread back.

## Which to choose

Recursion is the default for reading an order once. The stack is the choice when the walk has to pause, as in an iterator. Threads are for the case where constant space matters more than the tree being untouched while the walk runs.

![Diagram: the three forms](../diagrams/mor-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Recursion pays a frame] --> B[Stack pays the height]
  B --> C[Threads pay two references]
  C --> D[And change the tree]
```

</details>
