[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The two cases

## Below the node

When a node has a right subtree, every value there is larger than the node and smaller than every ancestor above it that the node lies left of. The next value of the order is therefore the smallest value of that subtree, which is its leftmost value.

On the lesson tree the successor of fifty is found by going right to the seventy and then left once to the sixty, which costs two steps.

## Above the node

When a node has no right subtree, the next value cannot be below it, so it is above. Every ancestor smaller than the node is ruled out, because the next value has to be larger; the answer is the first ancestor larger than the node whose left side holds it, which is the last ancestor the descent went left from.

The successor of forty costs three steps, because the descent goes fifty, thirty, forty and the ancestor tracked on the way is the fifty.

| Value | Right subtree | Answer | Steps |
| --- | --- | --- | --- |
| 50 | 70 with a left child | 60 | 2 |
| 40 | none | 50 | 3 |
| 20 | none | 30 | 3 |
| 80 | none | none | 3 |

## Why one pass is enough

The ancestor is known before the value is found: every step left records the node it left from, and the last such record is the lowest ancestor larger than the value. So the descent that finds the value has already found the answer of the second case, and the first case only needs the left edge of the right subtree.

![Diagram: below or above](../diagrams/sc-cases.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The node has a right subtree] --> B[The leftmost value below is the successor]
  B --> C[The node has none]
  C --> D[The last ancestor it went left from]
  D --> E[Both are found on the way down]
```

</details>

## Where to read next

[The ancestor](sc-ancestor.md) shows the tracking at work, and [the ledger](../worked-examples/sc-ledger.md) records every count this row prints.
