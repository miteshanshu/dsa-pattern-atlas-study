[Patterns](../README.md) | [Repository root](../README.md)

# HashMap + Recursion

## Central idea and why it works

A recursion that has to find where a value sits can be made one pass by recording every position once, in a map, before the recursion starts. The recursion then splits its input with one lookup instead of a scan.

The rules:

- Build the map from value to position before the first call, in one pass.
- Read the root from the traversal that names it by position, never from the inorder.
- Split the other traversal by the sizes the inorder gives, not by its own length.
- Pass bounds into the recursion rather than copying pieces, so nothing is allocated per call.

## Complexity and when to choose it

One lookup and one node per value, so the time is linear in the values, and the map is linear as well. The recursion holds one path, so its own space is the height. Choose it when a recursion would otherwise scan for the place a value sits, and the input is large enough that the scan would dominate.

## Template implementation

The row's engine: the split, one lookup at a time.

```java
    private BldNode pre(int[] preorder, int preStart, int preEnd, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }
        int root = preorder[preStart];
        lookups++;
        int split = where.get(root);
        BldNode node = new BldNode(root);
        nodes++;
        int leftSize = split - inStart;
        node.left = pre(preorder, preStart + 1, preStart + leftSize, inStart, split - 1);
        node.right = pre(preorder, preStart + leftSize + 1, preEnd, split + 1, inEnd);
        return node;
    }
```

## Where it goes wrong

- Building the map inside the recursion, which costs a pass per call instead of one in total.
- Searching for the split when the map is already there.
- Mixing the two traversals' directions, so the right piece is taken when the left was meant.
- Assuming duplicate values, which would make a value's position ambiguous and the split wrong.
- Copying array pieces at every call, which turns a linear build into a quadratic one.

The split is taken apart on the [split page](../18-trees/explanations/bld-split.md), the cost on the [cost page](../18-trees/explanations/bld-cost.md), and the [lesson](../18-trees/notes/23-construct-tree-from-traversals.md) builds one tree from both pairs of traversals.

![Diagram: the map and the split](diagrams/hashmap-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Map every position once] --> B[Recurse on bounds]
  B --> C[One lookup per node]
  C --> D[No scan in the recursion]
```

</details>
