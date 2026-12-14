[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one round trip

## The tree in both forms

The lesson uses one complete tree of seven nodes.

```
        4
       / \
      2   7
     / \ / \
    1  3 6  9
```

Written as slots, it is `[4, 2, 7, 1, 3, 6, 9]`: seven slots, seven values, no gaps. The root is slot zero, its children are slots one and two, and the four leaves are slots three to six.

## Reading the slots

The left child of slot zero is `2 * 0 + 1`, which is slot one, holding two. The right child is `2 * 0 + 2`, slot two, holding seven. The children of slot three would be slots seven and eight, which the array does not have, so the value one at slot three is a leaf. The parent of slot six is `(6 - 1) / 2`, which is two, the slot holding seven.

## The round trip

Walking the slots backwards builds the pointer form: slot six becomes a leaf, then slot five, then slot four, then slot three, then slot one points at slots three and four, slot two points at slots five and six, and slot zero points at slots one and two. The pointer tree is the drawing above.

Walking that tree breadth first and recording each node at its own index gives the same seven slots back, and the round trip agrees on the slot count and on every value. That agreement is what makes the two forms interchangeable: nothing about the tree is lost by writing it the other way.

## The sparse case

The second tree is `[1, 2, gap, 3]`, four slots and three values. Slot one holds two, and slot three holds three, so three is the left child of two and two has no right child. The round trip keeps four slots and the gap at slot two, because the gap is what makes three a left child rather than a right one.

## What the ledger proves

The slot count, the value count, the index rules and the round trip all agree, and the sparse case shows that a gap is data rather than waste. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the round trip](../diagrams/rp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven slots hold seven values] --> B[The round trip keeps every slot]
  B --> C[A gap keeps its place]
  C --> D[The two forms agree on height]
  D --> E[One queue reads both]
```

</details>
