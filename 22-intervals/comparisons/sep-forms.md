# The three readings side by side

## One representation, three ways to count

| Reading | What it does |
| --- | --- |
| Pairing | Sorts the ends and starts apart and walks them together |
| Merging | Sorts the intervals and joins the touching pieces |
| Marking | Records every covered point |

The pairing and merging readings cost two sorts, which is n log n for n intervals. The marking reading costs time proportional to the range of coordinates, which is why it is the check and not the shipped reading.

## When each one is right

Pairing is the reading for a total: how many points are covered, how many are free, how long the union is. It needs no merged list, so it is the cheapest way to get a number.

Merging is the reading when the pieces themselves are wanted, because a later question asks which piece covers a point, or how many pieces there are. It costs the same sort and keeps a list.

Marking is the check. It is exact and obviously right, and it is unusable on large coordinates, which is why the row uses it on small ones and never ships it.

## What changes with the convention

The three readings all change at the boundary when the convention changes. Under closed intervals two pieces that meet at a point are one piece; under half-open ones they are two. The row states the closed convention once, in the tests, and every page uses it.

## What the row checks

The pairing and the marking readings agree on every small collection the tests build and on two hundred random ones, and the harness checks three hundred more. The merging reading is the next row's subject and is not part of this row's code.

![Diagram: the three readings side by side](../diagrams/sep-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One representation: a start and an end] --> B[Pairing gives a total]
    B --> C[Merging gives the pieces]
    C --> D[Marking gives the check]
```

</details>
