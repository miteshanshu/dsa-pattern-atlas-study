# Why the two lightest

Huffman's reading joins the two lightest weights first. The proof that this is safe is a swap argument, and it is short enough to check by hand.

## The swap

In any tree, take a leaf that is heavier than another leaf deeper down. Swapping their depths changes the cost by the heavier weight times the smaller depth plus the lighter weight times the larger depth minus what it was, which is the difference of the two weights times the difference of the two depths, and that is negative. So the swap never raises the cost.

Repeating the swap gives a tree no worse than the one we started with, in which the two lightest leaves are the two deepest. Those two can be joined under a common parent without loss, and the parent is a single leaf of weight equal to their sum in the smaller problem.

## Why that is enough

The argument applies to the smaller problem again, because it used nothing about the tree except that it was a best one. So the reading's first join is safe, and by induction every join after it is safe, which is what makes the heap reading exact rather than merely sensible.

![Diagram: the two lightest are safe to join](../diagrams/huf-two-lightest.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A heavier leaf above a lighter one"] --> B["Swapping their depths never raises the cost"]
 B --> C["So a best tree has the two lightest deepest"]
 C --> D["Joining them first loses nothing"]
 D --> E["The joined weight is a symbol of the smaller problem"]
```

</details>

[Editable diagram](../diagrams/huf-two-lightest.mmd).

## What the argument does not say

It does not say the tree is unique. When several weights are equal there can be more than one best tree with the same cost, and the row's ties are broken by the smallest index so the printed depths are reproducible. The cost is the same either way, which is why the tests assert the cost and only some of the depths.

## Where to read next

- [The cost of a prefix code](huf-prefix-cost.md)
- [The three readings](../comparisons/huf-forms.md)
- [The row](../notes/13-huffman-coding.md)
