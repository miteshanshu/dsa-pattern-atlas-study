[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one inorder walk

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## The recursion, node by node

The walk descends to four first, because four is the leftmost node. Four has no left child, so it is recorded, then the walk returns to two, records two, goes to five and records it, then returns to one and records one. From one it goes to three, which has no left child, records three, then records six.

The order is `4 2 5 1 3 6`: six visits, a depth of three, and the same six nodes the other two walks read.

## The stack, node by node

The stack walk pushes one, two and four as it descends, so the stack is one, two, four. Four has no left child, so it is popped and recorded; its right child is empty, so the walk pops two, records it, and descends five, pushing it, then pops and records it. The stack is then one, which is popped and recorded, and the walk descends three, pushing and popping it, then six.

Six pushes, a largest stack of three, and the same order.

## The threads, node by node

At one the walk threads five's empty right reference to one and walks left. At two it threads four's empty right reference to two and walks left. Four is recorded at once, then the walk follows its thread back to two, removes it, records two, and moves to five. Five follows its thread back to one, removes it, records one, and moves to three. Three has no left child, so it is recorded, then six is recorded.

Two threads made, two removed, and the tree is left exactly as it was found.

## What the ledger proves

Three engines, one order, and the counters that describe each: six visits and a depth of three, six pushes and a largest stack of three, two threads made and two removed. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the walk in order](../diagrams/in-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four is the first value] --> B[Then two, then five]
  B --> C[Then one, then three, then six]
  C --> D[Two threads are made and removed]
  D --> E[Six values from six visits]
```

</details>
