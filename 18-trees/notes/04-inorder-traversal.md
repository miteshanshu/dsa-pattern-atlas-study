[Trees](../README.md) | [Repository root](../../README.md)

# 04. Inorder Traversal

## The problem in one line

An inorder walk reads the left subtree, then the node, then the right subtree, and that order can be produced by a recursion, by an explicit stack, or by a third walk that borrows the tree's own empty right references and gives them back.

## Why it works

Inorder is the order that puts a node between its two subtrees. On a binary search tree that is the sorted order, which is why this walk is the one every ordering question reaches for; on any other tree it is still the order that says "everything on the left, then this node, then everything on the right".

The recursion records the value between the two calls. That one placement is what separates inorder from preorder, which records before, and postorder, which records after. The stack form has to work harder, because the node cannot be recorded until its left subtree is finished: it walks down pushing every node it passes, pops only when there is no left child left to visit, records the popped node, and then turns to that node's right subtree.

The third form is the interesting one. A tree has empty right references, and inorder needs somewhere to keep the nodes it has descended past. Morris's walk borrows those empty references: for a node with a left subtree it finds the rightmost node of that subtree, points its empty right reference back at the current node, and walks left. When the walk later arrives at that borrowed reference it knows the left subtree is finished, so it gives the reference back, records the node, and moves right. Nothing is pushed and nothing recurses, so the extra space is constant.

## What the three forms cost

On the lesson's six-node tree all three answer `4 2 5 1 3 6`. The recursion costs six visits and reaches a depth of three. The stack pushes six nodes and never holds more than three. Morris makes two threads and removes both, and its order is the same.

## The code

The threaded walk, which is the one worth reading twice.

```java
    public List<Integer> morris(InNode root) {
        visits = 0;
        threadsMade = 0;
        threadsRemoved = 0;
        List<Integer> order = new ArrayList<>();
        InNode node = root;
        while (node != null) {
            if (node.left == null) {
                visits++;
                order.add(node.value);
                node = node.right;
                continue;
            }
            InNode before = node.left;
            while (before.right != null && before.right != node) {
                before = before.right;
            }
            if (before.right == null) {
                before.right = node;
                threadsMade++;
                node = node.left;
            } else {
                before.right = null;
                threadsRemoved++;
                visits++;
                order.add(node.value);
                node = node.right;
            }
        }
        return order;
    }
```

The [stack form](../explanations/in-iterative.md) and the [threaded form](../explanations/in-morris.md) are each taken apart on their own page, the [comparison](../comparisons/in-forms.md) weighs the three, and the [worked ledger](../worked-examples/in-ledger.md) walks the six-node tree by hand.

## Where it goes wrong

- Recording the node before its left subtree, which is preorder.
- Popping before the left spine is exhausted, which skips the smallest values.
- Threading a node that has no left subtree, which points a reference at nothing useful.
- Forgetting to remove a thread, which leaves the tree changed and can turn a later walk into a loop.
- Reading `before.right != null` without allowing for the thread itself, so the search for the predecessor runs up the thread and out of the tree.

![Diagram: left, node, right](../diagrams/04-inorder-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the left subtree] --> B[Then the node]
  B --> C[Then the right subtree]
  C --> D[The recursion and the stack agree]
  D --> E[A third walk needs no stack at all]
```

</details>
