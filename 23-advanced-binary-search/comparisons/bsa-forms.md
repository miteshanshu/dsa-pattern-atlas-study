# Three searches side by side

![Diagram: three readings of one walk](../diagrams/bsa-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Search a sorted array] --> B[The index is the answer]
    B[The index is the answer] --> C[Search a number with a test]
    C[Search a number with a test] --> D[The candidate is the answer]
    D[The candidate is the answer] --> E[Search a real number with a test]
```

</details>

## What the walk reads

| Reading | What decides the middle |
| --- | --- |
| A sorted array | The value stored at the middle index |
| A number with a test | The test on the candidate itself |
| A real number | The test on the candidate itself |

The first reading needs the array to be sorted, because the comparison at the middle is what throws half of it away. The second reading needs no array at all: the candidates are consecutive numbers and the test replaces the comparison. The third is the same as the second with a stopping rule based on how close the ends are rather than on whether they met.

## What the answer is

| Reading | What comes back |
| --- | --- |
| A sorted array | An index, or the position it would occupy |
| A number with a test | The boundary candidate |
| A real number | A value within a stated tolerance |

## Where the row's own work sits

The row teaches the second reading, because both of its practices ask for a whole number and both fix the range of candidates in the statement. The first reading is the one the searching chapter already covers, and the third is a change of stopping rule rather than a change of idea, so it is named here and left to the row of the source that owns it.

## Where to read next

- [The predicate is the answer](../explanations/bsa-predicate.md)
- [The two directions and their sentinels](../explanations/bsa-directions.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
