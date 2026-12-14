[Patterns](../README.md) | [Repository root](../README.md)

# Ordered Traversal

## Central idea and why it works

A search tree's rule orders every subtree, so two different jobs become cheap. One comparison per level follows a single path to a value, and one walk in order reads every value sorted. Between them they answer almost every question the structure is asked: whether a value is there, where it would go, how many values are smaller, which values fall in a window, and what two trees look like when their orders are merged.

The rules:

- Descend one side per comparison, and stop at the empty reference when the value is missing.
- Write the compared values down when the path itself is the answer, because the path is the proof that the rule was obeyed.
- Skip a whole subtree when the rule says it cannot hold an answer: too small goes right, too large goes left.
- Add a subtree's size without reading it when a rank is counted, because the rule guarantees everything below is smaller.
- Read the order first when two trees have to be merged, then merge the lists with one comparison per output.
- Keep duplicates when the question asks for every value of both trees.

## Complexity and when to choose it

A descent costs the depth of the tree, which is the logarithm of the size when the tree is balanced and the size itself when the insertions arrived sorted. A walk in order costs one visit per node. A range or a rank costs the depth plus the values it keeps, because the sides the rule rules out are never entered.

Choose the descent for one value and the walk for many. Choose the range form when the question names two bounds, and the collected order when the question needs a merge, a neighbour or a sorted output.

## Template implementation

The row's class: one comparison per level, with the compared values kept as the path.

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

## Where it goes wrong

- Returning the last node visited instead of the node that matched, which turns a miss into a wrong answer.
- Descending both sides "to be safe", which costs the whole tree for a question the rule answers in one path.
- Counting a rank by visiting every value, when a subtree's size answers for all of them at once.
- Entering a subtree the bounds have already ruled out, which is the same mistake as the line above.
- Forgetting that a miss and a hit at the same depth cost the same.
- Reading a judge's level-order array in the slot form, which builds a shape that is not the one printed.
- Assuming the tree is balanced, when a sorted insertion order makes a chain.

The descent is taken apart on the [second lesson](../19-binary-search-trees-bst/notes/02-search-in-bst.md), and [the path](../19-binary-search-trees-bst/explanations/sr-path.md) and [the order](../19-binary-search-trees-bst/explanations/sr-order.md) show the two jobs at work.

![Diagram: the descent and the order](diagrams/ordered-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The rule orders every subtree] --> B[Descend one side per comparison]
  B --> C[Or read the whole order once]
  C --> D[A range prunes both sides]
  D --> E[A merge walks two orders]
  E --> F[The cost is the depth or the size]
```

</details>
