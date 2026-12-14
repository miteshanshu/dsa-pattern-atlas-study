[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 13. Two Sum in BST

## The problem in one line

Two values of a search tree add to a target, and the walk in order hands the question to two pointers, because that walk reads the values sorted.

## Why the order is the answer

The walk in order of a search tree reads every value from the smallest to the largest, so the tree's values arrive as a sorted array without being sorted. A pair that adds to a target is then the pair question of a sorted array: the smallest value and the largest are compared, and the comparison says which pointer has to move. A sum that is too small can only grow by dropping the smallest value, and a sum that is too large can only shrink by dropping the largest.

The walk costs one visit per node and the pointers cost one move per step, so the whole question costs the size of the tree plus at most the size again in moves.

## The lesson tree

The seven values of the earlier rows are built again, and the walk reads them in order.

| Target | Pair | Reads | Moves |
| --- | --- | --- | --- |
| 60 | 20 and 40 | 7 | 5 |
| 90 | 20 and 70 | 7 | 2 |
| 100 | 20 and 80 | 7 | 1 |
| 95 | none | 7 | 6 |

The walk always reads all seven values, because the pointers cannot start until the order is complete. The moves are where the saving is: a target that the two ends already answer costs one move, and a target with no pair costs six.

## The second reading

A set answers the same question from the other side. Every node asks whether the value that would complete the pair has already been read, and the answer arrives before the node's own value is stored. No order is needed, so the walk can be any walk, and the search stops as soon as a complement is found.

| Target | Found | Reads | Lookups |
| --- | --- | --- | --- |
| 60 | yes | 4 | 4 |
| 90 | yes | 4 | 4 |
| 100 | yes | 5 | 5 |
| 95 | no | 7 | 7 |

The set reads four nodes for the first target because the pair is complete at the fortieth value, and it reads all seven only when no pair exists. That is the trade: the set can stop early, and the ordered walk cannot.

## The two routes side by side

| Question | Answer |
| --- | --- |
| The routes of 60 | order 20+40 after 7 reads and 5 moves, set true after 4 reads and 4 lookups |
| The routes of 95 | order none after 7 reads and 6 moves, set false after 7 reads and 7 lookups |
| The routes of an empty tree | order none after 0 reads and 0 moves, set false after 0 reads and 0 lookups |

## The code

The walk in order, which fills the sorted list:

```java
    private void build(BstNode node) {
        if (node == null) {
            return;
        }
        build(node.left);
        visits++;
        order.add(node.value);
        build(node.right);
    }
```

The two pointers, which move one end at a time:

```java
        while (low < high) {
            steps++;
            int sum = order.get(low) + order.get(high);
            if (sum == target) {
                return new int[] {order.get(low), order.get(high)};
            }
            if (sum < target) {
                low++;
            } else {
                high--;
            }
        }
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The pair from the walk and two pointers | the size, plus the moves | the whole order |
| The pair from a set | the nodes read before the complement | the values read |
| The pair from two iterators | the size, at one stack per end | the height of the tree |

The third line is the one this row does not code: two iterators over the order, one from the smallest and one from the largest, answer the same question with a stack per end instead of the whole list. It costs the height in space, which matters on a tree that does not fit in memory.

![Diagram: the order and the two ends](../diagrams/13-two-sum-in-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree in order] --> B[The values arrive sorted]
  B --> C[Compare the two ends]
  C --> D[Too small: drop the smallest]
  D --> E[Too large: drop the largest]
```

</details>

## Where this row leads

The next row builds an iterator over the same order, which is the third line of the table above. Read [the two pointers](../explanations/ts-pointers.md) and [the set](../explanations/ts-set.md) before the two practice problems.
