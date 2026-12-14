[Trees](../README.md) | [Repository root](../../README.md)

# 01. Tree Terminology

## The problem in one line

A tree is nodes joined by edges with one node on top, and six words name what each node is to the others: root, parent, child, leaf, height and depth.

## Why it works

A list is a line of items, and every item has at most one neighbour on each side. A tree lets a node have two neighbours below it instead of one, so a structure can branch. The price of that freedom is vocabulary: a sentence about a tree has to say which node it means and where it sits, and the six words below are how that is said.

- The **root** is the one node with nothing above it. Every tree has exactly one.
- A **parent** is the node directly above a node, and a node has at most one parent.
- A **child** is a node directly below another, and a node can have none, one or two of them.
- A **leaf** is a node with no children at all.
- The **depth** of a node counts the edges from the root down to it, so the root has depth zero and each step down adds one.
- The **height** of a node counts the edges from it down to the deepest leaf below it, so a leaf has height zero and the height of the tree is the height of its root.

The last two are the pair that is easiest to mix up, because both count edges on a path and both start at zero. They differ in direction: depth looks up, height looks down. On a chain the two counts happen to match, which is why a chain is the worst tree to test them on.

## The five words on one tree

Take the tree below. One is the root. Two and three are its children, and one is their parent. Four and five are the children of two, and six is the right child of three. Four, five and six are leaves. The depths are zero for one, one for two and three, and two for four, five and six. The heights are two for one, one for two and three, and zero for the three leaves.

## Why one walk is enough

Every one of the six words can be read from a single pass over the nodes. The walk carries the depth it has reached, so the deepest depth it meets is the height of the tree, and the nodes it meets with no children are the leaves. Counting a node as it is visited also gives the number of nodes, which is what makes the counters cheap: six nodes cost six steps, not one pass per question. The parent and children of one value are read from the links themselves, without a walk, and the height of a single node is the same walk started at that node.

## The code

The counters, in one walk that carries the depth it has reached.

```java
    /** One walk that counts the nodes, the leaves and the height, one step per node. */
    public void measure() {
        nodes = 0;
        leaves = 0;
        height = -1;
        steps = 0;
        walk(root, 0);
    }
```

The [parent and child links](../explanations/tt-parents.md) and the [difference between height and depth](../explanations/tt-height-depth.md) are each taken apart on their own page. The [comparison](../comparisons/tt-forms.md) sets the two counts side by side, and the [worked ledger](../worked-examples/tt-ledger.md) walks the six-node tree above by hand.

## Where it goes wrong

- Counting the root as depth one, which makes every depth and the height one too large.
- Reading the height of a node as its depth, which is the same number only on a chain.
- Calling every node without children a leaf of the tree while forgetting that an empty tree has no leaf at all.
- Treating the root as its own parent, which turns a tree into a cycle for any code that walks upwards.
- Counting a null child as a node, which inflates the node count and hides a missing branch.
- Reporting the height of an empty tree as zero, when there is no path and the count is minus one.

![Diagram: six words for one tree](../diagrams/01-tree-terminology.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One node at the top] --> B[Its children hang below]
  B --> C[A node with no child is a leaf]
  C --> D[Depth counts up to the root]
  D --> E[Height counts down to a leaf]
  E --> F[One walk answers all five]
```

</details>
