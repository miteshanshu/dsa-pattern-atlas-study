[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one preorder walk

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## The recursion, node by node

The walk starts at one, records it, and calls the walk on two. Two is recorded, then four is recorded, and four has no children so it returns. Back at two the walk goes to five, records it, and five has no children so it returns. Back at one the walk goes to three, records it, finds no left child, then goes to six and records it.

The order is `1 2 4 5 3 6`: six nodes, six visits, and a maximum depth of three, because the deepest chain is one, two, four.

## The stack, node by node

The stack starts with one. It pops one and records it, then pushes three and two, so the stack is three, two from the bottom. It pops two and records it, then pushes five and four, so the stack is three, five, four. It pops four, which has no children, then pops five, which has none either. Then it pops three and records it, finds no left child, pushes six, pops six, and the stack is empty.

The order is the same, `1 2 4 5 3 6`, from six pushes and a largest stack of three. The reversal is visible in the ledger: the right child is always pushed before the left so that the left comes back first.

## The same answer from the array form

Written as slots, the tree is `[1, 2, 3, 4, 5, gap, 6]`. Reading it in preorder by position, node then left then right, gives `1 2 4 5 3 6` again. Three readings, three engines, one order.

## What the ledger proves

The order, the visit count, the depth and the stack's largest size all come out of the two walks and agree with a reading of the array form. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the walk in order](../diagrams/po-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root one is read first] --> B[Then two, then four]
  B --> C[Then five, back up to three]
  C --> D[Then six, the last node]
  D --> E[Six nodes in six visits]
```

</details>
