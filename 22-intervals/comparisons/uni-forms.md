# The readings side by side

## What each one keeps

| Reading | What it keeps | The question it answers |
| --- | --- | --- |
| Merge | The pieces | Where the covered parts are |
| Pairing | Two sorted lists | The length alone |
| Gaps | The uncovered stretches | What is left out |

## Where they agree

The merge and the pairing always report the same length, and the tests check that on two hundred random lists. They differ in what they build, not in what they measure.

## Where they differ

The merge answers every question about the union, because the pieces are the answer to most of them. The pairing answers only the length, and answers it without an output list. The gaps reading is the merge's pieces read as the space between them.

## Which one to reach for

When the answer is the pieces or anything about them, the merge is the reading. When the only number wanted is the length, the pairing is the shorter code. Both need the list sorted, and both use the same boundary rule.

## Where to read next

- [The merge and the length](../explanations/uni-merge.md)
- [The pairing reading](../explanations/uni-pairing.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)

![Diagram: the readings](../diagrams/uni-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Merge: the pieces] --> B[Pairing: two sorted lists]
    B[Pairing: two sorted lists] --> C[Gaps: what is left out]
    C[Gaps: what is left out] --> D[All three read one union]
```

</details>
