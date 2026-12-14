[Trees](../README.md) | [Repository root](../../README.md)

# 21. Symmetric Tree

## The problem in one line

A tree is symmetric when its left subtree is the mirror of its right one, so the check compares two subtrees at once and crosses their children on the way down.

## Why it is not a same-tree check

The next row's identical-trees check compares left with left and right with right. A mirror check compares left with right instead. The two are one line apart in the recursion and they answer different questions: a tree can be its own mirror without its two subtrees being equal.

## The pairing

The root is not compared with anything. The first pair is its two children, and after that every pair is a crossed one: the left child of the left subtree with the right child of the right subtree, and the right child of the left subtree with the left child of the right subtree.

Two nodes pair up when both are empty, or when both exist, hold the same value, and their own crossed children pair up. Anything else fails at once.

## On the lesson tree

The lesson tree has one at the root, two and three below it. The first pair is two and three, whose values differ, so the check answers false after a single comparison.

A mirror tree of seven nodes, one at the root with two on each side, three and four under the left two and four and three under the right two, answers true after seven pairs: two against two, three against three, four against four, and four empty pairs below them.

## The code

The crossed comparison:

```java
    private boolean mirror(SymNode a, SymNode b) {
        pairs++;
        if (a == null || b == null) {
            return a == b;
        }
        if (a.value != b.value) {
            return false;
        }
        return mirror(a.left, b.right) && mirror(a.right, b.left);
    }
```

The engine with the check and the flip, the array-form oracle and the two practice problems are in [SymMirror](../src/main/java/atlas/atsym/SymMirror.java) and the files beside it.

## What it costs

A failing tree costs one comparison per pair it reaches, so a mismatch near the root costs almost nothing. A true mirror costs one comparison per pair of positions, which is linear in the nodes, and the recursion holds one path, so the extra space is the height.

## Where it goes wrong

- Comparing left with left, which answers a different question.
- Treating one empty side as a match.
- Comparing the root with itself instead of its two children.
- Recursing before the values are compared, which does work the answer does not need.

The [mirror page](../explanations/sym-mirror.md) and the [cost page](../explanations/sym-cost.md) take the two halves apart, the [comparison](../comparisons/sym-forms.md) sets the two checks side by side, and the [guide](../../patterns/mirror-recursion.md) carries the technique.

![Diagram: the crossed comparison](../diagrams/21-symmetric-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare the two children] --> B[Cross their children]
  B --> C[Compare left with right]
  C --> D[And right with left]
  D --> E[The tree is its own mirror]
```

</details>
