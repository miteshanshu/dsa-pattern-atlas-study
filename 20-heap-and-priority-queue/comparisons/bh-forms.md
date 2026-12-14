[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# A build or a push for every value

## The two ways to make a heap from an array

| Way | What it does | Work |
| --- | --- | --- |
| Push every value | starts empty and pushes each value | the count times the height in the worst case |
| Repair every node from the bottom up | starts with the array and repairs half of it | the count |

Both produce a heap holding the same values, and the difference is only in how the work is arranged.

## When each one is the right reading

A push build is right when the values arrive one at a time and a heap is wanted after each of them, because then the pushes are the work itself. A bottom-up build is right when the whole array is known at once and nothing is wanted until the end.

| Question | Reading |
| --- | --- |
| A heap from a known array | a bottom-up build |
| The smallest after each new value | pushes |
| A heap that is then emptied | a build, then removals |
| One value added to a heap | one push |

## What the build cannot do

It cannot run on values that arrive one at a time, because it needs the whole array to know where the leaves are. That is the trade: the build is cheaper, and it needs all the values before it starts.

![Diagram: two ways to the same heap](../diagrams/bh-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push every value into an empty heap] --> B[Each push walks up to the root]
  B --> C[Repair every node from the bottom up]
  C --> D[Both produce the same heap]
  D --> E[The second does less work on large arrays]
```

</details>

## Where to read next

- [Why the bottom half is already done](../explanations/bh-half.md)
- [What the build costs](../explanations/bh-cost.md)
- [The row that teaches the build](../notes/05-build-heap.md)
