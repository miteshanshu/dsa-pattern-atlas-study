[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1305. All Elements in Two Binary Search Trees

## The statement

Given two search trees, return one list holding every value of both trees in ascending order.

## Hints

1. Each tree can be read into a sorted list with one walk in order.
2. Two sorted lists merge with one comparison per output value.
3. Duplicates are kept, because the answer holds every value of both trees.

## The solution

```java
public final class Q1305 {

    private Q1305() {
    }

    public static List<Integer> getAllElements(BstNode first, BstNode second) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        read(first, a);
        read(second, b);
        List<Integer> out = new ArrayList<>(a.size() + b.size());
        int i = 0;
        int j = 0;
        while (i < a.size() && j < b.size()) {
            out.add(a.get(i) <= b.get(j) ? a.get(i++) : b.get(j++));
        }
        while (i < a.size()) {
            out.add(a.get(i++));
        }
        while (j < b.size()) {
            out.add(b.get(j++));
        }
        return out;
    }

    private static void read(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        read(node.left, out);
        out.add(node.value);
        read(node.right, out);
    }
}
```

## What it costs

The two walks cost one visit per node and the merge costs one comparison per output value, so the time is linear in the total size and the space is the two lists.

## On the official examples

- `[2, 1, 4]` and `[1, 0, 3]` give `[0, 1, 1, 2, 3, 4]`, where the repeated one comes from both trees.
- `[1, null, 8]` and `[8, 1]` give `[1, 1, 8, 8]`. The second tree is eight with one on its left, which is a search tree, and both trees hold the same two values.

## What to watch

- Dropping duplicates, which loses values the answer needs.
- Merging the two trees node by node instead of reading each order first, which needs two stacks.
- Reading a level-order array in the slot form, which turns a valid tree into a different shape.

![Diagram: two orders merged](../diagrams/sr-solution-1305.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the first tree in order] --> B[Read the second in order]
  B --> C[Walk both lists together]
  C --> D[Take the smaller one]
  D --> E[Six values from two trees]
```

</details>

## Where to read next

[The practice route](../problem-sets/sr-practice.md) lists both problems in the order this row recommends.
