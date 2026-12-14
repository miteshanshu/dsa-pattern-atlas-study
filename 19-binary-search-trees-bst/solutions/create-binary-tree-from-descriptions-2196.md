[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 2196. Create Binary Tree From Descriptions

## The statement

Given rows of parent, child and side, build the binary tree they describe and return its root.

## Hints

1. Create a node the first time a value is seen, and keep it in a map so it can be linked later.
2. Link each child to its parent on the side the row names.
3. The root is the one value that never appears as a child.

## The solution

```java
public final class Q2196 {

    private Q2196() {
    }

    public static BstNode createBinaryTree(int[][] descriptions) {
        Map<Integer, BstNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        for (int[] row : descriptions) {
            BstNode parent = nodes.computeIfAbsent(row[0], BstNode::new);
            BstNode child = nodes.computeIfAbsent(row[1], BstNode::new);
            children.add(row[1]);
            if (row[2] == 1) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }
        for (int[] row : descriptions) {
            if (!children.contains(row[0])) {
                return nodes.get(row[0]);
            }
        }
        return null;
    }
}
```

## What it costs

One pass to create and link every row, and one pass to find the value that is never a child, so the time is linear in the number of rows and the space is one node per distinct value.

## On the official examples

- The five rows of the first example give `[50, 20, 80, 15, 17, 19]`, where fifty is the root because it is never a child.
- The three rows of the second example give `[1, 2, null, null, 3, 4]`, a chain that bends right and then left.

## What to watch

- Assuming the rows arrive in level order, which they need not.
- Creating a second node for a value that was already seen, which loses the links made earlier.
- Picking the first row's parent as the root, when the root is the value never named as a child.

![Diagram: the root is never a child](../diagrams/del-solution-2196.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Create each value once] --> B[Link each child to its parent]
  B --> C[Record every child]
  C --> D[The root is the value never a child]
  D --> E[Return it]
```

</details>

## Where to read next

[The practice route](../problem-sets/del-practice.md) lists both problems in the order this row recommends.
