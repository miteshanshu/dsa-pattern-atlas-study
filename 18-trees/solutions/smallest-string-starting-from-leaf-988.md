[Trees](../README.md) | [Repository root](../../README.md)

# 988. Smallest String Starting From Leaf

## The statement

Each node of a binary tree holds a number from zero to twenty-five, standing for a letter. Return the lexicographically smallest string that starts at a leaf and ends at the root, where a shorter prefix of a string is smaller than the longer one.

## Hints

1. A word from a leaf to the root is built by putting each letter in front of what is already there.
2. Pass the reading down, so a leaf already holds its whole word.
3. Keep the smallest word, comparing whole strings rather than lengths.

## The solution

```java
public final class Q988 {

    private Q988() {
    }

    public static String smallestFromLeaf(PathsNode root) {
        if (root == null) {
            return "";
        }
        return descend(root, "");
    }

    private static String descend(PathsNode node, String above) {
        String here = (char) ('a' + node.value) + above;
        if (node.left == null && node.right == null) {
            return here;
        }
        String best = null;
        if (node.left != null) {
            best = descend(node.left, here);
        }
        if (node.right != null) {
            String other = descend(node.right, here);
            if (best == null || other.compareTo(best) < 0) {
                best = other;
            }
        }
        return best;
    }
}
```

## Why it is right

The reading passed to a child holds the letters from that child's parent up to the root, so putting the current letter in front gives the reading from the current node up to the root. At a leaf that is the whole word.

Every root-to-leaf path reaches exactly one leaf, so comparing the words returned from the leaves compares every candidate. The string comparison already treats a shorter word as smaller when it is a prefix, which is the rule the statement gives.

## Cost

One visit per node, and the work at each node is one string of at most the depth, so the cost is the number of nodes times the depth in the worst case. The extra space is the depth for the recursion plus the strings it builds.

## Edges

- `[0, 1, 2, 3, 4, 3, 4]` answers `dba`.
- `[25, 1, 3, 1, 3, 0, 2]` answers `adz`.
- `[2, 2, 1, null, 1, 0, null, 0]` answers `abc`.
- A single node answers its own letter, and the empty tree answers an empty string.

![Diagram: the reading passed down](../diagrams/walk-solution-988.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Add this letter in front] --> B[Pass the reading down]
  B --> C[A leaf has a whole word]
  C --> D[Keep the smallest]
```

</details>
