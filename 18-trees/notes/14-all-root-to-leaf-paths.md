[Trees](../README.md) | [Repository root](../../README.md)

# 14. All Root-to-Leaf Paths

## The problem in one line

Listing every root-to-leaf path needs a buffer that is filled on the way down and emptied on the way back, which is what backtracking means on a tree.

## Why a buffer and not a returned value

The [previous row](13-root-to-leaf-path-sum.md) carried one number down and read it at a leaf. A path itself cannot be carried that way, because it is a sequence rather than a value, and building a fresh list at every node would copy the same prefix over and over.

So the walk keeps one list and treats it as the path so far. A node is pushed before its children are visited, and popped when the visit returns. At a leaf the list holds exactly one path, and it is copied out because the walk is about to reuse it.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Its three paths are one, two, four; one, two, five; and one, three, six, in left to right order. Six visits, three leaves, three copies, and the longest path holds three values. The directions to the six are right, right, and the directions to the five are left, right.

## The code

The buffer pushed and popped around each visit:

```java
    private void collect(PathsNode node, List<Integer> path, List<List<Integer>> found) {
        visits++;
        path.add(node.value);
        deepest = Math.max(deepest, path.size());
        if (node.left == null && node.right == null) {
            leaves++;
            found.add(new ArrayList<>(path));
            copies++;
            path.remove(path.size() - 1);
            return;
        }
        if (node.left != null) {
            collect(node.left, path, found);
        }
        if (node.right != null) {
            collect(node.right, path, found);
        }
        path.remove(path.size() - 1);
    }
```

The engine with the directions walk, the array-form oracle and the two practice problems are in [PathWalk](../src/main/java/atlas/atpaths/PathWalk.java), [PathsOracle](../src/main/java/atlas/atpaths/PathsOracle.java), [Q988](../src/main/java/atlas/atpaths/Q988.java) and [Q2096](../src/main/java/atlas/atpaths/Q2096.java).

## What it costs

One visit per node and one push and pop per node, so the cost is linear in the nodes plus the size of what is written out. The buffer never holds more than the height of the tree, and one buffer serves every path.

## Where it goes wrong

- Forgetting the pop on the way back, so the next branch starts with the previous path still in the list.
- Storing the buffer itself rather than a copy, so every recorded path ends up the same.
- Recording a path at an internal node, which lists prefixes as paths.
- Building a fresh list at every node, which copies each prefix once per descendant.

The [buffer page](../explanations/walk-buffer.md) and the [copy page](../explanations/walk-copies.md) take the two halves apart, and the [comparison](../comparisons/walk-forms.md) sets three outputs side by side.

![Diagram: one buffer, every path](../diagrams/14-all-root-to-leaf-paths.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep one buffer for the path] --> B[Push a node on the way down]
  B --> C[At a leaf record a copy]
  C --> D[Pop the node on the way back]
  D --> E[So one buffer serves every path]
```

</details>
