# The ledger

The ledger records what the demo prints, case by case, so every number in the row traces to a run.

## The cases

| Case | Cost | Steps |
| --- | --- | --- |
| 1, 2, 3, 4 | 19 | 3 |
| 5, 5, 5 | 25 | - |
| 7 | 0 | 0 |
| 1, 1, 1, 1, 100 | 112 | - |
| a hundred weights | 14480 | 99 |

## What each case shows

The lesson is the smallest case with a choice: joining 1 and 2 costs 3, joining that with 3 costs 6, joining that with 4 costs 10, and the total is 19, which the exhaustive search confirms.

The level set shows a tie: three weights of 5 can be joined in any order and the cost is 25 either way, with the last one joined at depth one.

The single weight is the smallest possible problem: no joins, no cost, and a depth of zero.

The heavy case is where the reading earns its keep: four light weights are joined among themselves at depth three and the 100 is joined last at depth one, which is what a prefix code should do with a symbol that dominates.

The hundred-weight case is the largest the row prints, and it takes ninety-nine joins, one fewer than the number of weights.

## The checks

Every case prints the exhaustive search's cost where the row is small enough for one, and the tests assert that the cost equals the weighted depths and that the depths satisfy the Kraft equality. The thousand-amount style check of the previous rows is replaced here by two hundred random sets compared with the search.

![Diagram: the ledger](../diagrams/huf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The demo cases"] --> B["1, 2, 3 and 4 cost 19"]
 B --> C["Three weights of 5 cost 25"]
 C --> D["One weight costs nothing"]
 D --> E["A hundred weights take 99 joins"]
```

</details>

[Editable diagram](../diagrams/huf-ledger.mmd).

## Where to read next

- [The row](../notes/13-huffman-coding.md)
- [The three readings](../comparisons/huf-forms.md)
- [The practice](../problem-sets/huf-practice.md)
