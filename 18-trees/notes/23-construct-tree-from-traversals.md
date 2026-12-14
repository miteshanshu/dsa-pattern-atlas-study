[Trees](../README.md) | [Repository root](../../README.md)

# 23. Construct Tree From Traversals

## The problem in one line

Two of a tree's traversals fix the tree, so a build reads the root from one of them and the sizes of its two subtrees from the other, and recurses on the pieces.

## What each traversal gives

A preorder lists the root first, then the whole left subtree, then the whole right subtree. An inorder lists the left subtree, then the root, then the right subtree. A postorder lists both subtrees and the root last.

So the inorder array is the ruler. The root's position in it says how many values sit to its left, which is the size of the left subtree, and how many sit to its right, which is the size of the right subtree. The other traversal supplies the root itself: preorder takes it from the front, postorder from the back.

## The split

The build is one rule repeated:

- Take the root from the front of the preorder, or the back of the postorder.
- Find its position in the inorder, which splits the values into a left piece and a right piece.
- Build the left subtree from the left piece and the right subtree from the right piece.

The only slow step is finding that position, and a map from value to position makes it one lookup. That is the whole technique: the recursion supplies the structure, and the map supplies the split.

## On the lesson tree

The preorder is three, nine, twenty, fifteen, seven and the inorder is nine, three, fifteen, twenty, seven. The first value, three, is the root, and its position in the inorder is second, so one value sits to its left and three to its right. The left piece is nine, which becomes a leaf. The right piece is fifteen, twenty, seven, whose root from the preorder is twenty, with fifteen on its left and seven on its right.

The build visits five nodes and looks up five positions, one per node, and the map holds five entries. The same tree comes out of the inorder with the postorder nine, fifteen, seven, twenty, three, which reads its root from the back.

## The code

The build with the position map:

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

The engine with both builds, the walks that check them and the array forms is in [BldTree](../src/main/java/atlas/atbld/BldTree.java) and the files beside it.

## What it costs

Each node is built once and each split is one lookup, so the time is linear in the nodes and the map is linear in the nodes. The recursion holds one path, so its own space is the height, and the answer holds one node per value. Without the map every split would scan the inorder piece, and a chain of values would cost a scan per node.

## Where it goes wrong

- Reading the root from the inorder, which never names it by position.
- Forgetting that the inorder split gives subtree sizes, and passing array offsets that ignore the piece.
- Building the right subtree before the left when the root comes from the front, which shifts every offset.
- Reading the postorder from the front, where the root is at the back.
- Searching the inorder with a scan when a map is what makes the build one pass.
- Assuming duplicate values, which would make the split ambiguous.

The [split page](../explanations/bld-split.md) and the [cost page](../explanations/bld-cost.md) take the two halves apart, the [comparison](../comparisons/bld-forms.md) sets the forms side by side, the [build ledger](../worked-examples/bld-ledger.md) follows every offset of the lesson, and the [guide](../../patterns/hashmap-recursion.md) carries the technique.

![Diagram: the root and its split](../diagrams/23-construct-tree-from-traversals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the root from one traversal] --> B[Find it in the inorder]
  B --> C[Split into two pieces]
  C --> D[Build both subtrees]
  D --> E[One lookup per node]
```

</details>
