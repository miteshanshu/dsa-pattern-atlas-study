[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 12. Lowest Common Ancestor

## The problem in one line

The lowest common ancestor of two values is the deepest node whose subtree holds both of them, and in a search tree the rule names it in one descent.

## What the rule says about it

Every node of a search tree carries an interval: everything below its left side is smaller, everything below its right side is larger. Two values therefore sit in one of three arrangements at any node. Both are smaller than the node, so both are on its left and the answer is somewhere there. Both are larger, so both are on its right and the answer is somewhere there. Or they part, one on each side, and then no deeper node can hold both, because a deeper node keeps only one of the two sides. The node where they part is the answer.

There is a fourth arrangement that looks like an exception and is not: one of the two values is the node itself. A node counts as a descendant of itself, so the node holds both values and is the deepest one that does. The same test covers it, because a value equal to the node is neither smaller nor larger, so the descent stops there.

## The lesson tree

The seven values of the earlier rows are built again.

| Pair | Answer | Steps | The path |
| --- | --- | --- | --- |
| 20 and 40 | 30 | 2 | 50, 30 |
| 20 and 70 | 50 | 1 | 50 |
| 60 and 80 | 70 | 2 | 50, 70 |
| 40 and 50 | 50 | 1 | 50 |
| 50 and 80 | 50 | 1 | 50 |

Twenty and forty are both below fifty, so the descent goes left to thirty, and there they part: twenty is smaller and forty is larger. Sixty and eighty are both above fifty, so the descent goes right to seventy, and there they part. Twenty and seventy part at the root, so the root answers after one comparison, and so does any pair that includes fifty.

## The two routes

A route that ignores the rule writes down the path of each search and takes the last value the two paths share. The two routes agree on every pair, and they cost different amounts.

| Pair | Descent | Steps | Paths | Steps |
| --- | --- | --- | --- | --- |
| 20 and 40 | 30 | 2 | 30 | 6 |
| 60 and 80 | 70 | 2 | 70 | 6 |
| 20 and 70 | 50 | 1 | 50 | 5 |

The paths route reads both paths whole, so its cost is the two depths added, and it holds a list of the values it read. The descent reads one path and stops where the pair parts, so its cost is the depth of the answer.

## A pair that is not in the tree

When both values are missing and lie beyond the same leaf, the descent runs out of nodes and answers nothing, because no node holds both. The paths route also answers nothing, because both searches end at the same leaf without finding their value. When one value is present and the other is not, the judge's guarantee is what makes the question well defined, and this row's descent answers the node where the two searches part, which is the deepest node whose interval holds both searches.

| Question | Descent | Paths |
| --- | --- | --- |
| 10 and 15, both absent | none after 3 steps | none after 6 steps |
| An empty tree | none after 0 steps | none after 0 steps |

## The code

The descent, which takes one side until the pair parts:

```java
    public Integer lca(BstNode root, int a, int b) {
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (a < node.value && b < node.value) {
                node = node.left;
            } else if (a > node.value && b > node.value) {
                node = node.right;
            } else {
                return node.value;
            }
        }
        return null;
    }
```

The paths route, which keeps both lists and compares them:

```java
        Integer shared = null;
        for (int i = 0; i < first.size() && i < second.size(); i++) {
            if (!first.get(i).equals(second.get(i))) {
                break;
            }
            shared = first.get(i);
        }
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The ancestor by descent | the depth of the answer | one reference |
| The ancestor by paths | the two depths added | two lists |
| The ancestor without the rule | every node, once | the depth of the recursion |

![Diagram: the pair parts at one node](../diagrams/12-lowest-common-ancestor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two values and a node] --> B[Both smaller: go left]
  B --> C[Both larger: go right]
  C --> D[They part here]
  D --> E[This node is the answer]
```

</details>

## Where this row leads

The next row asks for two values that add to a target, which the order answers with two pointers on the walk. Read [the three cases](../explanations/lca-cases.md) and [the two paths](../explanations/lca-paths.md) before the two practice problems.
