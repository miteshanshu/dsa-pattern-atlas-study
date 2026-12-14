[Patterns](../README.md) | [Repository root](../README.md)

# Inorder + Two Pointers

## Central idea and why it works

A search tree's walk in order reads the values sorted. That single fact hands every pair question of the tree to the two-pointer question of a sorted array: the smallest value and the largest are compared, and the comparison decides which end to drop. A sum that is too small can only grow, so the smallest value has no partner left; a sum that is too large can only shrink, so the largest has no partner left. Each comparison removes one value for good, and the two ends meet after at most the size of the tree in moves.

The rules:

- Walk the tree in order before the pointers start, because the pointers need both ends.
- Compare the sum of the two ends with the target.
- Move the left end up when the sum is too small, and the right end down when it is too large.
- Stop when the sum matches, or when the two ends meet, which means no pair exists.
- Keep the order as a list when the tree is small, and as two iterators when its height is what matters.

## Complexity and when to choose it

The walk costs one visit per node and the pointers cost one move per step, so the time is the size of the tree and the space is the whole order. The alternative that saves space is a pair of iterators over the same order, one ascending and one descending, which costs the height of the tree in space and the same time.

Choose this form when the tree is a search tree, when the pair question is asked once, and when the whole order fits. Choose a set of the values read when the tree is not a search tree, or when the answer is likely to complete early in the walk. Choose two iterators when the order cannot be materialised.

## Template implementation

The walk, which produces the sorted list:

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

The pointers, which move one end at a time:

```java
        while (low < high) {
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

## Where it goes wrong

- Sorting the values again after the walk, which throws away the order the tree already gave.
- Moving the wrong end, which walks away from the pair instead of towards it.
- Stopping when the ends cross rather than when they meet, which misses the pair in the middle.
- Building the list on every question in a loop, which turns one walk into as many walks as there are questions.
- Using the form on a general tree, where the walk in order is not sorted.

The rules are taken apart on [the thirteenth lesson](../19-binary-search-trees-bst/notes/13-two-sum-in-bst.md), and [the two pointers](../19-binary-search-trees-bst/explanations/ts-pointers.md) shows the counts.

![Diagram: the order and the two ends](../patterns/diagrams/inorder-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk in order] --> B[The values arrive sorted]
  B --> C[Two ends decide]
  C --> D[One comparison drops one value]
  D --> E[The ends meet after at most the size]
```

</details>
