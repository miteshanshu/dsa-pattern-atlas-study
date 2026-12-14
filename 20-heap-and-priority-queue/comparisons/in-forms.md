[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Insert, remove or build

## The three readings of the same two walks

| Reading | What it does | Work |
| --- | --- | --- |
| A push | puts a value at the end and walks up | the height |
| A removal | takes the front, moves the last value there and repairs down | the height |
| A build | repairs every node from the bottom up | the count |

All three use the same two walks, and they differ only in how many nodes each one touches. That is why the chapter can teach the walks once and then spend them.

## When each one is the right reading

A push is right when values arrive one at a time and the smallest is wanted after each of them. A removal is right when the front is consumed and the heap has to stay whole afterwards. A build is right when the whole array is known in advance, because then one pass over half the array is enough and pushing every value would cost the count times the logarithm.

| Question | Reading |
| --- | --- |
| The smallest of a growing set | pushes |
| The next smallest, then the next | removals |
| The smallest of a fixed array | a build, or one scan |
| A heap from values already known | a build |

## The cost the order of the inputs decides

A build from values that arrive in decreasing order does almost nothing, because every parent is already smaller than its children after the first repair. A build from values that arrive in increasing order has to move values further, and its total cost is still linear, which is the surprising part of the bottom-up reading.

![Diagram: three readings, two walks](../diagrams/in-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Insert a value at the end and walk up] --> B[Remove the front and repair down]
  B --> C[Build from an array and repair every node]
  C --> D[All three use the same two walks]
  D --> E[They differ only in how many nodes they touch]
```

</details>

## Where to read next

- [Why the walk goes up](../explanations/in-up.md)
- [What a push costs](../explanations/in-cost.md)
- [The row that teaches the push](../notes/03-heap-insertion.md)
