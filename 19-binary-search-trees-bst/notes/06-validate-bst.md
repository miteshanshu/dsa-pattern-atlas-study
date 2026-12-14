[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 06. Validate BST

## The problem in one line

A shape is a search tree when every value lies inside the interval its ancestors allow, and the same rule read as a sequence says the walk in order must increase.

## Why the children are not enough

The cheap reading compares each node with its own two children. A shape can pass it and still be wrong, because a value deep in a subtree can be on the wrong side of an ancestor far above it.

The row's wrong shape is ten at the root, five on its left, fifteen on its right, and six on the left of the fifteen:

| Node | Interval it is allowed | Verdict |
| --- | --- | --- |
| 10 | none below, none above | inside |
| 5 | none below, 10 | inside |
| 15 | 10, none above | inside |
| 6 | 10, 15 | refused |

Six is smaller than ten, and ten is above it on the right, so six may not hang there at all. The cheap reading asks fifteen whether six is smaller, and the answer is yes, which is why it accepts the shape.

## The interval travels down

Every node passes its own value to one child as a new end of the interval. The left child keeps the same floor and takes the node as its ceiling, and the right child takes the node as its floor and keeps the same ceiling. So the interval narrows on the way down and never widens, and a node that is outside it is refused at the node itself.

The interval is open at both ends. A value equal to an ancestor is refused, which is what a repeated value is: the shape built from ten, ten and fifteen is refused at its second visit with `value 10 outside (none below, 10)`.

## The order is the same rule

The walk in order of a search tree increases, and a shape whose walk does not increase is not a search tree. The wrong shape above walks as five, ten, six, fifteen, twenty, and the descent is the six after the ten.

The ordered reading keeps the previous value of the walk and refuses any value that is not larger. On the wrong shape it refuses after three visits, one fewer than the bounded reading needs, because it reaches the six through the five and the ten.

## The counters

| Shape | Bounded | Visits | Ordered | Visits |
| --- | --- | --- | --- | --- |
| The lesson tree | valid | 7 | valid | 7 |
| Ten, five, fifteen, six, twenty | refused | 4 | refused | 3 |
| Ten, ten, fifteen | refused | 2 | refused | 2 |
| One node | valid | 1 | valid | 1 |
| Empty | valid | 0 | valid | 0 |

An empty shape is a search tree, because it holds nothing that could break the rule. A valid shape costs one visit per node in both readings, because neither can stop early.

## The code

The bounded reading, which carries the interval down as two numbers:

```java
    public boolean bounded(BstNode root) {
        return bounded(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        visits++;
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }
```

The ordered reading as a loop over an explicit stack, which keeps the previous value instead of an interval:

```java
    public boolean inorderStack(BstNode root) {
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        long previous = Long.MIN_VALUE;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            visits++;
            if (node.value <= previous) {
                return false;
            }
            previous = node.value;
            node = node.right;
        }
        return true;
    }
```

Both readings, the violation messages and the counters are in [BstValidate](../src/main/java/atlas/atbst/BstValidate.java).

## What it costs

| Reading | Visits | Space |
| --- | --- | --- |
| Children only | one per node | the height |
| Bounded recursion | one per node until the first refusal | the height |
| Ordered recursion | one per node until the first descent | the height |
| Ordered loop | one per node until the first descent | one stack |

The children-only reading is the same cost as the others and answers the wrong question, so the cost is not what separates them. The two correct readings differ only in what they carry down: an interval or the previous value.

![Diagram: the interval travels down](../diagrams/06-validate-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A node must lie inside its interval] --> B[The left child keeps the floor]
  B --> C[The right child keeps the ceiling]
  C --> D[So the interval narrows on the way down]
  D --> E[The walk in order must increase]
  E --> F[Both readings refuse the same shapes]
```

</details>

## Where this row leads

The ordered reading is the tool the next two rows use: the kth value and the kth largest are positions in that walk, and the floor and the ceiling are the same interval used as a question rather than as a check. Read [why the interval must travel](../explanations/val-bounds.md) and [what the order catches](../explanations/val-order.md) before the two practice problems.
