[Trees](../README.md) | [Repository root](../../README.md)

# 15. Lowest Common Ancestor

## The problem in one line

The lowest shared ancestor of two nodes is found either by asking every subtree what it holds and passing the meeting point up, or by mapping every node to its parent and walking up from both.

## Two ways to the same node

The [previous row](14-all-root-to-leaf-paths.md) built paths downward. This row asks where two downward paths meet, and there are two natural ways to answer it.

The first is a walk that returns what each subtree found. A subtree reports one of the two values if it holds exactly one of them, and it reports its own root when its two sides each report one. The first node that can report both is the lowest shared ancestor.

The second is to record every node's parent once, then mark the ancestors of the first value and walk up from the second until a marked value is met. The same answer comes out, at the price of a map.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Four and five meet at two, and four and six meet at one, both from six visits. The parent map finds one for four and six after mapping six nodes and taking six steps. Two is also the answer for two and four, because a node counts as a descendant of itself.

## The code

The recursion that reports what each side found:

```java
    private LcaNode climb(LcaNode node, int first, int second) {
        if (node == null) {
            return null;
        }
        visits++;
        if (node.value == first || node.value == second) {
            return node;
        }
        LcaNode left = climb(node.left, first, second);
        LcaNode right = climb(node.right, first, second);
        if (left != null && right != null) {
            return node;
        }
        return left != null ? left : right;
    }
```

The engine with the parent map, the array-form oracle and the two practice problems are in [Lca](../src/main/java/atlas/atlca/Lca.java), [LcaOracle](../src/main/java/atlas/atlca/LcaOracle.java), [Q235](../src/main/java/atlas/atlca/Q235.java) and [Q1123](../src/main/java/atlas/atlca/Q1123.java).

## What it costs

The recursion visits each node at most once, so it costs the number of nodes and the height in stack. The parent map visits each node once to record parents, then walks up twice, so it costs the nodes plus the two depths, and it needs a map of the same size as the tree.

## Where it goes wrong

- Returning a found node without checking the other side, which reports a value instead of the meeting point.
- Assuming both values are present, when the recursion then reports the one it did find.
- Treating a value as found only below the root, when a node is a descendant of itself.
- Building the parent map inside the walk for each query, when one map serves every query.

The [recursion page](../explanations/lca-recursion.md) and the [parent page](../explanations/lca-parents.md) take the two forms apart, and the [comparison](../comparisons/lca-forms.md) sets them side by side.

![Diagram: two ways to the ancestor](../diagrams/15-lowest-common-ancestor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk down from the root] --> B[Each subtree reports what it found]
  B --> C[The first node with both sides found is the answer]
  C --> D[Or map every parent and walk up]
  D --> E[The first shared value is the answer]
```

</details>
