[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 669. Trim a Binary Search Tree

## The statement

Given the root of a search tree and two bounds, return the same tree with only the values inside the bounds kept, and with the relative order of what remains unchanged.

## Hints

1. A value below the lower bound has nothing usable on its left, so its right subtree answers for it.
2. A value above the upper bound is the mirror case: its left subtree answers for it.
3. A value inside the bounds keeps both sides, each trimmed the same way.

## The solution

```java
public final class Q669 {

    private Q669() {
    }

    public static BstNode trimBST(BstNode root, int low, int high) {
        if (root == null) {
            return null;
        }
        if (root.value < low) {
            return trimBST(root.right, low, high);
        }
        if (root.value > high) {
            return trimBST(root.left, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }
}
```

## What it costs

One visit per kept path, so linear time in the worst case, and the extra space is the height of the recursion. The tree is rewired in place, so nothing is copied.

## On the official examples

- `[1, 0, 2]` with the window from one to two gives `[1, null, 2]`, because the zero leaves with its own subtree.
- `[3, 0, 4, null, 2, null, null, 1]` with the window from one to three gives `[3, 2, null, 1]`, because the four leaves and the two rises with its own left child.

The lesson tree of this row, seven values from twenty to eighty, trimmed to the window from thirty to sixty, gives fifty with thirty below on the left, forty below that, and sixty on the right.

## What to watch

- Returning the node itself for a value outside the window instead of the subtree that answers for it.
- Trimming only one side of a node that is inside the window.
- Reading the array in the slot form: the second official example needs the queue form, because its one hangs below a node that a hole would cut off.

![Diagram: a value outside the window](../diagrams/bp-solution-669.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value below the window] --> B[Take its right subtree]
  B --> C[A value above the window]
  C --> D[Take its left subtree]
  D --> E[A value inside keeps both sides]
  E --> F[Official answer keeps three]
```

</details>

## Where to read next

[The practice route](../problem-sets/bp-practice.md) lists both problems in the order this row recommends.
