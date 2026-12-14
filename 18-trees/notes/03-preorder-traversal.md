[Trees](../README.md) | [Repository root](../../README.md)

# 03. Preorder Traversal

## The problem in one line

A preorder walk reads a node before either of its subtrees, so the order is node, then left, then right, and the same order can be produced by a recursion or by an explicit stack.

## Why it works

A tree has no natural order of its own, so a walk has to choose one. Preorder chooses to record a node the moment it is reached, which makes the walk useful whenever the answer is about a node before its parts: copying a tree, writing one out, carrying a running path, or deciding something about a node from what is above it.

The recursion and the stack produce the same order for different reasons. The recursion keeps the nodes it has not finished in call frames, and the frames come back in the reverse order they were made, so the left subtree is finished before the right. The stack keeps those same nodes in an array, and it is last-in-first-out for the same reason, so the right child is pushed first and the left child second, which hands the left child back first.

## The two engines

On the lesson's six-node tree both walks answer `1 2 4 5 3 6`. The recursion costs six visits and reaches a depth of three, because the deepest chain is one, two, four. The stack costs six pushes and never holds more than three nodes, because at its fullest it holds one node from each level. Those counters are what makes the two engines comparable: the work is the same, and the difference is where the pending nodes live.

## The code

The stack form, which is the one that has to be written carefully.

```java
    public List<Integer> iterative(PreNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PreNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            pushes++;
        }
        while (!stack.isEmpty()) {
            if (stack.size() > maxStack) {
                maxStack = stack.size();
            }
            PreNode node = stack.pop();
            visits++;
            order.add(node.value);
            if (node.right != null) {
                stack.push(node.right);
                pushes++;
            }
            if (node.left != null) {
                stack.push(node.left);
                pushes++;
            }
        }
        return order;
    }
```

The [recursion](../explanations/po-recursive.md) and the [stack](../explanations/po-iterative.md) are each taken apart on their own page, the [comparison](../comparisons/po-forms.md) weighs them, and the [worked ledger](../worked-examples/po-ledger.md) walks the six-node tree node by node.

## Where it goes wrong

- Pushing the left child first, which hands the right child back first and turns the order into node, right, left.
- Recording a node when it is pushed rather than when it is popped, which duplicates work and gets the order wrong when a node is pushed twice.
- Forgetting that the recursion's depth is the height of the tree, so a chain of ten thousand nodes overflows the stack.
- Reading the left subtree before recording the node, which is inorder rather than preorder.
- Treating an empty child as a node to record, which adds a gap to the answer.

![Diagram: node, left, right](../diagrams/03-preorder-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the node first] --> B[Then its left subtree]
  B --> C[Then its right subtree]
  C --> D[The recursion keeps the place]
  D --> E[Or a stack keeps it instead]
```

</details>
