[Patterns](../README.md) | [Repository root](../README.md)

# Upper-Bound Recursion

![Diagram: the upper bound decides where a subtree ends](diagrams/upper-bound-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the next value as a node] --> B[Its left call takes its own value as the bound]
  B --> C[Its right call keeps the bound it was given]
  C --> D[A value above the bound ends the subtree]
  D --> E[The pointer never moves back]
  E --> F[One read per value builds the tree]
```

</details>

## Central idea and why it works

A preorder visits each node before both of its subtrees. So the next value of the sequence is always the root of the slice the current call is building, and the only question left is where that slice ends.

An upper bound answers it. A value above the bound cannot belong to this subtree, so the call returns without moving the pointer and the caller's right subtree picks the value up. The bound is passed differently on the two sides:

- the left call takes the node's own value, because everything smaller may still belong to it;
- the right call keeps the bound the node was given, because the right subtree shares the parent's limit.

The lower bound is never needed. The pointer has already passed every value below the current one, so no value can arrive that is too small.

## Complexity and when to choose it

The sequence is read once and each value is compared once against the bound in force, so the time is linear in the number of values and the space is the height of the tree for the recursion. The calls are one per slot of the shape, which is twice the values plus one.

Choose it whenever the order that names a node before its subtrees is given and the ordering rule is a search tree's. It also answers the shape questions that follow a preorder, such as checking whether a sequence could be a search tree's preorder at all.

It is the wrong tool when the two orders are given without the rule, because then a count replaces the bound: the position of the root in the second order says how many values the left subtree holds. It is also the wrong tool when the sequence is not guaranteed to come from a search tree, since a bound that never refuses anything builds a chain and calls it a tree.

## Template implementation

```java
    /** Builds the tree and resets the counts of the previous build. */
    public BstNode build() {
        index = 0;
        calls = 0;
        boundChecks = 0;
        return build(Integer.MAX_VALUE);
    }

    private BstNode build(int bound) {
        calls++;
        if (index == values.length) {
            return null;
        }
        boundChecks++;
        if (values[index] > bound) {
            return null;
        }
        BstNode node = new BstNode(values[index]);
        index++;
        node.left = build(node.value);
        node.right = build(bound);
        return node;
    }
```

## Where it goes wrong

- Passing the bound to the left call unchanged, which lets a larger value into the left subtree and turns the tree into a chain.
- Passing the node's value to the right call, which refuses the right subtree's own values.
- Resetting the pointer between the two sides, which rebuilds the left subtree in place of the right one.
- Comparing with `>=` at the bound, which refuses a repeated value that the ordering rule allows on one side.
- Treating the number of calls as the number of values, when the calls also count the empty slots.

The two practice readings of this row show both sides of the rule: [Construct Binary Search Tree from Preorder Traversal](../19-binary-search-trees-bst/solutions/construct-binary-search-tree-from-preorder-traversal-1008.md) uses one bound, and [Construct Binary Tree from Preorder and Inorder Traversal](../19-binary-search-trees-bst/solutions/construct-binary-tree-from-preorder-and-inorder-traversal-105.md) replaces it with a count.
