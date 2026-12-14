[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 11. Inorder Predecessor

## The problem in one line

The predecessor of a value is the previous value of the order: the rightmost value of its left subtree when it has one, and otherwise the last ancestor the descent went right from.

## The two cases

Everything on a node's left is smaller, so the previous value is somewhere there, and the largest of those values is the rightmost of the left subtree. When the node has no left subtree, the previous value is above it: the last ancestor smaller than the node whose right side holds it.

The descent records that ancestor as it looks for the value, so one pass answers both cases, exactly as the successor row did from the other side.

## The lesson tree

The seven values of the earlier rows are built again.

| Value | Predecessor | Steps | The walk's visits |
| --- | --- | --- | --- |
| 50 | 40 | 2 | 5 |
| 40 | 30 | 3 | 6 |
| 20 | none | 3 | 7 |
| 80 | 70 | 3 | 2 |
| 45 | none | 3 | 5 |

The predecessor of fifty is the forty below its left child, because the thirty has a right child and the rightmost of that subtree is the forty. The predecessor of forty is the thirty above it, because forty has no left subtree.

## The two routes

The descent keeps a record and costs the depth of the value plus one edge. A walk of the order from the top can find the same answer by stopping at the first value below the target, which costs more on most shapes and much less on one.

| Value | Descent | Steps | Walk | Visits |
| --- | --- | --- | --- | --- |
| 50 | 40 | 2 | 40 | 5 |
| 40 | 30 | 3 | 30 | 6 |
| 20 | none | 3 | none | 7 |
| 80 | 70 | 3 | 70 | 2 |

The walk is cheaper only for a value near the top of the order, because it starts at the largest value: eighty is the first value it reads, and seventy is the second.

## Where the two routes disagree

For a value that is not in the tree the descent answers nothing, because a value with no node has no predecessor. The walk answers the largest value below it, because that is what stopping at the first value below the target finds.

| Question | Descent | Walk |
| --- | --- | --- |
| The predecessor of 45 | none | 40 |
| The predecessor of 50 | 40 | 40 |

The walk is therefore the floor question of the earlier row rather than the predecessor question, and the difference only shows up for a value that is absent.

## The code

The descent, which records the last ancestor it went right from:

```java
    public Integer predecessor(BstNode root, int value) {
        BstNode node = root;
        BstNode ancestor = null;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value > node.value) {
                ancestor = node;
                node = node.right;
            } else if (value < node.value) {
                node = node.left;
            } else {
                if (node.left != null) {
                    return rightmost(node.left);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
    }
```

The walk, which stops at the first value below the target:

```java
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.right;
            }
            node = stack.pop();
            steps++;
            path.add(node.value);
            if (node.value < value) {
                return node.value;
            }
            node = node.left;
        }
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The predecessor by descent | the depth plus one edge | one reference |
| The predecessor by walk | the position of the value in the order | one stack |
| The floor of a value that may be absent | the walk, or the floor descent of the earlier row | one stack |

![Diagram: two cases and two routes](../diagrams/11-inorder-predecessor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the value] --> B[Has a left subtree?]
  B --> C[Yes: the rightmost value below it]
  C --> D[No: the last ancestor smaller than it]
  D --> E[A walk can answer instead, at a different cost]
```

</details>

## Where this row leads

The next row asks about two values at once, the lowest node whose subtree holds both, which uses the same ordering and the same ancestors. Read [the two cases](../explanations/pd-cases.md) and [the walk](../explanations/pd-walk.md) before the two practice problems.
