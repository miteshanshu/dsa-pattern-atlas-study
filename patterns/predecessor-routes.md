[Patterns](../README.md) | [Repository root](../README.md)

# Predecessor Routes

## Central idea and why it works

The predecessor of a value is the previous value of the order, and there are two honest ways to find it. A descent uses the rule to know where to look and keeps one record: the last ancestor it went right from. A walk of the order from the largest value downwards stops at the first value below the target and needs no record. Both answer the question for a value that is in the tree, and they disagree for a value that is not.

The rules:

- Follow the left child on the way down and keep the last node the descent went right from.
- Take the rightmost value of the left subtree when the node has one, because that is the largest value below it.
- Return the record when the node has no left subtree, because the previous value is then above it.
- Return a missing answer when the record is empty, because the smallest value has no predecessor.
- Use the walk when the nearest value below a target is wanted, since the walk answers that question for a value that may be absent.
- Prefer the descent when the value is known to be present, because it never reads a value off the path.

## Complexity and when to choose it

The descent costs the depth of the value plus one edge, and its space is one reference. The walk costs the position of the value in the order and holds a stack of the pending left sides, so its space is the height. On the lesson tree the walk is cheaper only for the value nearest the top of the order.

Choose the descent for a predecessor in a set, the walk for the nearest value below a target, and a chain of predecessors when a question asks for the kth value from the top without sorting.

## Template implementation

The descent, which records the last ancestor it went right from:

```java
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value > node.value) {
                ancestor = node;
                node = node.right;
            } else if (value < node.value) {
                node = node.left;
            } else {
                if (node.left != null) {
                    return rightmost(node.left);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
```

The walk, which stops at the first value below the target:

```java
            node = stack.pop();
            steps++;
            path.add(node.value);
            if (node.value < value) {
                return node.value;
            }
            node = node.left;
```

## Where it goes wrong

- Recording an ancestor when the descent moves left, which keeps a value on the wrong side.
- Taking the leftmost value of the left subtree instead of the rightmost.
- Returning a placeholder when the smallest value has no predecessor.
- Using the walk for a value that is absent and reporting its answer as a predecessor.
- Using the descent for a value that is absent and reporting nothing when the nearest value below was wanted.
- Sorting the whole set when a chain of predecessors answers the same question.
- Treating a repeated value as a new step of a predecessor chain.

The two routes are taken apart on the [eleventh lesson](../19-binary-search-trees-bst/notes/11-inorder-predecessor.md), and [the walk](../19-binary-search-trees-bst/explanations/pd-walk.md) shows where they disagree.

![Diagram: two routes to one neighbour](diagrams/predecessor-routes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The previous value of the order] --> B[Descent: keep the last right turn]
  B --> C[Walk: stop at the first value below]
  C --> D[They agree on a value in the tree]
  D --> E[They differ for an absent value]
  E --> F[A chain of them gives the kth from the top]
```

</details>
