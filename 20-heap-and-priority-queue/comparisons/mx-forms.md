[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Two directions, one structure

## The choice the direction makes

| Reading | Constant time | Costs a scan |
| --- | --- | --- |
| A min heap | the smallest value | the largest value |
| A max heap | the largest value | the smallest value |

Both keep the whole structure in one array, both repair one path in the height of the tree, and both answer their own question in constant time. The choice between them is a choice about which end of the order the question asks for.

## How the mirror is written

There are three ways to get the other direction, and they are not equally good.

| Way | What it does | Cost |
| --- | --- | --- |
| A second class | writes the comparisons the other way round | one class, read twice |
| A flag | branches on the direction inside the comparisons | a branch per comparison |
| Negated values | stores minus the values in a min heap | an overflow risk and a lost value |

The first is the one this chapter uses, because the comparison is the only thing that differs and a second class makes that explicit. The third works on small values and fails on the smallest integer, which has no positive counterpart.

## Where the direction is decided by the question

| Question | Direction |
| --- | --- |
| The smallest of a stream | min |
| The largest pile to halve | max |
| The k largest values so far | min heap of k values |
| The most frequent value first | max heap of counts |

The third row is the one that surprises people: the k largest values are kept in a min heap of k, because the smallest of those k is the one a new value has to beat.

![Diagram: the direction is chosen by the question](../diagrams/mx-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two directions, one structure] --> B[Both keep the front in constant time]
  B --> C[Both repair one path in the height]
  C --> D[The other end costs a scan or a second heap]
  D --> E[So the direction is chosen by the question]
```

</details>

## Where to read next

- [The rule turned round](../explanations/mx-mirror.md)
- [The repair that moves the largest](../explanations/mx-repair.md)
- [The row that states the rule](../notes/02-max-heap.md)
