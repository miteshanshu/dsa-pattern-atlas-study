[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 02. Search in BST

## The problem in one line

A search in a search tree is one comparison per level: a value smaller than the node can only be on its left, a larger value only on its right, so the walk follows a single path from the root down to the value or to the empty reference where it would be.

## What the rule buys

The previous row fixed the rule and the two readings of it. This row spends the rule. Because every value on the left is smaller, a comparison against the root discards the whole left subtree or the whole right one, and the next comparison does the same again. The work is the length of the path, not the size of the tree.

Three things follow, and all three are used later in the chapter.

- The path of a search is the record of the comparisons, so a search can report where it went as well as what it found.
- A miss is not an error and costs the same as a hit at the same depth, because both end after the last comparison.
- A balanced tree has a path near the logarithm of its size, and a chain has a path of its own length.

## The lesson tree

The seven values of the previous row are inserted again: fifty, thirty, seventy, twenty, forty, sixty and eighty.

- Asking for forty compares fifty, then thirty, then forty, so the path is fifty, thirty, forty and the search takes three steps.
- Asking for forty-five compares the same three values and then meets the empty right reference of forty, so the miss also takes three steps and the path is the same.
- Asking for the root takes one step, and asking for twenty takes three, down the left edge.
- The same descent written as a recursion takes the same three steps, because each call is one comparison.

## The rank and the range

Two questions need the order rather than one path.

The rank of a value is the number of values smaller than it, and it is read by a walk that skips a whole subtree at a time: when a node is smaller than the value, its left subtree is smaller too, so its size is added without being visited. On the lesson tree, three values are smaller than fifty, and the walk that counts them asks three nodes.

A range asks for every value between two bounds. A node below the range cannot have anything useful on its left, and a node above the range cannot have anything on its right, so each step drops one side. On the lesson tree the window from thirty-five to sixty-five answers forty, fifty and sixty after five visits, while reading the whole tree would take seven.

## Merging two orders

Two search trees can be read into one sorted list by walking each in order and then merging the two lists, one comparison per output value. On the lesson tree split into fifty with thirty and seventy, and forty with sixty and eighty, the merged order is thirty, forty, fifty, sixty, seventy and eighty in six outputs.

## The code

The descent is a loop that moves one reference and compares once per move:

```java
    public BstNode find(BstNode root, int value) {
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value == node.value) {
                return node;
            }
            node = value < node.value ? node.left : node.right;
        }
        return null;
    }
```

The class that holds the descent, the recursion, the rank, the range and the merge is in [BstSearch](../src/main/java/atlas/atbst/BstSearch.java), and the tree it searches is built by [BstEngine](../src/main/java/atlas/atbst/BstEngine.java).

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| Find or miss | the depth | one reference |
| Rank | the depth | the depth |
| Range | the depth plus the hits | the depth |
| Merge two trees | the two sizes | the two sizes |

![Diagram: one comparison per level](../diagrams/02-search-in-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare with the root] --> B[Smaller goes left]
  B --> C[Larger goes right]
  C --> D[One comparison per level]
  D --> E[A missing value ends at a leaf]
  E --> F[The walk in order reads them sorted]
```

</details>

## Where this row leads

The next row inserts a value by descending the same way and hanging the new node on the empty reference where the search stopped. The rows after that delete a node, find the two extremes at the ends of the same edges, and read the order for the kth value. Read [the path a search leaves](../explanations/sr-path.md) and [what the order answers](../explanations/sr-order.md) before the two practice problems.
