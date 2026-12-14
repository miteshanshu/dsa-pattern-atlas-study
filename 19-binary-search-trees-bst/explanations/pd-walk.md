[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The walk to the same answer

## Starting from the top

The walk of the order from the largest value downwards reads the values decreasing, so the first value it meets that is smaller than the target is the answer, and it can stop there.

On the lesson tree the predecessor of eighty costs two visits, because eighty is the first value the walk reads and seventy is the second. The predecessor of fifty costs five, because the walk reads eighty, seventy, sixty, fifty and forty before it stops.

| Value | Visits of the walk | Steps of the descent |
| --- | --- | --- |
| 80 | 2 | 3 |
| 50 | 5 | 2 |
| 40 | 6 | 3 |
| 20 | 7 | 3 |

The walk wins only near the top of the order, and the descent wins everywhere else, because it never reads a value that is not on the path.

## The case that differs

For a value that is not in the tree the two routes answer different questions. The descent answers the predecessor of the value, which does not exist, so it answers nothing; the walk answers the largest value below the target, which is the floor question of an earlier row.

| Target | Descent | Walk |
| --- | --- | --- |
| 45 | none | 40 |
| 10 | none | none |
| 90 | 80 | 80 |

Both answers are correct for their own question, and the difference is worth knowing before choosing a route: a caller who wants the nearest value below a target wants the walk, and a caller who wants the previous value of a set wants the descent.

## What the walk costs in space

The walk holds a stack of the pending left sides, so its space is the height of the tree, while the descent holds one reference and one record. On a chain the walk is as deep as the tree is tall.

![Diagram: the walk from the top](../diagrams/pd-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the order from the largest down] --> B[Stop at the first value below the target]
  B --> C[It costs the position of the value]
  C --> D[An absent value gets the nearest below]
  D --> E[The descent would answer nothing]
```

</details>

## Where to read next

[The two cases](pd-cases.md) take the descent apart, and [the forms](../comparisons/pd-forms.md) compares all three routes.
