[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a min heap of size k

## The smallest of the keepers is the answer

The kth largest value is the smallest value among the k largest values of the array. So a heap that holds exactly those k values answers the question at its root, and it answers it with the smallest of them, which is why the heap is a min heap.

That is the opposite of what the row before this one used. A max heap puts the largest value at the front because the largest is what leaves. Here the smallest of the kept values is what decides who stays, so it has to be the value the heap can compare against in one step.

## What happens to each value

| Value that arrives | What happens | What it costs |
| --- | --- | --- |
| while the heap is filling | it is pushed | a walk up |
| no larger than the root | it is dropped | one comparison |
| larger than the root | it takes the root's place and is repaired down | a walk down |

The dropped value can never be in the answer, because k values larger than it are already known. That is the whole saving of the reading: most values cost one comparison and nothing else.

## The lesson array by hand

With k of two and the array 3, 2, 1, 5, 6, 4 the heap holds 2, 3 after the first two values. The 1 is dropped, the 5 replaces the 2, the 6 replaces the 3, and the 4 is dropped, so the heap ends as 5, 6 and its root 5 is the second largest. Seven comparisons and three swaps in all.

![Diagram: the root decides who stays](../diagrams/kl-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep exactly k values in a min heap] --> B[The root is the smallest kept value]
  B --> C[A smaller value is dropped at one comparison]
  C --> D[A larger value takes the root and walks down]
  D --> E[At the end the root is the kth largest]
```

</details>

## Where to read next

- [How a partition finds the place](kl-partition.md)
- [Heap, partition or a full sort](../comparisons/kl-forms.md)
- [The row that teaches the selection](../notes/07-kth-largest-element.md)
