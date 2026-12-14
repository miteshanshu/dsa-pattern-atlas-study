[Trees](../README.md) | [Repository root](../../README.md)

# 1104. Path In Zigzag Labelled Binary Tree

## The statement

In an infinite binary tree the rows are numbered from one and labelled in row order, left to right on odd rows and right to left on even rows. Given a label, return the labels from the root down to it.

## Hints

1. A label's row is the position of its highest set bit, and the row's labels run from two to that row minus one up to two to the next row minus one.
2. On an even row the labels run backwards, so the position from the left is the row's last label minus the label.
3. Halving that position gives the parent's position in the row above, which has to be turned back into a label.

## The solution

```java
public final class Q1104 {

    private Q1104() {
    }

    public static List<Integer> pathInZigZagTree(int label) {
        List<Integer> path = new ArrayList<>();
        int level = 31 - Integer.numberOfLeadingZeros(label);
        int at = label;
        while (at >= 1) {
            path.add(at);
            int first = 1 << level;
            int last = (1 << (level + 1)) - 1;
            at = (first + last - at) / 2;
            level--;
        }
        Collections.reverse(path);
        return path;
    }
}
```

## Why it is right

Every node's parent sits at half its position from the left of its own row, because the rows are filled left to right in the underlying tree. The zigzag only changes which label a position carries: on an odd row the position counts up from the first label, and on an even row it counts down from the last. So converting the label to a position, halving, and converting back gives the parent at each step, and repeating until the root lists the path.

## Cost

Each step halves the label, so the walk takes one step per level and the path has one entry per level. The time is the height of the tree and the space is the path itself.

## Edges

- The first example answers one, three, four, fourteen.
- The second example answers one, two, six, ten, twenty-six.
- A label of one answers the root alone.
- The rows alternate, so the same position gives different labels on consecutive rows.

![Diagram: the mirrored parent](../diagrams/count-solution-1104.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the row] --> B[Mirror on even rows]
  B --> C[Halve the position]
  C --> D[Turn it back into a label]
```

</details>
