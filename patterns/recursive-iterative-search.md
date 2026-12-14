[Patterns](../README.md) | [Repository root](../README.md)

# Recursive / Iterative Search

## Central idea and why it works

A search tree's descent is one comparison per level, and the same descent can be written as a loop or as a recursion. The loop keeps one reference to the current node and rewires the empty link it finds. The recursion passes the child reference into the next call and returns the rewritten subtree, so the rewiring happens on the way back. Both make the same comparisons in the same order, and both cost the depth of the tree.

The rules:

- Compare with the current node, never with its parent, and move to exactly one child.
- Stop when the node is null, which is where a search reports a miss and where an insert hangs a node.
- Write the compared values down when the path itself is the answer, because the path proves the rule was obeyed.
- Return the rewritten subtree from a recursion, and return the root from a loop.
- Refuse a value equal to a node, because the rule reserves both sides for values that differ.
- Prefer the loop when the tree may be a chain, because a chain makes the recursion as deep as the tree is tall.

## Complexity and when to choose it

Both forms cost the depth of the tree per operation and one reference per level. A balanced tree of `n` values costs the logarithm of `n`, and a chain costs `n`. The loop uses constant space beyond the reference it holds; the recursion uses the depth.

Choose the loop for a single descent, especially on a shape that may be a chain. Choose the recursion when the function has to rewrite both children on the way back, which is what an insert or a delete does.

## Template implementation

The row's loop form, which rewires the empty link it finds and returns the root:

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

## Where it goes wrong

- Returning the new node instead of the root, which loses the tree above it.
- Descending both sides, which costs the whole tree for a question one comparison answers.
- Deciding a side for a duplicate, which breaks the rule for the side it is put on.
- Rewiring on the way down in a recursion and returning the wrong subtree on the way back.
- Assuming the tree is shallow, when a sorted arrival made it a chain.
- Writing the loop with a parent pointer and comparing the parent's value, which sends a value down the wrong side.

The two forms are taken apart on the [third lesson](../19-binary-search-trees-bst/notes/03-insert-in-bst.md), and [the path](../19-binary-search-trees-bst/explanations/ins-path.md) and [the shape](../19-binary-search-trees-bst/explanations/ins-shape.md) show the descent at work.

![Diagram: the loop and the recursion](diagrams/recursive-iterative-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One comparison per level] --> B[A loop keeps the pending node]
  B --> C[A recursion keeps the call frames]
  C --> D[Both stop at the same empty link]
  D --> E[The depth is the cost]
  E --> F[Choose the loop when the tree may be a chain]
```

</details>
