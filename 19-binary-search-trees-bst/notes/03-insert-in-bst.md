[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 03. Insert in BST

## The problem in one line

An insert is a search that fails: the descent follows one side per comparison, stops at the empty reference where the value belongs, and hangs the new node there, so the order the tree promises survives and the cost is the depth it reached.

## Why the empty reference is the place

The rule says where a value may sit. Every value smaller than a node belongs somewhere below its left side and every larger value below its right, so a comparison narrows the possible places by one subtree at a time. When the reference the walk wants is empty, there is nowhere else the value could go without breaking the rule, so that empty place is the only correct one.

Two consequences follow.

- The insert compares exactly the nodes a search for that value would compare, so an insert and a miss cost the same.
- The new node always arrives as a leaf, so an insert never moves an existing node and never changes an existing relation.

## The lesson tree

The seven values of the previous rows are inserted one at a time: fifty, thirty, seventy, twenty, forty, sixty and eighty. Building the whole tree takes ten comparisons, because the root costs nothing and each later value costs the length of its own path.

- Inserting ninety compares fifty, seventy and eighty, then hangs ninety on eighty's empty right link. Three comparisons, and the height grows from two to three.
- Inserting ten compares fifty, thirty and twenty, then hangs ten on twenty's empty left link. Three comparisons, and the height also grows to three.
- Inserting a value that is already there changes nothing, because the walk stops on the node that holds it.

## The arrival order decides the shape

The same seven values can make a shallow tree or a chain, and the difference is only the order they arrive in.

| Arrival order | Height | Comparisons |
| --- | --- | --- |
| 50, 30, 70, 20, 40, 60, 80 | 2 | 10 |
| 4, 2, 6, 1, 3, 5, 7 | 2 | 10 |
| 1, 2, 3, 4, 5, 6, 7 | 6 | 21 |

A sorted arrival sends every value to the right of the one before it, so the tree is a chain and its height is one less than its size. A mixed arrival keeps the tree shallow. This is why a search tree is only as good as the order that filled it, and why the balanced forms exist.

## The two forms

The loop keeps one reference and rewires the empty link it found. The recursion returns the subtree it was given, with the new node already hung inside it, so the same comparisons are made and the rewiring happens on the way back up. Both take the same number of comparisons on the same stream, and the difference is where the pending references live.

## The code

The loop form, which returns the root because only an empty tree changes it:

```java
    public BstNode insert(BstNode root, int value) {
        BstNode fresh = new BstNode(value);
        if (root == null) {
            return fresh;
        }
        BstNode node = root;
        while (true) {
            steps++;
            path.add(node.value);
            if (value == node.value) {
                return root;
            }
            if (value < node.value) {
                if (node.left == null) {
                    node.left = fresh;
                    return root;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = fresh;
                    return root;
                }
                node = node.right;
            }
        }
    }
```

The two forms, the stream builder and the path that says where a value would go are in [BstInsert](../src/main/java/atlas/atbst/BstInsert.java).

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One insert | the depth | one reference |
| A stream of n values | the sum of the depths | one reference |
| A sorted stream | n minus one per value | one reference |

![Diagram: the descent of an insert](../diagrams/03-insert-in-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare on the way down] --> B[Smaller goes left]
  B --> C[Larger goes right]
  C --> D[The walk stops at an empty link]
  D --> E[Hang the new node there]
  E --> F[The order is unchanged]
```

</details>

## Where this row leads

The next row deletes, which is harder because a removed node with two children has to be replaced rather than dropped. The rows after that read the two extremes at the ends of the same edges, and the iterator row turns the descent into a state that can be paused. Read [where a value goes](../explanations/ins-path.md) and [why the order decides the shape](../explanations/ins-shape.md) before the two practice problems.
