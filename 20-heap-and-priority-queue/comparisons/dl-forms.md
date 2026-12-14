[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# A push, a removal or a build

## The three readings and where their walks start

| Reading | Where the walk starts | How far it goes |
| --- | --- | --- |
| A push | the last slot | up to the root |
| A removal | the root | down to a leaf |
| A build | every node with a child, from the bottom up | down from each |

The shape rule is the same in all three, and the repair is the same pair of walks. What changes is which end of the tree the work starts at, and that is decided by where the change happened.

## When each one is the right reading

A removal is right when the front is consumed and the heap has to stay whole: a priority queue that hands out the smallest value, a stream whose median is wanted after each value, a set of candidates that keeps shrinking.

| Question | Reading |
| --- | --- |
| The smallest value, once | one scan |
| The smallest value, then the next | removals |
| The smallest value after each new value | pushes |
| A heap from a known array | a build |

## The pair that keeps a heap in order

A push and a removal are inverses: one adds a value at the end and carries it up, the other takes the front and carries the last value down. A priority queue is exactly those two calls, and the rest of the chapter's problems are built from them.

![Diagram: three readings, three starting points](../diagrams/dl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A push walks up from the end] --> B[A removal walks down from the root]
  B --> C[A build repairs every node from the bottom up]
  C --> D[All three keep the same shape rule]
  D --> E[They differ in where the walk starts]
```

</details>

## Where to read next

- [Why the last value fills the hole](../explanations/dl-move.md)
- [What a removal costs](../explanations/dl-cost.md)
- [The row that teaches the removal](../notes/04-heap-deletion.md)
