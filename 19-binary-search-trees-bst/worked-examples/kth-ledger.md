[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the seventh row

Every number below is printed by the row's demo, which walks three shapes and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty, and the walk returns twenty, thirty, forty, fifty, sixty, seventy and eighty.

| Question | Answer | Visits | Pushes |
| --- | --- | --- | --- |
| k = 1 | 20 | 1 | 3 |
| k = 3 | 40 | 3 | 4 |
| k = 7 | 80 | 7 | 7 |
| k = 4, recursive | 50 | 4 | not counted |
| The first three values | 20, 30, 40 | 3 | not counted |
| k = 3, sorted instead | 40 | 7 | not counted |

The sorted form reads every node, which is the whole point of the comparison: three visits against seven on the same tree.

## The chain and the refusals

| Shape | Question | Answer | Visits |
| --- | --- | --- | --- |
| 1 to 7 in order | k = 7 | 7 | 7 |
| 1 to 7 in order | k = 1 | 1 | 1 |
| The lesson tree | k = 0 | refused | none |
| The lesson tree | k = 8 | refused | none |
| Empty | k = 1 | refused | 0 |

A k of zero is refused before anything is read, and a k larger than the tree is refused only after the walk runs out, which is why the empty tree costs no visit at all.

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 653 | the target 9 | true |
| 653 | the target 28 | false |
| 897 | the thirteen-node tree | a chain from 1 to 9 |
| 897 | three values | a chain of 1, 5 and 7 |

The two-sum tree is `[5, 3, 6, 2, 4, null, 7]`, whose order is 2, 3, 4, 5, 6 and 7, so two and seven add to nine and no pair adds to twenty-eight.

![Diagram: the ledger](../diagrams/kth-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth value costs k visits] --> B[The first value costs the left edge]
  B --> C[Sorting costs the whole tree]
  C --> D[A chain costs the most pushes]
  D --> E[A k outside the range is refused]
```

</details>

## Where to read next

[The practice route](../problem-sets/kth-practice.md) uses the order on two real problems, and [the note](../notes/07-kth-smallest-element.md) explains the rule behind the counts.
