[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the twelfth row

## What this page records

Every number below is printed by the row's demo, which builds one lesson tree, asks it for five pairs by descent, asks it for two pairs by paths, asks the recursion one pair, and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty, eighty.

| Pair | Answer | Steps | Path |
| --- | --- | --- | --- |
| 20 and 40 | 30 | 2 | 50, 30 |
| 20 and 70 | 50 | 1 | 50 |
| 60 and 80 | 70 | 2 | 50, 70 |
| 40 and 50 | 50 | 1 | 50 |
| 50 and 80 | 50 | 1 | 50 |

The first pair parts at thirty, the third at seventy, and the other three part at the root. A pair that includes the root parts there, because the root is one of the two values.

## The two routes side by side

| Question | Answer |
| --- | --- |
| The routes of 20 and 40 | descent 30 in 2 steps, paths 30 in 6 steps |
| The routes of 60 and 80 | descent 70 in 2 steps, paths 70 in 6 steps |
| The recursion for 60 and 80 | 70 in 2 steps |
| The descent for 10 and 15 | none in 3 steps, along 50, 30, 20 |
| The paths for 10 and 15 | none in 6 steps |
| The routes of an empty tree | descent none in 0 steps, paths none in 0 steps |

The recursion costs what the loop costs, because it makes the same comparisons. The paths route costs the two paths, which is six steps for a pair whose paths are three long each.

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 235 | the values 2 and 8 in the judge's tree | 6 |
| 235 | the values 2 and 4 in the judge's tree | 2 |
| 235 | the values 2 and 1 in the two-node tree | 2 |
| 236 | the values 5 and 1 in the judge's tree | 3 |
| 236 | the values 5 and 4 in the judge's tree | 5 |
| 236 | the values 1 and 2 in the two-node tree | 1 |

The second example of each problem is the case where one value is the answer, and the third is the smallest tree the constraints allow.

![Diagram: the ledger](../diagrams/lca-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Fifty splits twenty and seventy] --> B[One comparison]
  B --> C[Twenty and forty need two]
  C --> D[Sixty and eighty need two]
  D --> E[Two paths cost six]
```

</details>

## Where to read next

[The practice route](../problem-sets/lca-practice.md) uses the two problems on this page, and [the note](../notes/12-lowest-common-ancestor.md) explains the rule behind the counts.
