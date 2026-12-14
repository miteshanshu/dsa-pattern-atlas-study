[Trees](../README.md) | [Repository root](../../README.md)

# The size form

## The queue's size is the width

The size form reads the queue's size before it takes anything out, and that number is the width of the level about to be read. It then takes exactly that many nodes, pushing each node's children behind the ones still waiting, so the next level is lined up without ever being mixed with the current one.

On the lesson tree the queue starts with one, size one. Taking one out pushes two and three, so the next level's size is two. Taking those out pushes four, five and six, so the next size is three. After that the queue is empty and the walk ends.

## What the counters say

The walk visits six nodes, one per node, and its queue never holds more than three, which is the width of the widest level. That is the number worth knowing for a level order walk: the queue's largest size is the widest level, not the height.

## Why it is the default

The size form needs no extra entries and no special value, so it works with any queue and any node type. It is also the form that generalises to a graph with a visited set, which is why it is the one to write unless there is a reason not to.

## Where it goes wrong

- Reading the size inside the loop, which changes as children are pushed and mixes the levels.
- Taking one node too few, which leaves a node of the level behind and shifts everything after it.
- Pushing children before taking the node out, which puts a level's grandchildren in front of its own nodes.

![Diagram: size, take, push](../diagrams/lo-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The queue holds one level's children] --> B[Its size is the width of the next level]
  B --> C[Take exactly that many nodes]
  C --> D[Push each node's children]
  D --> E[Then the level is finished]
```

</details>
