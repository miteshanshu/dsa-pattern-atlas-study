# Greedy by end or the weighted recurrence

## What each one answers

| Reading | What it keeps | The answer |
| --- | --- | --- |
| Greedy by end | The earliest end so far | The most intervals |
| Recurrence | One best total per job | The largest weight |
| Binary search | The last job that fits | The index the recurrence needs |

## Where they agree

Both readings choose intervals that do not overlap, and with every weight equal to one the recurrence returns the same count the greedy rule does. The binary search is not an alternative to the recurrence; it is the step that makes the recurrence cheap.

## Where they differ

The greedy rule never has to compare weights, so it is linear once the jobs are sorted, and it is wrong the moment weights differ: the nested case takes two light jobs over one heavy one, which no earliest-end rule can see. The recurrence keeps a table and pays a logarithm per job for the search, and it answers the weighted question the greedy rule cannot.

## Which one to reach for

When every interval counts the same, the greedy rule is the answer and the table is wasted work. When the intervals carry weights, the recurrence is the only one of the two that is correct, and the binary search is what keeps it from being quadratic.

## Where to read next

- [Sorting by end](../explanations/wis-sort-end.md)
- [The recurrence](../explanations/wis-dp.md)
- [Weighted interval scheduling](../../patterns/weighted-interval-scheduling.md)

![Diagram: the two readings](../diagrams/wis-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Greedy by earliest end] --> B[The most intervals]
    B[The most intervals] --> C[DP with binary search]
    C[DP with binary search] --> D[The largest total weight]
```

</details>
