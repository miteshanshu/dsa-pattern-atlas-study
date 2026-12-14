[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one postorder walk

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## The recursion, node by node

The walk descends to four, which has no children, so four is recorded. It returns to two, goes to five and records it, then records two, because both of its children are done. Back at one it goes to three, which has no left child, then to six, which is recorded, then records three, and finally records one.

The order is `4 5 2 6 3 1`: the root last, six visits, and a depth of three.

## The one stack, node by node

The stack starts with one, unexpanded. Popping it pushes it back expanded and pushes three and two, so the stack is one-expanded, three, two. Popping two pushes it back expanded and pushes five and four. Four is popped unexpanded, so it is pushed back expanded and popped again at once, and recorded. Then five, then two, then three's turn: it pushes six, six is recorded, then three, then one.

Twelve pushes, at most five entries, and the same order.

## The two stacks, node by node

The first stack starts with one. Popping one pushes it onto the second stack and pushes two and three onto the first. Popping three pushes it onto the second and pushes six. Then six, then two, then five and four. The second stack now holds one, three, six, two, five, four from bottom to top, so emptying it gives four, five, two, six, three, one.

Six pushes on each stack, at most two nodes held, and the same order again.

## What the ledger proves

Three engines, one order, and the counters that describe each: six visits and a depth of three, twelve pushes with a largest stack of five, six and six pushes with a largest stack of two. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the walk in order](../diagrams/ps-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four and five go before two] --> B[Six goes before three]
  B --> C[Two and three go before one]
  C --> D[Six nodes in six visits]
  D --> E[The root is last]
```

</details>
