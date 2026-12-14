[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one carried state

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## Down the left side

The root starts the sum at one. Two receives one and passes three. Four receives three and passes seven, and four is a leaf, so seven is compared with the target.

Five receives three and passes eight, and eight is a leaf too, so a target of eight is hit once.

## Down the right side

Three receives one and passes four. Six receives four and passes ten, and ten is the last leaf. The three sums are seven, eight and ten.

Six visits and three leaves. The same walk with a parity mask reaches the leaves with three odd bits each, so none of the three paths can be rearranged into a palindrome. The same walk with the low and the high sees one at the root and six at the last leaf, so the largest gap is five.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk hits the target once, finds no palindromic path and takes the same gap of five.

## What the ledger proves

The carried state and the array form agree, and the counters say what the walk cost: one visit per node and nothing measured twice. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the ledger of one state](../diagrams/run-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root starts at one] --> B[Two makes three]
  B --> C[Four makes seven]
  C --> D[The leaf compares]
```

</details>
