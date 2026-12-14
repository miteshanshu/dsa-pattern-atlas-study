[Patterns](../README.md) | [Repository root](../README.md)

# Ordering Invariant

## Central idea and why it works

A search tree is a binary tree plus one rule about subtrees: every value in a node's left subtree is smaller than the node, and every value in its right subtree is larger. The rule is called an invariant because it holds at every node at once, and because everything else the structure promises follows from it: the walk in order reads the values sorted, a search discards a subtree at each step, the smallest value sits at the end of the left edges, and the largest at the end of the right ones.

The rules:

- State the rule over subtrees, never over a node and its two children alone.
- Carry an open interval down the walk: the left child lowers the ceiling to the node's value, the right child raises the floor.
- Refuse a value equal to either end, because a search tree has one place for each value.
- Read the order in order whenever the question is about neighbours, extremes or a sorted sequence.
- Keep the two array forms apart: a slot keeps its holes and a queue skips them.
- Build a wrong shape deliberately when the point is to test the check, because insertion can never produce one.

## Complexity and when to choose it

Search, insert and the two extremes cost the height of the tree, which is the logarithm of the size when the tree stays balanced and the size itself when the insertions arrive sorted. The walk in order and the bounded check cost one visit per node, with the height as extra space for the recursion.

Choose the bounded reading whenever the question is whether a shape obeys the rule, or which node breaks it. Choose the ordered walk whenever the question is about the sorted sequence, which is most of the rest of this chapter: the kth value, the successor, the closest pair, the two-sum pair, the swap that broke the order.

## Template implementation

The row's engine: the interval travels down with every call, and both ends are open.

```java
    private static boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }
```

## Where it goes wrong

- Comparing each node with its own children, which accepts a shape where a deep value sits on the wrong side of an ancestor.
- Using a closed interval, which accepts a repeated value.
- Deciding the rule from the sorted order alone, which answers yes or no but never says which node broke it.
- Reading a judge's level-order array in the slot form, which moves a value that hangs below a hole.
- Assuming a search tree is balanced, when a sorted insertion order turns it into a chain.
- Searching a subtree that the rule has already ruled out, which costs the logarithm and returns the linear time.

The rule is taken apart on the [first lesson](../19-binary-search-trees-bst/notes/01-bst-properties.md), and [why the cheap check fails](../19-binary-search-trees-bst/explanations/bp-local-global.md) and [how the interval travels](../19-binary-search-trees-bst/explanations/bp-bounds.md) show the two readings at work.

![Diagram: the ordering invariant](diagrams/ordering-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Smaller values go left] --> B[Larger values go right]
  B --> C[Every subtree repeats the rule]
  C --> D[An open interval travels down]
  D --> E[A node outside it breaks the rule]
  E --> F[Inorder is then sorted]
```

</details>
