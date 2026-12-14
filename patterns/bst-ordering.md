[Patterns](../README.md) | [Repository root](../README.md)

# BST Ordering

## Central idea and why it works

A search tree stores one rule: every value below a node's left side is smaller than the node, and every value below its right side is larger. The rule is worth more than the search it enables, because it turns every question about the tree into a question about one side. A lookup, an insert, a removal, a neighbour, a position and a range all descend one side per step, and the depth of the tree is the whole cost.

The rule also decides questions about two values at once. At any node the pair is either entirely smaller, entirely larger, or apart. In the first two cases the answer is somewhere on that side; in the third the node is the answer, because no deeper node holds both sides.

The rules:

- Compare both values with the node before choosing a side.
- Move left only when both are smaller, and right only when both are larger.
- Stop at the first node that does not send both values the same way.
- Treat a value equal to the node as a stop, because a node is its own descendant.
- Refuse when the walk leaves the tree, because no node then holds both values.

## Complexity and when to choose it

The descent costs the depth of the answer, and it holds one reference. Without the rule the same question costs a visit to every node and a recursion the depth of the tree, so the rule is worth a factor of the tree's size on a balanced shape.

Choose the ordering descent whenever the tree is a search tree and the question is about one side or about a pair that parts. Choose a full walk when the tree is general, when the answer needs the paths rather than the node, or when the tree's shape is unknown and the rule cannot be trusted.

## Template implementation

The descent, which stops where the pair parts:

```java
    public Integer lca(BstNode root, int a, int b) {
        BstNode node = root;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (a < node.value && b < node.value) {
                node = node.left;
            } else if (a > node.value && b > node.value) {
                node = node.right;
            } else {
                return node.value;
            }
        }
        return null;
    }
```

The same answer without the rule, which reports from below:

```java
        if (root == null || root.value == p || root.value == q) {
            return root;
        }
        BstNode left = lowestCommonAncestor(root.left, p, q);
        BstNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
```

## Where it goes wrong

- Testing both values against the node separately instead of together, which sends a pair down a side that holds only one of them.
- Continuing past the node where the pair parts, which finds an ancestor of one value only.
- Treating the equal case as an error, when a node is a descendant of itself.
- Answering with the last node read when the walk runs out, which is an ancestor of neither value.
- Using the descent on a tree that is not a search tree, where no side can be ruled out.

The rules are taken apart on [the twelfth lesson](../19-binary-search-trees-bst/notes/12-lowest-common-ancestor.md), and [the three cases](../19-binary-search-trees-bst/explanations/lca-cases.md) show where the descent stops.

![Diagram: the rule splits the space](../patterns/diagrams/bst-ordering.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The rule splits the space] --> B[Smaller left, larger right]
  B --> C[A question becomes one side]
  C --> D[The first node that splits is the answer]
  D --> E[The depth is the cost]
```

</details>
