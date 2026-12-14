# DFS Recursion

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A call is given one node of a tree. It makes one call for the left child and one for the right child, and a missing child is a call that returns at once. The call does its own work at one of three moments: before the two calls, between them or after them. The first is preorder, the second inorder and the third postorder. Correctness follows by induction on the number of nodes: a call for a missing node is right, and if both children are right, the node, which shares no node with them, gives the right answer for the whole subtree.

## Recognition clues, uses and preconditions

Choose this when a question about a tree is the same question about both subtrees, together with something about the node. Clues are a path built from the root, an answer that a node builds from the answers of its children, and a change to the tree that is decided after the children are changed. The preconditions are that the structure has no cycle, so that every call reaches a missing node, and that the height is small enough for the stack. A tree of many nodes is fine if it is shallow, and a chain of thousands of nodes needs a larger stack or a loop with a stack of our own. Walks that also ask for the best of several branches belong to the guides on [recursion tree analysis](recursion-tree-analysis.md) and [recursive branching](recursive-branching.md).

## Implementation contract

The template lists the values of a binary tree in preorder, inorder or postorder, chosen by the word `pre`, `in` or `post`, and it gives a missing root as an empty list. It throws `IllegalArgumentException` for any other word. It does not change the tree, and it has its own nested `TreeNode`. It is recursive, so a tree deeper than the stack throws `StackOverflowError`. The tests compare it with loops that use a stack.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: depth-first recursion on a binary tree. A call gets one node, makes one call for the left child and one for the right child, and does its own work before the calls (preorder), between them (inorder) or after them (postorder). A missing child is a call that returns at once. */
public final class DfsRecursionTemplate {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    private DfsRecursionTemplate() { }

    /** Values in preorder, inorder or postorder, chosen by the order word "pre", "in" or "post". */
    public static List<Integer> traverse(TreeNode root, String order) {
        if (!order.equals("pre") && !order.equals("in") && !order.equals("post")) throw new IllegalArgumentException("unknown order: " + order);
        List<Integer> out = new ArrayList<>();
        visit(root, order, out);
        return out;
    }

    private static void visit(TreeNode node, String order, List<Integer> out) {
        if (node == null) return;
        if (order.equals("pre")) out.add(node.val);
        visit(node.left, order, out);
        if (order.equals("in")) out.add(node.val);
        visit(node.right, order, out);
        if (order.equals("post")) out.add(node.val);
    }
}
```

## Cost and limits

A tree of `n` nodes makes `2n + 1` calls, so 7 for 3 nodes and 19 for 9. The calls waiting at one time are at most the height plus one. Time is linear in `n`. Space is linear in the height, which is `n` for a chain. The lists of paths add the cost of their copies.

![Diagram: the pattern](../12-recursion/diagrams/dfs-recursion-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call for one node"] --> B
 B["Missing node: return"] --> C
 C["Call for each child"] --> D
 D["Work before, between or after"] --> E
 E["Return what the parent needs"]
```

</details>

## Where it is used

The lesson [Tree Traversal](../12-recursion/notes/14-tree-traversal.md) walks the proof, the contract and the mistakes. Problems 144, 113 and 1325 of the practice set use the plain walk, a carried path and a returned node. The guide [Recursion stack analysis](recursion-stack-analysis.md) treats the depth of the calls.
