[Trees](../README.md) | [Repository root](../../README.md)

# 1038. Binary Search Tree to Greater Sum Tree

## The statement

Given a search tree, replace every value with that value plus the sum of all values greater than it, and keep the shape of the tree.

## Hints

1. Every value greater than a node sits to its right, so a reverse inorder meets them before the node.
2. Carry a running sum through that walk and add the node's own value before writing it.
3. The node's new value is the running sum at the moment it is visited, and the left subtree is visited last.

## The solution

```java
public final class Q1038 {

    private static int running;

    private Q1038() {
    }

    public static FlatNode bstToGst(FlatNode root) {
        running = 0;
        return greater(root);
    }

    private static FlatNode greater(FlatNode node) {
        if (node == null) {
            return null;
        }
        FlatNode right = greater(node.right);
        running += node.value;
        int mine = running;
        FlatNode left = greater(node.left);
        return new FlatNode(mine, left, right);
    }
}
```

## Why it is right

A reverse inorder visits a node's right subtree, then the node, then its left subtree, and in a search tree everything to the right is greater. So when a node is visited, the running sum already holds every value greater than it. Adding the node's own value gives exactly the number the problem asks for, and the left subtree, visited afterwards, sees a larger sum, which is right because it is smaller than everything already added. The shape is preserved because each call returns a node with the same two subtrees.

## Cost

One visit per node, so the time is linear, and the recursion holds one path, so the extra space is the height. The sum fits in a 32-bit integer because the values and the node count are small.

## Edges

- The first example answers:

```text
[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
```

- The second example answers `[1,null,1]`, because the root's own value is zero and the only greater value is one.
- A single node keeps its value, since nothing is greater than it.
- A right chain turns into its own suffix sums, so the deepest node keeps its value.

![Diagram: the reverse sum](../diagrams/flat-solution-1038.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk right first] --> B[Add the node to the sum]
  B --> C[Write the sum as its value]
  C --> D[Then walk left]
```

</details>
