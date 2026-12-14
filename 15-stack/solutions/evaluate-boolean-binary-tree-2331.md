[Stack](../README.md) | [Repository root](../../README.md)

# 2331 Evaluate Boolean Binary Tree

## What the problem asks

A full binary tree whose leaves are zero or one and whose inner nodes are two for OR or three for AND, and the answer is the boolean value of the root. The official statement is at https://leetcode.com/problems/evaluate-boolean-binary-tree/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A node can be evaluated only after both of its children, so the order that works is the one where children come before parents, which is a postfix order over the nodes.

</details>

<details>
<summary>Hint two</summary>

Build that order with a second stack: pop a node, record it, and push its children so they are recorded before it.

</details>

<details>
<summary>Hint three</summary>

Then walk the recorded order with one stack of booleans: a leaf pushes its value, and an inner node pops two values and pushes the result of OR or AND.

</details>

## The solution

One stack for the order and one for the values.

```java
    public static boolean evaluateTree(BoolNode root) {
        Deque<BoolNode> order = new ArrayDeque<>();
        Deque<BoolNode> work = new ArrayDeque<>();
        work.push(root);
        while (!work.isEmpty()) {
            BoolNode node = work.pop();
            order.push(node);
            if (node.left != null) {
                work.push(node.left);
                work.push(node.right);
            }
        }
        Deque<Boolean> values = new ArrayDeque<>();
        while (!order.isEmpty()) {
            BoolNode node = order.pop();
            if (node.left == null) {
                values.push(node.val == 1);
            } else {
                boolean right = values.pop();
                boolean left = values.pop();
                values.push(node.val == 2 ? left || right : left && right);
            }
        }
        return values.pop();
    }
```

The first loop records every node with its children already recorded, and the second loop applies the row's rule to that order.

## Complexity

Each node is visited twice, so the time is the number of nodes and the space is the height of the tree for the values.

## Where it goes wrong

- Evaluating a parent before both children, which reads a value that is not there yet.
- Treating two as AND and three as OR, which swaps the two operations.
- Reading a leaf as an inner node, which pops two values that were never pushed.
- Pushing the children in the wrong order, which swaps the operands of a non-commutative operator and does not matter here but does in the next row's problems.
- Using a queue instead of a stack for the order, which gives breadth first instead of children first.

![Diagram: Children before parent](../diagrams/ev-solution-2331.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Children before parent"]
 A --> B["Two values per node"]
 B --> C["One boolean remains"]
```

</details>

