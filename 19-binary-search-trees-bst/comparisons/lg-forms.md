[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The walk, the sort and the heap

## Four ways to the kth largest

| Form | Visits on k = 3 | Space | Needs a tree |
| --- | --- | --- | --- |
| Mirror loop over a stack | 3 | the height | yes |
| Mirror recursion with a counter | 3 | the height | yes |
| Read everything, then sort | 7 | one list | yes |
| Heap of the k largest | one pass, a logarithm per value | k values | no |

The first two emit the same values in the same order and stop at the same visit. The sort answers the same question for the whole tree. The heap is the form to use when there is no tree at all, because it maintains the order instead of reading it.

## The two walks against each other

| Question | Walk | Worst shape |
| --- | --- | --- |
| kth smallest | left, node, right | a right chain |
| kth largest | right, node, left | a left chain |

Each walk is cheap on the shape that is expensive for the other, so which one to write depends on the shape as much as on the question.

## Choosing

- Use the mirror walk for a position from the top of the order, and the plain walk for a position from the bottom.
- Use the loop when the shape may be a chain, because it holds the same stack without the pending calls.
- Use the sort only when the shape cannot be trusted to obey the rule.
- Use a heap when the values arrive over time, as the practice problem of this row does.
- Never walk the whole tree for one position when the walk can stop at k.

![Diagram: four forms, one question](../diagrams/lg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One question, four forms] --> B[The mirror loop stops at k]
  B --> C[The mirror recursion stops at k]
  C --> D[Sorting pays for the whole tree]
  D --> E[A heap maintains the order]
```

</details>

## Where to read next

[What the kth largest costs](../explanations/lg-cost.md) counts the visits, and the [note](../notes/08-kth-largest-element.md) holds the lesson's numbers.
