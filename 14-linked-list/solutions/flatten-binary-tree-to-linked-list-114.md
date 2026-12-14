[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 114. Flatten Binary Tree to Linked List

Medium. A binary tree has to be flattened into a chain of its nodes in the order a pre-order walk gives them, using the right references, with every left reference cleared. The tree holds at most two thousand nodes and each value is between minus a hundred and a hundred.

## The examples

- The tree one with two and five under it, three and four under the two and six under the five, answers the chain one, two, three, four, five, six.

## The solution

One call flattens the left part, flattens the right part, and answers the last node of what it built. On the way back it joins the two parts: the last node of the flattened left points at the flattened right, the node's own right reference becomes the flattened left, and its left reference is cleared. The call then answers the last node of the whole thing, which is the right part's last node when there is one and the left part's last node otherwise.

Answering the last node is what makes the join possible, and it is the same idea as answering the new head in a recursive reversal: the frame above needs a pointer, not a boolean.

![Diagram: Flatten the tree](../diagrams/rec-solution-114.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Flatten the left part"]
 A --> B["Flatten the right part"]
 B --> C["The left tail joins the right"]
 C --> D["Return the last node"]
 D --> E["Every left child is empty"]
```

</details>

## What it costs

One call per node, a constant number of writes per node, and a stack as deep as the tree. The tree is changed in place, and no node is created.

## How it relates to the row

This is the row's technique on a node with two references instead of one: the recursion answers the pointer the frame above needs, and the rewiring happens on the way back. The page says openly that the data structure is a tree, so it fits the technique and not the row's shape.

## Three hints

<details><summary>Hint 1</summary>

The flattened left part has to come before the flattened right part, and the node itself comes before both. Ask what the frame needs to know about the two parts before it can join them.

</details>

<details><summary>Hint 2</summary>

Joining needs the last node of the flattened left part, because that is where the right part is attached. Ask what the call should answer so that the frame above has it.

</details>

<details><summary>Hint 3</summary>

A node with no left child needs no join at all. Ask which of the two parts decides what the call answers when one of them is empty.

</details>

## The accepted source

The class is kept in the chapter at native/flatten-tree/Flatten.java, and the judge adapter is judge/flatten-binary-tree-to-linked-list/Solution.java.

```java
class Solution {
    public void flatten(TreeNode root) {
        flattenTree(root);
    }

    private TreeNode flattenTree(TreeNode node) {
        if (node == null) {
            return null;
        }
        TreeNode leftTail = flattenTree(node.left);
        TreeNode rightTail = flattenTree(node.right);
        if (node.left != null) {
            leftTail.right = node.right;
            node.right = node.left;
            node.left = null;
        }
        if (rightTail != null) {
            return rightTail;
        }
        if (leftTail != null) {
            return leftTail;
        }
        return node;
    }
}
```
