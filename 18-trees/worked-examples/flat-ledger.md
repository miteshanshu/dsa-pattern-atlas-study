[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of a flatten

## The tree

The lesson tree holds one at the root, two and five below it, three and four under the two, and six as the right child of the five. Its preorder is one, two, three, four, five, six.

## The reverse walk

| Visit | Node | Right points at |
| --- | --- | --- |
| 1 | six | nothing |
| 2 | five | six |
| 3 | four | five |
| 4 | three | four |
| 5 | two | three |
| 6 | one | two |

The walk reaches six first because it goes right before left. When it reaches one, the tail is two, so one points at two and the chain is complete. Six visits, six writes, and the tail is the head.

## The iterative form

At the root, one, the left child is two. The rightmost node of that left subtree is four, so four takes five as its right child, one takes two as its right child, and one's left is cleared. That is three writes.

The loop then steps to two. Its left child is three, whose rightmost node is itself, so three takes four as its right child, two takes three as its right child, and two's left is cleared. Three more writes. The loop then walks the rest of the chain, where no node has a left child, so nothing more changes.

## What the ledger shows

Both forms write six references and both leave the chain one, two, three, four, five, six. The reverse walk writes each reference once, from the far end. The iterative form writes three references per node that has a left child, which is why a left chain costs six writes for three nodes.

![Diagram: the ledger](../diagrams/flat-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Six reaches first] --> B[Then five, four, three]
  B --> C[Then two, then one]
  C --> D[Six writes in all]
```

</details>
