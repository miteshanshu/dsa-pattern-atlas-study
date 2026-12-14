[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for the partition row

## What the row already holds

The row's own problem, 86 Partition List, is already in this chapter's solution set, so no practice slot is spent on it. The two picks below walk a structure, which is what the row trains, and neither partitions a chain, which this page says plainly.

## Pick one: 117 Populating Next Right Pointers in Each Node II, Medium

A binary tree whose nodes carry a next pointer, and the answer is the same tree with every next pointer joining a node to the next node on its level, with nothing at the end of a level. The official examples are the tree one, two, three, four, five and seven answering one, then two and three, then four, five and seven, and an empty tree answering empty.

The lesson is that a level can be walked with the next pointers the level above already has: while collecting the children of one level, a dummy node holds the head of the next. The official statement is at https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/ and the method name connect follows the official template. The follow-up asks for constant extra space, which is the dummy route.

## Pick two: 382 Linked List Random Node, Medium

A chain and a request for a value chosen from it with every node equally likely. The official example draws five times from the chain one, two, three and shows that each value may come back and that all three are equally likely.

The lesson is reservoir sampling: walk the chain once, count the nodes seen, and replace the answer with the current node with probability one over that count. The official statement is at https://leetcode.com/problems/linked-list-random-node/ and the class and method names Solution and getRandom follow the official template.

![Diagram: Two problems that walk a structure](../diagrams/pt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["117 wires next pointers"]
 A --> B["382 draws a fair node"]
 B --> C["Both walk a structure"]
 C --> D["Neither partitions a chain"]
```

</details>

## How the two fit the row

Both walk a structure and write one link per node, which is the row's subject. 117 writes next pointers across a level with a dummy node holding the head, which is the same dummy idea the row uses twice. 382 walks a chain with no index and no length, which is why a chain needs a counter rather than a random position. Neither partitions a chain.

## What to do

1. Write 117 with a dummy node for the next level and check the official example by hand before running anything.
2. Write 382 with reservoir sampling and check that a single node chain always answers that node.
3. Change 117 to use a queue and count what the queue costs against the dummy.
4. Change 382 to collect the values into a list first and count the memory it needs.
