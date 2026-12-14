[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 09. Floor and Ceil

## The problem in one line

The floor of a value is the largest value not above it and the ceiling is the smallest value not below it, and one descent answers both by keeping the best candidate seen so far.

## Why a descent answers it

The rule of a search tree says everything on a node's left is smaller and everything on its right is larger. So when a node is smaller than the target it is a candidate for the floor and nothing below it on the left can beat it, because those values are smaller still; the descent goes right. When the node is larger it is a candidate for the ceiling and the descent goes left.

The answer is the last candidate of the right kind, which is why the descent keeps it: the node that ends the descent is not necessarily the closest one.

## The lesson tree

The seven values of the earlier rows are built again, and the targets are forty-five, forty, ten and ninety.

| Target | Floor | Steps | Ceiling | Steps |
| --- | --- | --- | --- | --- |
| 45 | 40 | 3 | 50 | 3 |
| 40 | 40 | 3 | 40 | 3 |
| 10 | none | 3 | 20 | 3 |
| 90 | 80 | 3 | none | 3 |

Every target costs three comparisons on this tree, because the descent reaches a leaf before it stops. The two answers of one target are found by two descents that follow the same values and differ only in which side they take at each node.

## The path of one target

Forty-five is compared with fifty, which is larger, so the descent goes left and fifty becomes the ceiling candidate. It is compared with thirty, which is smaller, so thirty becomes the floor candidate and the descent goes right. It is compared with forty, which is smaller, so the floor becomes forty and the descent goes right into nothing.

| Node | Compared with 45 | Candidate kept | Next |
| --- | --- | --- | --- |
| 50 | larger | ceiling 50 | left |
| 30 | smaller | floor 30 | right |
| 40 | smaller | floor 40 | right |
| none | the descent ends | floor 40, ceiling 50 | stop |

## The exact value

When a node equals the target, the answer is the target for both questions and the descent stops. Forty is found after three comparisons, and the same three comparisons answer both ends of the question.

## When an end is missing

A target below every value has no floor, and a target above every value has no ceiling. The row returns a missing answer rather than a placeholder, because a placeholder compares like a real value: ten has no floor and ninety has no ceiling, and the answer says so.

## The code

The floor, which keeps the last smaller candidate:

```java
    public Integer floor(BstNode root, int target) {
        Integer best = null;
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (node.value == target) {
                return target;
            }
            if (node.value < target) {
                best = node.value;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return best;
    }
```

The ceiling is the same loop with the two comparisons exchanged, and both have a recursion that carries the candidate down the calls.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The floor or the ceiling | one comparison per level | one reference |
| Both of one target | two descents | one reference |
| The same from a sorted walk | one visit per node | the height |

![Diagram: one descent, two answers](../diagrams/09-floor-and-ceil.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare the node with the target] --> B[Smaller: a floor candidate, go right]
  B --> C[Larger: a ceiling candidate, go left]
  C --> D[Equal: both answers at once]
  D --> E[The last candidate is the answer]
  E --> F[No candidate means no floor or no ceiling]
```

</details>

## Where this row leads

The next two rows ask the same question about neighbours: the successor is the ceiling of a value that is in the tree, and the predecessor is its floor. Read [why the candidate is kept](../explanations/fc-candidates.md) and [what the two ends mean](../explanations/fc-ends.md) before the two practice problems.
