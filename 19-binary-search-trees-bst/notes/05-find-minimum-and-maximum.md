[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 05. Find Minimum and Maximum

## The problem in one line

The smallest value of a search tree is the last node on its left edge and the largest is the last node on its right edge, so each end costs the length of one branch instead of a walk of the whole tree.

## Why one edge is enough

The rule says that everything smaller than a node sits below it on the left. So the smallest value cannot be anywhere except down that side, and the same is true at every step: a node with a left child cannot be the smallest, because something smaller is below it. The leftmost node has no left child, and there is nothing smaller than it anywhere, so it is the smallest.

The largest value is the mirror case. Neither end needs the other side of the tree to be read at all.

## The lesson tree

The seven values of the previous rows are built again: fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Question | Answer | Steps |
| --- | --- | --- |
| Smallest | 20 | 2 |
| Largest | 80 | 2 |
| Left edge | 50, 30, 20 | 2 |
| Right edge | 50, 70, 80 | 2 |

The two ends together cost four steps on a tree of seven nodes, where a walk in order would cost seven.

## What the shape does to the cost

The cost of an end is the length of its edge, and the edge's length is decided by the arrival order that built the tree.

| Tree | Smallest | Steps | Largest | Steps |
| --- | --- | --- | --- | --- |
| The lesson tree | 20 | 2 | 80 | 2 |
| One to seven in order | 1 | 0 | 7 | 6 |
| One, two, three | 1 | 0 | 3 | 2 |

A sorted stream builds a right chain, so its smallest value is the root and costs nothing while its largest value is as far away as the tree is tall. A root that is itself an end costs nothing on that side, which is why the two ends of one tree can cost very different amounts.

## The two forms

The loop keeps one reference and moves it to the same child until the child is missing. The recursion asks the same child and returns when the child is missing, so the comparisons are the same and the difference is where the pending references live. Both count one step per edge.

## The code

The loop form of the smallest, which follows the left edge to its end:

```java
    public int smallest(BstNode root) {
        if (root == null) {
            throw new IllegalStateException("an empty tree has no smallest value");
        }
        BstNode node = root;
        path.add(node.value);
        while (node.left != null) {
            steps++;
            node = node.left;
            path.add(node.value);
        }
        return node.value;
    }
```

The two ends, both forms and the two edges are in [BstExtreme](../src/main/java/atlas/atbst/BstExtreme.java).

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| Smallest or largest | the length of one edge | one reference |
| Both ends | the two edge lengths | one reference |
| An empty tree | refused, not answered | none |

![Diagram: one branch per end](../diagrams/05-find-minimum-and-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The smallest value] --> B[Is the end of the left edge]
  B --> C[The largest value]
  C --> D[Is the end of the right edge]
  D --> E[One branch per end]
  E --> F[The cost is the length of that branch]
```

</details>

## Where this row leads

The next row validates the whole tree with the interval the first row introduced, and the rows after that read the order for the kth value, the floor and the ceiling, and the successor. Read [the two edges](../explanations/ext-edges.md) and [what the shape does to them](../explanations/ext-chain.md) before the two practice problems.
