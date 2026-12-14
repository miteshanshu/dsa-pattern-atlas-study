# The ledger of cases

![Diagram: the cases the demo prints](../diagrams/icv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson array of five steps] --> B[Two rounds and two jumps]
    B[Two rounds and two jumps] --> C[Walled array stops at index three]
    C[Walled array stops at index three] --> D[A single zero is zero jumps]
    D[A single zero is zero jumps] --> E[Six clips cover ten in three]
    E[Six clips cover ten in three] --> F[Two clips that only touch still cover]
    F[Two clips that only touch still cover] --> G[A gap returns minus one]
```

</details>

## The cases the demo prints

| Case | Answer |
| --- | --- |
| Steps 2, 3, 1, 1, 4 | 2 |
| Steps 3, 2, 1, 0, 4 | -1 |
| One step of zero | 0 |
| Steps 1, 0, 0 | -1 |

## The rounds behind those answers

| Case | Round ends |
| --- | --- |
| Steps 2, 3, 1, 1, 4 | 0, 2, 4 |
| Steps 3, 2, 1, 0, 4 | 0, 3 |
| Steps 1, 0, 0 | 0, 1 |

## The ranges behind the count

| Case | Answer |
| --- | --- |
| Six clips over ten | 3 |
| Two clips with a hole | -1 |
| Two clips that touch | 2 |
| One clip over ten | 1 |
| No clips at all | -1 |

## The union and the two practices

| Case | Answer |
| --- | --- |
| Three ranges overlapping | 6 |
| Two ranges apart | 2 |
| No ranges | 0 |
| Partition labels, first string | 9, 7, 8 |
| Partition labels, second string | 10 |
| Jump Game III from index 5 | true |
| Jump Game III from index 2 | false |

Every number in this table is printed by the row's demo, and the demo is checked against the saved run before the pages are written.

## Where to read next

- [The array reading](../explanations/icv-jumps.md)
- [The range reading](../explanations/icv-clips.md)
- [The practice route](../problem-sets/icv-practice.md)
