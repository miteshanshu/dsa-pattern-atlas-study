[Trees](../README.md) | [Repository root](../../README.md)

# 297. Serialize and Deserialize Binary Tree

## The statement

Write a tree out as one string and read that string back into the same tree. Any code is allowed, as long as the round trip keeps the shape and the values.

## Hints

1. Write a node before its subtrees, so the reader meets the root first.
2. Write a marker in place of every empty child, because a list of values alone does not fix the shape.
3. Read one token per step, and let a marker return an empty child at once.

## The solution

```java
public final class Q297 {

    private Q297() {
    }

    public static String serialize(CodeNode root) {
        StringBuilder out = new StringBuilder();
        write(root, out);
        return out.toString();
    }

    private static void write(CodeNode node, StringBuilder out) {
        if (out.length() > 0) {
            out.append(',');
        }
        if (node == null) {
            out.append('#');
            return;
        }
        out.append(node.value);
        write(node.left, out);
        write(node.right, out);
    }

    public static CodeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        Deque<String> parts = new ArrayDeque<>();
        for (String part : data.split(",")) {
            parts.add(part);
        }
        return read(parts);
    }

    private static CodeNode read(Deque<String> parts) {
        String part = parts.poll();
        if (part == null || part.equals("#")) {
            return null;
        }
        CodeNode node = new CodeNode(Integer.parseInt(part));
        node.left = read(parts);
        node.right = read(parts);
        return node;
    }
}
```

## Why it is right

The writer emits the root, then the whole left subtree, then the whole right subtree, and a marker wherever a child is missing. The reader therefore always knows what the next token means: a value starts a subtree, a marker ends one. Because the writer emits exactly the markers the reader consumes, the tokens never run out early and never leave anything unread, so the tree that comes back has the same values in the same places.

## Cost

One token per value and one per empty place, so the text is linear in the nodes and reading is linear in the tokens. The reader holds the tokens in a queue and the recursion holds a path, so its extra space is the text plus the height.

## Edges

- The lesson's five values cost eleven tokens, and the round trip keeps the shape.
- A single node costs three tokens: its value and its two empty children.
- An empty tree costs one marker and reads back as nothing.
- Negative values are written as they are, which is why the separator must be a character a value cannot contain.

![Diagram: the depth-first code](../diagrams/code-solution-297.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the value] --> B[Then the left subtree]
  B --> C[Then the right subtree]
  C --> D[A marker per empty child]
  D --> E[Read one token per step]
```

</details>
