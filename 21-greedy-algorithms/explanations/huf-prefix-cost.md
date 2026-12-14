# The cost of a prefix code

The cost of a code is the sum over symbols of the weight times the length of its string. Writing it that way is what turns Huffman's tree building into a greedy reading, because every join adds exactly the joined weight to the cost.

## The identity

A tree with leaves at depths d has cost equal to the sum of the weights times their depths. Equivalently, it is the sum of the weights of every internal node, and every internal node is the join of two subtrees, so the cost is the sum of the joined weights.

That identity is the whole reason the reading can be greedy: the choice of which two subtrees to join is a choice about which weight gets added to the total, and joining the lightest two adds the smallest weight that could be added at that step.

## The Kraft equality

The depths of any binary prefix code satisfy the sum of two to the minus depth equal to one, and every set of depths satisfying it can be realised by some tree. The row checks it on a hundred random sets, which catches a depth that no tree could give.

![Diagram: cost, depths and Kraft](../diagrams/huf-prefix-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A prefix code is a binary tree"] --> B["Cost is each weight times its depth"]
 B --> C["The same as the sum of joined weights"]
 C --> D["Depths satisfy the Kraft equality"]
 D --> E["So a bad depth is caught by the check"]
```

</details>

[Editable diagram](../diagrams/huf-prefix-cost.mmd).

## What the identity buys

It turns a question about strings into a question about a number, and a number is what the row can test. The class prints the cost and the depths, the tests check that the cost equals the weighted depths, and the harness checks the Kraft equality on every set it tries.

## Where to read next

- [Why the two lightest](huf-two-lightest.md)
- [The ledger](../worked-examples/huf-ledger.md)
- [Huffman merging](../../patterns/huffman-merging.md)
