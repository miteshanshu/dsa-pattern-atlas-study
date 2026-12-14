[Trees](../README.md) | [Repository root](../../README.md)

# 13. Root-to-Leaf Path Sum

## The problem in one line

Some tree questions are answered on the way down: the walk carries a state from the root, adds each node it meets, and reads the finished state at a leaf. That is a depth-first walk with a running sum.

## Why the state travels down

The [previous row](12-maximum-path-sum.md) returned a table upward, because the answer at a node depended on a choice made at its parent. This row turns the same idea around. A path from the root to a leaf is a sequence that only grows, so the walk can carry everything the path has collected so far and never needs anything back from below.

The carried state is whatever the question asks about the path. It may be the sum of the values, a record of which digits appeared an odd number of times, or the smallest and largest value seen so far. Each child receives the parent's state with its own value applied, and a leaf is the only place where a path is complete.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Its three paths sum to seven, eight and ten, so a target of eight is reached once. Every path holds three different digits, so each one has three digits with an odd count, and none can be rearranged into a palindrome. The largest difference between a value and one above it is five, from the root's one down to the six.

Six visits and three leaves, whichever state is carried.

## The code

The sum carried down and read at the leaf:

```java
    private void walk(RunNode node, int sum) {
        visits++;
        int next = sum + node.value;
        if (node.left == null && node.right == null) {
            leaves++;
            if (next == target) {
                paths++;
            }
            return;
        }
        if (node.left != null) {
            walk(node.left, next);
        }
        if (node.right != null) {
            walk(node.right, next);
        }
    }
```

The engine with all three states, the array-form oracle and the two practice problems are in [Running](../src/main/java/atlas/atrun/Running.java), [RunOracle](../src/main/java/atlas/atrun/RunOracle.java), [Q1457](../src/main/java/atlas/atrun/Q1457.java) and [Q1026](../src/main/java/atlas/atrun/Q1026.java).

## What it costs

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree for the call frames plus whatever the state itself takes. Nothing is measured twice, because a path is only ever extended and never rebuilt.

## Where it goes wrong

- Reading the state at every node rather than only at a leaf, which counts paths that never end.
- Forgetting to add the current node before the comparison, so every path is short by one value.
- Carrying the state in a field instead of a parameter, so one branch's work leaks into its sibling.
- Building the path as a list and copying it at every leaf, when a single number would do.

The [sum page](../explanations/run-sum.md) and the [mask page](../explanations/run-mask.md) take two carried states apart, and the [comparison](../comparisons/run-forms.md) sets them side by side.

![Diagram: a state carried down](../diagrams/13-root-to-leaf-path-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry a state down the path] --> B[Add this node's value]
  B --> C[A leaf reads the state]
  C --> D[Count the leaves that match]
  D --> E[Nothing returns upward]
```

</details>
