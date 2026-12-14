[Patterns](../README.md) | [Repository root](../README.md)

# Ancestor Tracking

## Central idea and why it works

Some questions about a tree are answered by a node's ancestors rather than by its subtrees: the successor of a value is the lowest ancestor on whose left it lies, a count of nodes with an even grandparent needs two levels above, and a path sum needs the whole path. In all of them the ancestors are known at the moment the descent passes them, so they are carried down as parameters or recorded in one reference rather than stored on the nodes.

The rules:

- Carry what the answer needs as a parameter of the recursion, or keep one reference in a loop.
- Record an ancestor only when the descent moves into the side the answer lives on, as the successor does when it goes left.
- Keep the last such record, because the lowest ancestor of the right kind is the answer.
- Pass the current node down as the next level's ancestor, so nothing has to be looked up.
- Stop as soon as the node is found when the answer is already recorded.
- Return a missing answer when no ancestor qualifies, rather than a placeholder.

## Complexity and when to choose it

The walk reads every node once, so the time is the size of the tree, and the space is the height plus the values carried. A search that knows where to look, as the successor descent does, costs the depth instead, because the ancestors it needs are on the path it already takes.

Choose ancestor tracking when the question is about a node's place in the tree rather than about its subtree, and choose a search when the rule names the side the answer is on.

## Template implementation

The row's successor, which records the last ancestor it went left from:

```java
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value < node.value) {
                ancestor = node;
                node = node.left;
            } else if (value > node.value) {
                node = node.right;
            } else {
                if (node.right != null) {
                    return leftmost(node.right);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
```

The same idea carrying two levels down, from the row's practice:

```java
        int inside = grandparent != null && grandparent % 2 == 0 ? node.value : 0;
        return inside + walk(node.left, node.value, parent) + walk(node.right, node.value, parent);
```

## Where it goes wrong

- Storing ancestors on the nodes, which changes the tree for a question about the path.
- Recording every ancestor instead of the last one of the right kind, which answers with the wrong one.
- Recording an ancestor when the descent moves the wrong way, which keeps a value on the wrong side.
- Counting a node before its grandparent exists, which counts the top two levels.
- Using the parent where the question asks for the grandparent, or the other way round.
- Returning a placeholder when no ancestor qualifies, which compares like a real value.
- Walking the whole tree when the rule names the side the answer is on.

The two cases are taken apart on the [tenth lesson](../19-binary-search-trees-bst/notes/10-inorder-successor.md), and [the ancestor](../19-binary-search-trees-bst/explanations/sc-ancestor.md) shows the record at work.

![Diagram: carry the ancestors down](diagrams/ancestor-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The answer depends on the ancestors] --> B[Carry them down or record one]
  B --> C[Record only on the side the answer lives]
  C --> D[Keep the last record of the right kind]
  D --> E[Pass this node down as the next ancestor]
  E --> F[Return a missing answer when none qualifies]
```

</details>
