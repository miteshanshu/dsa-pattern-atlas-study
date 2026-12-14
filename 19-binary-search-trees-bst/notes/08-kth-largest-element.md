[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 08. Kth Largest Element

## The problem in one line

The kth largest value is the kth value of the walk that reads right, then node, then left, so the mirror of the previous row answers it at the same cost.

## Why the mirror works

The walk in order reads the left subtree, the node and the right subtree, and the rule makes that order increasing. Exchanging the two sides reads the right subtree, the node and the left subtree, and the same rule makes that order decreasing: everything on the right is larger, so the largest value comes first.

A position in the decreasing order is therefore a position from the top of the sorted values, and the kth largest value is the value at position k of that walk.

## The lesson tree

The seven values of the earlier rows are built again, and the mirror walk returns eighty, seventy, sixty, fifty, forty, thirty and twenty.

| k | Value | Visits | Pushes |
| --- | --- | --- | --- |
| 1 | 80 | 1 | 3 |
| 3 | 60 | 3 | 4 |
| 7 | 20 | 7 | 7 |

The numbers are the seventh row's numbers with the values exchanged, which is what a mirror is: the first value of the mirror walk costs one visit and three pushes, because the right edge is fifty, seventy and eighty.

## The two walks side by side

| Question | Walk | First value | Cost of it |
| --- | --- | --- | --- |
| kth smallest | left, node, right | 20 | 3 pushes |
| kth largest | right, node, left | 80 | 3 pushes |

Neither walk is cheaper than the other, and on a shape that leans one way one of them is much cheaper than the other: on a chain built from one to seven the largest value is the last node, so the mirror walk pushes seven nodes before it emits the first value, while the smallest value is the root and costs nothing.

## What sorting would cost

Reading the whole tree and sorting it downwards answers the same question for the price of the whole tree: seven reads on the lesson tree, where the mirror walk costs three.

## The code

The loop, which follows the right edge instead of the left:

```java
    public int kthLargest(BstNode root, int k) {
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
                node = node.right;
            }
            node = stack.pop();
            visits++;
            seen++;
            if (seen == k) {
                return node.value;
            }
            node = node.left;
        }
        throw new IllegalArgumentException("k is larger than the tree");
    }
```

The only differences from the seventh row are the child followed on the way down and the child followed after the visit.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The kth largest value | k visits plus the pushes of the paths entered | the height |
| The kth smallest value | the same, on the other walk | the height |
| The kth largest by sorting | one visit per node and a sort | one list |

![Diagram: the mirror walk](../diagrams/08-kth-largest-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read right, then node, then left] --> B[The values arrive decreasing]
  B --> C[So position k is the kth largest]
  C --> D[Push the right edge onto a stack]
  D --> E[Pop one value and count it]
  E --> F[Stop when the count reaches k]
```

</details>

## Where this row leads

The next row turns the walk into a question about limits, asking for the largest value below a target and the smallest above it. Read [the mirror](../explanations/lg-order.md) and [what the kth largest costs](../explanations/lg-cost.md) before the two practice problems.
