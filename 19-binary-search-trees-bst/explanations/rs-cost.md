[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What pruning saves

## The two counts

The row's class keeps two counters beside the sum, and they answer different questions.

| Counter | What it counts |
| --- | --- |
| Visits | the nodes the walk looked at |
| Prunes | the subtrees the walk ruled out without entering them |

A prune is not a visit saved on every shape, and the chain shows why.

## The lesson tree, counted

| Range | Sum | Visits | Prunes |
| --- | --- | --- | --- |
| 30 to 60 | 180 | 6 | 2 |
| 10 to 90 | 350 | 7 | 0 |
| 100 to 200 | 0 | 3 | 3 |

The full walk over the same tree makes seven visits for the same sum of 180. So the narrow range saved one visit and pruned two subtrees, and the wide range saved nothing because it ruled nothing out.

## The chain, counted

On a chain of seven values the range 6 to 7 sums to 13 after seven visits and prunes five subtrees. Every node is visited, because the chain offers no side to skip: the walk must pass through one, two, three, four and five to reach the six.

| Shape | Visits | Prunes |
| --- | --- | --- |
| Lesson tree, range 30 to 60 | 6 | 2 |
| Chain of seven, range 6 to 7 | 7 | 5 |

The lesson is that a prune removes a subtree from the work and not a node from the path. On a shape with one branch there is nothing to remove.

## What the walk never does

It never visits more nodes than the full traversal of the same tree, and never prunes more subtrees than it visits nodes. Both hold on every shape the row checks, from single values to chains to random trees, and they are the two properties that make the counters trustworthy.

![Diagram: what the counters say on a chain](../diagrams/rs-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A narrow range on a chain] --> B[Still visits every node]
  B --> C[It prunes five of the seven]
  C --> D[A full walk never prunes]
  D --> E[So pruning saves visits only where the tree branches]
```

</details>

## Where to read next

- [The rule that rules a subtree out](rs-report.md)
- [The pruned walk or a full traversal](../comparisons/rs-forms.md)
- [The ledger of this row](../worked-examples/rs-ledger.md)
