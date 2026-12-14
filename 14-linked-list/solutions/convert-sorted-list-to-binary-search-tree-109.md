[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 109. Convert Sorted List to Binary Search Tree

Medium. A chain sorted in ascending order has to become a height balanced binary search tree. The tree holds the same values, and a height balanced tree is one where the two subtrees of every node differ in height by at most one. The chain holds between zero and twenty thousand nodes.

## The examples

- The chain minus ten, minus three, zero, five, nine answers a tree whose root is zero, whose left subtree holds minus ten and minus three and whose right subtree holds five and nine.
- An empty chain answers an empty tree.

## The solution

The middle node becomes the root. The part of the chain before the middle is cut off and built into the left subtree, and the part after the middle is built into the right subtree. Each of those parts is built the same way, so the recursion is the whole algorithm.

The middle is found with slow and fast references, taking the second of the two middles when the length is even. That choice is what keeps the tree balanced: both halves then differ in length by at most one, and the height is logarithmic in the length.

![Diagram: Sorted list to tree](../diagrams/mid-solution-109.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the middle"]
 A --> B["Left half builds left"]
 B --> C["Right half builds right"]
 C --> D["Both calls are balanced"]
 D --> E["The tree is a search tree"]
```

</details>

## What it costs

Each level of the tree walks its own part of the chain to find its middle, so the work is the length times the height, which is n log n for a balanced result. The stack is as deep as the tree, which is logarithmic. No node of the chain is copied: the values are read into new tree nodes.

## How it relates to the row

This is the row's middle used as the shape of an answer rather than as a position. It also uses the row's split, because the left part has to end at the middle for the two halves to be independent.

## Three hints

<details><summary>Hint 1</summary>

A balanced tree over a sorted sequence puts the middle of the sequence at the root. Ask which node of the chain that is, and what the two halves then are.

</details>

<details><summary>Hint 2</summary>

The left part has to end at the middle, or the left recursion would see the whole chain again. Ask what single write makes that true.

</details>

<details><summary>Hint 3</summary>

An even length has two middles. Ask which one keeps the two halves within one node of each other, and check both on a chain of four.

</details>

## The accepted source

The class is kept in the chapter at native/sorted-list-to-bst/SortedToBst.java, and the judge adapter is judge/convert-sorted-list-to-binary-search-tree/Solution.java.

```java
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        if (head == null) return null;
        ListNode slow = head;
        ListNode fast = head;
        ListNode before = null;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            before = slow;
            slow = slow.next;
        }
        TreeNode root = new TreeNode(slow.val);
        if (before != null) {
            before.next = null;
            root.left = sortedListToBST(head);
        }
        root.right = sortedListToBST(slow.next);
        return root;
    }
}
```
