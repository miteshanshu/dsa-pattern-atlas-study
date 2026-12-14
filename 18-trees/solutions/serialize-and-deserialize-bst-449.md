[Trees](../README.md) | [Repository root](../../README.md)

# 449. Serialize and Deserialize BST

## The statement

Write a binary search tree out as one string and read it back into the same tree. The values are unique and the tree obeys the search order.

## Hints

1. The preorder of a search tree is enough on its own, because the order fixes where each value belongs.
2. Write the values with no markers, so the text is as short as the list of values.
3. Read them back while carrying the range each subtree may hold, and tighten that range as you descend.

## The solution

```java
public final class Q449 {

    private static int[] values;
    private static int at;

    private Q449() {
    }

    /** The preorder of a search tree, which is enough to rebuild it because the values are ordered. */
    public static String serialize(CodeNode root) {
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private static void write(CodeNode node, StringBuilder out) {
        if (node == null) {
            return;
        }
        if (out.length() > 0) {
            out.append(',');
        }
        out.append(node.value);
        write(node.left, out);
        write(node.right, out);
    }

    /** Rebuilds the tree from the preorder alone, using the search order as the bounds. */
    public static CodeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] parts = data.split(",");
        values = new int[parts.length];
        for (int index = 0; index < parts.length; index++) {
            values[index] = Integer.parseInt(parts[index]);
        }
        at = 0;
        return build(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static CodeNode build(int low, int high) {
        if (at >= values.length || values[at] < low || values[at] > high) {
            return null;
        }
        int value = values[at++];
        CodeNode node = new CodeNode(value);
        node.left = build(low, value);
        node.right = build(value, high);
        return node;
    }
}
```

## Why it is right

In a search tree every value in a node's left subtree is smaller than the node and every value in its right subtree is larger. So the reader knows, from the bounds alone, whether the next value belongs in the current subtree: if it falls outside the range, that subtree is finished. The preorder writes each node before its subtrees, so the next value is always the top of the next subtree to build. Together, the order of the text and the bounds rebuild the tree with no markers.

## Cost

One token per value, so the text is linear in the nodes, and reading is linear because each value is consumed once. The recursion holds one path, so its extra space is the height.

## Edges

- A seven-node search tree costs seven tokens, `5,3,2,4,8,7,9`.
- A chain written as three, two, one reads back as a chain down the left.
- A single node costs one token.
- The bounds are open at the ends, so the smallest and largest values both fit.

![Diagram: the bounds rebuild](../diagrams/code-solution-449.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the preorder] --> B[No markers needed]
  B --> C[Read with bounds]
  C --> D[A value outside ends the subtree]
```

</details>
