[Stack](../README.md) | [Repository root](../../README.md)

# 145. Binary Tree Postorder Traversal

## What the problem asks

A binary tree is given and its values have to be returned in postorder: the left subtree, then the right subtree, then the node. The follow up asks for the iterative form, because the recursive one is three lines.

The official contract is at https://leetcode.com/problems/binary-tree-postorder-traversal/ and the examples answer `3, 2, 1` for the tree `1, null, 2, 3`, `4, 6, 7, 5, 2, 9, 8, 3, 1` for the nine node tree, nothing for an empty tree and `1` for a single node.

## Three hints, in order

- A stack hands back the node before its children, which is the wrong way round for postorder.
- Write each popped value to the front of the answer, and the order comes out reversed for free.
- Push the left child before the right, so the stack produces root, right, left of each subtree.

## The solution

```java
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> out = new LinkedList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            out.addFirst(node.val);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        return out;
    }
```

The stack holds the nodes whose subtrees are still to be read. Because the left child is pushed first it sits underneath, so the right subtree is read first and its values land at the front before the left subtree's values land in front of them.

## Complexity

Every node is pushed once and popped once, so the time is linear. The stack holds at most the height of the tree, and the answer holds one value per node, so the extra space is linear in the worst case and the height in the balanced one.

## Where it goes wrong

- Pushing the right child before the left, which answers right, left, root.
- Appending to the end of the answer instead of the front, which gives root, right, left.
- Forgetting the null check on the root, which pushes a null and fails on the first pop.
- Using a list and reversing it afterwards, which is a second pass and not the one stack form the follow up asks about.


![Diagram: writing each value to the front](../diagrams/idf-solution-145.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push the root"]
 A --> B["Pop and write to the front"]
 B --> C["Push left then right"]
 C --> D["The answer is already ordered"]
```

</details>
