[Linked List](../README.md) | [Repository root](../../README.md)

# 117 Populating Next Right Pointers in Each Node II

## What the problem asks

A binary tree whose nodes carry a next pointer, and the answer is the same tree with every next pointer joining a node to the next node on its level, and nothing at the end of a level. The tree is not perfect, so a level may have gaps. The official examples are the tree one, two, three, four, five and seven answering one, then two and three, then four, five and seven, and an empty tree answering empty. The official statement is at https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/ and the method name connect is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The next pointers of one level are what let you walk that level without a queue, so fill a level from the level above it.

</details>

<details>
<summary>Hint two</summary>

While you walk a level, collect its children into the next level's chain: a dummy node holds the head, and a tail appends each child.

</details>

<details>
<summary>Hint three</summary>

The tree is not perfect, so a node may have only a right child, and the walk must not assume two children per node.

</details>

## The solution

An outer loop holds the first node of the current level. For that level, a dummy node starts the next level and a tail appends children: the left child when it exists, then the right child when it exists. When the level is done, the next level starts at the dummy's next.

Every write is a next pointer on a child, and no queue is used, so the extra space is the two references and the dummy node. The walk never reads a child's next pointer while writing it, because the children written belong to the level below the one being walked.

![Diagram: A dummy holds the next level](../diagrams/pt-solution-117.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the level above"]
 A --> B["Collect its children"]
 B --> C["Wire them in order"]
 C --> D["Step down a level"]
```

</details>

## Complexity

Every node is visited once as a child and once as a parent, so time is the node count. The extra space is constant apart from the dummy node, which is what the follow-up asks for.

## Where it goes wrong

- Assuming a perfect tree and wiring only the left child's next to the right child, which leaves gaps on the next level.
- Using a queue, which is correct and is not constant space.
- Reading the next pointer of a child that has already been rewritten, which mixes the two levels.
- Forgetting to end a level, so the last node of one level points into the next.
