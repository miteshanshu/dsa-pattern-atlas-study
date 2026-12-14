[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the thirteenth row

## What this page records

Every number below is printed by the row's demo, which builds one lesson tree, asks it for four targets with the ordered walk and two pointers, asks the same four with a set, prints both routes, and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty, eighty, and the walk reads them as twenty, thirty, forty, fifty, sixty, seventy, eighty.

| Target | Pair | Reads | Moves |
| --- | --- | --- | --- |
| 60 | 20 and 40 | 7 | 5 |
| 90 | 20 and 70 | 7 | 2 |
| 100 | 20 and 80 | 7 | 1 |
| 95 | none | 7 | 6 |

The reads are the same for every target, because the walk finishes before the pointers start. The moves fall as the target moves towards the ends.

## The set

| Target | Found | Reads | Lookups |
| --- | --- | --- | --- |
| 60 | yes | 4 | 4 |
| 90 | yes | 4 | 4 |
| 100 | yes | 5 | 5 |
| 95 | no | 7 | 7 |

## The two routes side by side

| Question | Answer |
| --- | --- |
| The routes of 60 | order 20+40 after 7 reads and 5 moves, set true after 4 reads and 4 lookups |
| The routes of 95 | order none after 7 reads and 6 moves, set false after 7 reads and 7 lookups |
| The routes of an empty tree | order none after 0 reads and 0 moves, set false after 0 reads and 0 lookups |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 167 | the values 2, 7, 11, 15 with target 9 | positions 1 and 2 |
| 167 | the values 2, 3, 4 with target 6 | positions 1 and 3 |
| 167 | the values -1, 0 with target -1 | positions 1 and 2 |
| 1 | the values 2, 7, 11, 15 with target 9 | indices 0 and 1 |
| 1 | the values 3, 2, 4 with target 6 | indices 1 and 2 |
| 1 | the values 3, 3 with target 6 | indices 0 and 1 |

The second problem counts from zero and the first from one, which is the only difference between the two answers on the same pair.

![Diagram: the ledger](../diagrams/ts-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven reads build the order] --> B[One move answers 100]
  B --> C[Five moves answer 60]
  C --> D[Six moves refuse 95]
  D --> E[The set answers 60 in four reads]
```

</details>

## Where to read next

[The practice route](../problem-sets/ts-practice.md) uses the two problems on this page, and [the note](../notes/13-two-sum-in-bst.md) explains the rule behind the counts.
