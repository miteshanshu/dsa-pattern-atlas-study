[Trees](../README.md) | [Repository root](../../README.md)

# 05. Postorder Traversal

## The problem in one line

A postorder walk reads the left subtree, then the right subtree, then the node, so a node comes after everything below it, which is what a question about a subtree's result needs.

## Why it works

Postorder is the order that finishes a node last. That single property is why it is the walk for questions where the answer at a node depends on the answers of its children: the height of a subtree, whether a subtree is balanced, the sum of a subtree, a node that can only be deleted after its children have been dealt with.

The recursion records the value after the two calls. The stack forms have to work harder, because a node cannot be recorded when it is first met: its children have not been read yet. There are two standard answers. One stack pushes a node twice, once to expand and once to record, and records it on the second visit. Two stacks walk the tree node, right, left and collect the nodes in a second stack, and emptying that second stack reverses the order into node-after-children.

## The three forms on the lesson tree

On the six-node tree all three answer `4 5 2 6 3 1`. The recursion costs six visits and reaches a depth of three. The one-stack form pushes twelve times, twice per node, and holds at most five entries. The two-stack form pushes six nodes on each stack and never holds more than two, because each stack only ever holds one level's worth of work.

## The code

The one-stack form, which is the one that needs the extra flag.

```java
    public List<Integer> oneStack(PostNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PostNode> stack = new ArrayDeque<>();
        Deque<Boolean> expanded = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            expanded.push(Boolean.FALSE);
            pushes++;
        }
        while (!stack.isEmpty()) {
            if (stack.size() > maxStack) {
                maxStack = stack.size();
            }
            PostNode node = stack.pop();
            boolean seen = expanded.pop();
            if (seen) {
                visits++;
                order.add(node.value);
                continue;
            }
            stack.push(node);
            expanded.push(Boolean.TRUE);
            pushes++;
            if (node.right != null) {
                stack.push(node.right);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
            if (node.left != null) {
                stack.push(node.left);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
        }
        return order;
    }
```

The [recursion](../explanations/ps-recursive.md) and the [two stack forms](../explanations/ps-one-stack.md) are each taken apart on their own page, the [comparison](../comparisons/ps-forms.md) weighs the three, and the [worked ledger](../worked-examples/ps-ledger.md) walks the six-node tree by hand.

## Where it goes wrong

- Recording a node when it is first popped, which makes the walk a preorder with extra steps.
- Pushing the left child before the right in the two-stack form, which produces the wrong reversal.
- Forgetting the expanded flag, so a node is pushed again every time it is popped and the walk never ends.
- Reading a node's children after recording it, which is the one thing postorder exists to avoid.
- Assuming postorder is the reverse of preorder, which it is only on a chain.

![Diagram: left, right, node](../diagrams/05-postorder-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the left subtree] --> B[Then the right subtree]
  B --> C[Then the node]
  C --> D[The node comes last]
  D --> E[Which is why a leaf goes before its parent]
```

</details>
