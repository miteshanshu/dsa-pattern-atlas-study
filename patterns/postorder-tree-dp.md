[Patterns](../README.md) | [Repository root](../README.md)

# Postorder Tree DP

![Diagram: the report that goes up the tree](diagrams/postorder-tree-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left child for its report] --> B[Ask the right child for its report]
  B --> C[The node decides from the two reports]
  C --> D[The node sends its own report up]
  D --> E[Every node is visited once]
```

</details>

## Central idea and why it works

Some questions about a tree are answered by the children before the parent. Whether a subtree is a search tree is one of them: it depends on both children being search trees and on the node's value sitting between the largest value of the left subtree and the smallest of the right one. Nothing above the node can change that answer.

So the walk is a postorder one: each call asks its children first, combines their answers, records what the whole tree needs, and returns a small report to its parent. The report is the contract, and it has to carry everything the parent will need and nothing else.

For the largest search subtree the report is four facts: whether the subtree is a search tree, its size, its smallest value and its largest value. A size and a sum are added when the question is about the largest one by count or by sum.

## Complexity and when to choose it

One visit per node, a constant amount of work at each, so the time is the number of nodes. The space is the height of the tree for the recursion plus one report per call.

Choose it when the answer at a node depends only on its children: the largest search subtree, the maximum sum of a search subtree, the fewest cameras that watch a tree, the longest path that bends at a node, or the diameter of a tree. It is also the shape of the answer when a top-down check would have to test every subtree again, which is what makes the naive reading quadratic.

It is the wrong tool when the question depends on the ancestors, such as a value bound that comes from above: that is a preorder walk carrying state down. Many tree questions need both, and then the walk carries state down and reports up in the same pass.

## Template implementation

```java
    private Report report(BstNode node) {
        if (node == null) {
            return new Report(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        visits++;
        Report left = report(node.left);
        Report right = report(node.right);
        int size = left.size + right.size + 1;
        int sum = left.sum + right.sum + node.value;
        boolean search = left.search && right.search && left.max < node.value && node.value < right.min;
        if (search) {
            if (size > largestSize) {
                largestSize = size;
            }
            if (sum > bestSum) {
                bestSum = sum;
            }
            return new Report(true, size, Math.min(left.min, node.value), Math.max(right.max, node.value), sum);
        }
        return new Report(false, size, 0, 0, sum);
    }
```

## Where it goes wrong

- Carrying a report upward from a subtree that is not a search tree, which lets its values decide a parent that should have been refused.
- Reporting the smallest and largest values of a subtree that is not a search tree, which are meaningless and can make a parent look valid.
- Forgetting the empty child, which turns a leaf into a special case and a null into a crash.
- Using the node's own value as the bound on both sides, which accepts a repeated value where the question forbids it.
- Testing every subtree separately, which is the quadratic reading this pattern exists to replace.

The two practice readings of this row show the pattern twice: [Maximum Sum BST in Binary Tree](../19-binary-search-trees-bst/solutions/maximum-sum-bst-in-binary-tree-1373.md) keeps a sum in the report, and [Binary Tree Cameras](../19-binary-search-trees-bst/solutions/binary-tree-cameras-968.md) reports a state instead of a range.
