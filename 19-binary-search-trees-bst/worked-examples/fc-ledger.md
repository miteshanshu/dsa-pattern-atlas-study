[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the ninth row

Every number below is printed by the row's demo, which searches one tree for four targets and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Target | Floor | Steps | Ceiling | Steps |
| --- | --- | --- | --- | --- |
| 45 | 40 | 3 | 50 | 3 |
| 40 | 40 | 3 | 40 | 3 |
| 10 | none | 3 | 20 | 3 |
| 90 | 80 | 3 | none | 3 |

Every target costs three comparisons, because the descent reaches a leaf before it stops, and the two ends of one target cost the same.

## The paths and the pair

| Question | Answer |
| --- | --- |
| The path of 45 for the floor | 50, 30, 40 |
| The path of 45 for the ceiling | 50, 30, 40 |
| The path of 10 | 50, 30, 20 |
| The path of 90 | 50, 70, 80 |
| Both answers of 45 | floor 40 in 3 steps, ceil 50 in 3 steps |
| Both answers of an empty tree | floor none in 0 steps, ceil none in 0 steps |
| The recursion for 45 | floor 40 in 3 steps, ceil 50 in 3 steps |

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 34 | eight twice in the six values | positions 3 and 4 |
| 34 | six, which is not there | minus one and minus one |
| 34 | the empty array | minus one and minus one |
| 35 | five in the four values | position 2 |
| 35 | two, which is not there | position 1 |
| 35 | seven, above every value | position 4 |

The array of the two problems is `[5, 7, 7, 8, 8, 10]`, whose first value not below eight is at position three and whose first value above eight is at position five, so the last eight is at position four.

![Diagram: the ledger](../diagrams/fc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One comparison per level] --> B[The last smaller node is the floor]
  B --> C[The last larger node is the ceiling]
  C --> D[The exact value answers both]
  D --> E[An array halves to the same boundaries]
```

</details>

## Where to read next

[The practice route](../problem-sets/fc-practice.md) uses the two boundaries on two real problems, and [the note](../notes/09-floor-and-ceil.md) explains the rule behind the counts.
