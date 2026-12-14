[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a bounded heap of the counts

## The counts come first

Nothing about the order of the array matters, only how often each value appears, so the first pass builds a map from value to count. After that the question is an ordering question over the distinct values, and a bounded heap answers it the same way the previous two rows did.

The heap is a min heap of size k over the counts, and its root is the weakest keeper: the value with the smallest count, or the larger value when two counts are equal. A new value replaces the root only when it is stronger than that, so the heap keeps the k strongest values without ever ordering the rest.

## What happens to each distinct value

| Value that arrives | What happens | What it costs |
| --- | --- | --- |
| while the heap is filling | it is pushed with its count | a walk up |
| no stronger than the root | it is dropped | one comparison |
| stronger than the root | it takes the root's place and is repaired down | a walk down |

The dropped value can never be in the answer, because k stronger values are already known.

## The lesson array by hand

The counts are 1 with three, 2 with two and 3 with one. With a k of two the heap holds 1 and 2 after the second distinct value, and the 3 is dropped because its count is smaller than the root's, so the heap ends as 1 and 2 in two comparisons and five moves.

![Diagram: the root is the weakest keeper](../diagrams/tf-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[Keep a min heap of k counts]
  B --> C[The root is the weakest keeper]
  C --> D[A weaker value is dropped at one comparison]
  D --> E[A stronger value takes the root and walks down]
```

</details>

## Where to read next

- [Why a bucket array needs no comparison](tf-buckets.md)
- [Heap or buckets](../comparisons/tf-forms.md)
- [The row that teaches the reading](../notes/09-top-k-frequent-elements.md)
