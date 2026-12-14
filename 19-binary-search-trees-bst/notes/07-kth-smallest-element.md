[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 07. Kth Smallest Element

## The problem in one line

The kth smallest value is the kth value the walk in order emits, so a walk that stops there costs k visits instead of the size of the tree.

## Why the order answers it

The rule of a search tree says every value on a node's left is smaller and every value on its right is larger, so the walk that reads left, then node, then right returns the values sorted. A position in that sequence is therefore a position in the sorted order of the tree, and the kth smallest value is the value at position k.

Nothing has to be counted over the whole tree and nothing has to be sorted: the walk produces the values in the right order, and the question is only how far to walk.

## The lesson tree

The seven values of the earlier rows are built again, and the walk returns twenty, thirty, forty, fifty, sixty, seventy and eighty.

| k | Value | Visits | Pushes |
| --- | --- | --- | --- |
| 1 | 20 | 1 | 3 |
| 3 | 40 | 3 | 4 |
| 7 | 80 | 7 | 7 |

A visit is one value emitted by the walk, so the kth value costs exactly k visits. A push is one node put on the stack on the way down its left side, and the pushes are what the walk has to remember rather than what it has to count.

## Stopping early is the point

The walk is a loop over a stack. It pushes a node and follows its left child until there is no left child, then pops the deepest node, emits it, and moves to its right child to repeat.

- The first visit is the leftmost value, which costs one push per level of the left edge.
- Each later visit costs the pushes of the left edge of the subtree it enters.
- The loop returns as soon as the kth value is emitted, so the rest of the tree is never read.

On the lesson tree the first value costs three pushes, because the left edge is fifty, thirty and twenty. The third value adds one more push for the forty. The seventh value reads the whole tree, which is the same as a full walk.

## What sorting would cost

Reading the whole tree and sorting it answers the same question and costs seven visits on the lesson tree, where the walk costs three. The difference grows with the tree, and it is the reason the order is kept rather than rebuilt.

| Question | Visits on the lesson tree |
| --- | --- |
| The third value, walked | 3 |
| The third value, sorted | 7 |
| Every value, walked | 7 |

## The code

The loop, which stops at the kth visit:

```java
    public int kthSmallest(BstNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be at least one");
        }
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        int seen = 0;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                pushes++;
                node = node.left;
            }
            node = stack.pop();
            visits++;
            seen++;
            if (seen == k) {
                return node.value;
            }
            node = node.right;
        }
        throw new IllegalArgumentException("k is larger than the tree");
    }
```

The recursion returns the same value with the same visits, and the difference is where the pending left sides live.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The kth value | k visits plus the pushes of the paths entered | the height |
| Every value in order | one visit per node | the height |
| The kth value by sorting | one visit per node and a sort | one list |

A chain is the worst shape for the pushes, because its left edge is as long as the tree is tall, and the best shape for a small k, because its first value is at the top.

![Diagram: the walk stops at the kth value](../diagrams/07-kth-smallest-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The walk in order returns sorted values] --> B[So position k is the kth value]
  B --> C[Push the left edge onto a stack]
  C --> D[Pop one value and count it]
  D --> E[Stop when the count reaches k]
  E --> F[The rest of the tree is never read]
```

</details>

## Where this row leads

The next row reads the same sequence from the other end, and the row after that turns the interval of the sixth row into a question about the floor and the ceiling. Read [what the kth value costs](../explanations/kth-cost.md) and [what the stack holds](../explanations/kth-stop.md) before the two practice problems.
