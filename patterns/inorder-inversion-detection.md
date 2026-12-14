[Patterns](../README.md) | [Repository root](../README.md)

# Inorder Inversion Detection

![Diagram: the inversion detection](diagrams/inorder-inversion-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the tree in order] --> B[Compare each value with the one before]
  B --> C[Descents mark the misplaced values]
  C --> D[First descent gives the larger]
  C --> E[Last descent gives the smaller]
  D --> F[Exchange them and the order increases]
  E --> F
```

</details>

## Central idea and why it works

A search tree read in order gives its values in increasing order. So a value that is out of place shows up as a descent, a value smaller than the one before it, and the places where the order stops increasing are enough to name the values to exchange.

The pass keeps one remembered previous node and compares each new value against it. Three things are recorded:

- the larger value of the first descent, kept the first time a descent appears;
- the smaller value of the last descent, overwritten every time a descent appears;
- how many descents there were, which says whether the two values are neighbours in the order.

Neighbours in the order break it once, so the single descent names both. Values far apart break it twice, and the two ends name them separately. That is why the first descent is kept and the last is overwritten rather than both coming from the same place.

## Complexity and when to choose it

One pass, one comparison per adjacent pair, and two references of state. The recursion costs the height of the tree, and the collected-array form costs the whole tree in space instead.

Choose it when the tree is already known to hold exactly two misplaced values, which is the shape of the repair question. It also answers the neighbouring questions with the same pass: whether the order ever stops increasing at all is the validation question, and where equal values sit in runs is the mode question.

It is the wrong tool when the tree may hold any number of misplaced values, or when the shape itself has to change: the pass names values, not links, and a repair that changes the shape needs a rebuild.

## Template implementation

```java
    /** Reads the tree once in order and records where it stops increasing. */
    public BstSwaps detect() {
        order.clear();
        previous = null;
        first = null;
        second = null;
        inversions = 0;
        comparisons = 0;
        walk(root);
        return this;
    }

    private void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        order.add(node);
        if (previous != null) {
            comparisons++;
            if (previous.value > node.value) {
                inversions++;
                if (first == null) {
                    first = previous;
                }
                second = node;
            }
        }
        previous = node;
        walk(node.right);
    }
```

## Where it goes wrong

- Taking both values from the first descent, which repairs neighbours in the order and fails on a pair that is far apart.
- Taking both values from the last descent, which keeps the smaller value and loses the larger one.
- Reading the number of descents as the number of exchanges, when two descents are still one exchange.
- Comparing with `>=` in the validation reading, which rejects a tree that repeats a value where the question allows it.
- Forgetting that a value never changes in this chapter's node, so a repair is a rebuild with the two values exchanged rather than a field assignment.

The same pass with different bookkeeping answers the two practice readings of this row: [Validate Binary Search Tree](../19-binary-search-trees-bst/solutions/validate-binary-search-tree-98.md) asks whether a descent ever appears, and [Find Mode in Binary Search Tree](../19-binary-search-trees-bst/solutions/find-mode-in-binary-search-tree-501.md) counts runs of equal values as they arrive.
