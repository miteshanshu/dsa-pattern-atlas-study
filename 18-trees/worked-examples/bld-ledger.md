[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one build

## What is counted

The preorder is three, nine, twenty, fifteen, seven and the inorder is nine, three, fifteen, twenty, seven. The map holds the inorder positions: nine at zero, three at one, fifteen at two, twenty at three and seven at four. The ledger follows the calls of the build.

## The calls

| Call | Root | Split |
| --- | --- | --- |
| 1 | three | one |
| 2 | nine | zero |
| 3 | twenty | three |
| 4 | fifteen | two |
| 5 | seven | four |

Call one takes three from the front of the preorder, finds it at position one of the inorder, and so builds one value on the left and three on the right. Call two takes nine, which sits at position zero, so both of its pieces are empty and it becomes a leaf. Call three takes twenty at position three, with one value on each side. Calls four and five take fifteen and seven, which are leaves.

## The offsets

Call one covers the whole preorder, from index zero to index four. Its left piece is the single value after the root, and its right piece starts after that. Call three covers the three values of its piece and hands one to each side. Every call reads its bounds from the split above it, so no call needs to know where it sits in the original array.

## The other traversal

The postorder is nine, fifteen, seven, twenty, three. Its last value is three, the root, and its position in the inorder splits the same way. The right piece touches the root, so the build takes the right subtree first, and the ledger of calls is the same five.

## What the ledger shows

Five values cost five lookups, one per call, and the map was built once before the first call. The order of the calls is the preorder itself, which is why a preorder build reads like the traversal it started from.

![Diagram: the calls in order](../diagrams/bld-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root: three] --> B[Left piece: nine]
  B --> C[Right piece: twenty]
  C --> D[Its two leaves]
  D --> E[Five lookups for five values]
```

</details>
