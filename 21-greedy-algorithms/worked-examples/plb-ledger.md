# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| String | Parts | Sizes |
| --- | --- | --- |
| ababcbacadefegdehijhklij | 3 | 9, 7, 8 |
| a | 1 | 1 |
| aaaa | 1 | 4 |
| abc | 3 | 1, 1, 1 |
| abac | 2 | 3, 1 |
| eccbbbbdec | 1 | 10 |
| a hundred letters | 20 | - |

## What each case shows

The lesson is the case the row is built around: the first part stretches to the last a, past the last b and the last c.

A single letter and four copies of one letter are the two ends of the same rule: one part either way, because there is nothing to cut between.

Three letters that never return are the smallest case with a real choice, and the answer is three parts.

The case that shows the stretch is abac: the first part has to reach the returning a, so the c stands alone.

The other case has one part of ten because the first letter returns at the very end.

The hundred-letter case is built as twenty blocks of five and parts into twenty pieces. The sizes are a dash because the demo prints only how many pieces come out.

## The two readings on every case

Every case prints the closure sizes beside the running maximum, and the lesson also prints the exhaustive search, so the ledger is the record that the readings agree.

![Diagram: the ledger](../diagrams/plb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo cases] --> B[The lesson leaves three]
    B --> C[A single letter leaves one]
    C --> D[A returning letter stretches]
    D --> E[A hundred letters leave twenty]
```

</details>
