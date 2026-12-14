[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The pruned walk or a full traversal

## The two readings

| Reading | What it asks | Cost |
| --- | --- | --- |
| The pruned walk | each node once, one side when the rule rules the other out | the path to the range plus the values inside it |
| The full traversal | every node, testing each value against the range | one visit per node, always |

Both add the same values, because the rule only removes nodes the range cannot use.

## When the full traversal is the right reading

The full traversal is the right reading when the tree is not a search tree, and then the rule cannot be applied at all: nothing about a node says where its subtree's values stand. It is also the honest reading when the tree is a chain, because there the pruned walk visits every node anyway.

| Shape | Visits, pruned walk | Visits, full walk |
| --- | --- | --- |
| Lesson tree, range 30 to 60 | 6 | 7 |
| Chain of seven, range 6 to 7 | 7 | 7 |

## The rule travels

The same comparison that prunes a range walk decides the count of shapes a range allows, which is one of this row's practice problems: the root splits the values into a left range and a right range, and each range is a smaller search tree of the same kind.

| Question | What the rule decides |
| --- | --- |
| Which subtrees a range can touch | the side the walk enters |
| Which side holds the kth smallest value | the side the count sends the walk to |
| How many shapes a range allows | the product of the two ranges' counts |

![Diagram: the two readings](../diagrams/rs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The full walk visits every node] --> B[The pruned walk follows the range]
  B --> C[Both add the same values]
  C --> D[The pruned walk never visits more]
  D --> E[A chain makes the two equal in visits]
```

</details>

## Where to read next

- [What pruning saves](../explanations/rs-cost.md)
- [The ledger of this row](../worked-examples/rs-ledger.md)
- [The row that teaches the rule](../notes/20-range-sum-of-bst.md)
