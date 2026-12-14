[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a max heap of size k

## The largest of the keepers is the answer

The kth smallest value is the largest value among the k smallest values of the array. So a heap that holds exactly those k values answers the question at its root, and it answers it with the largest of them, which is why the heap is a max heap.

The row before this one read the same argument with the two words swapped: the smallest of the k largest is the kth largest, so its heap was a min heap. One comparison decides which of the two rows a question belongs to, and the rest of the reading is the same.

## What happens to each value

| Value that arrives | What happens | What it costs |
| --- | --- | --- |
| while the heap is filling | it is pushed | a walk up |
| no smaller than the root | it is dropped | one comparison |
| smaller than the root | it takes the root's place and is repaired down | a walk down |

The dropped value can never be in the answer, because k values smaller than it are already known.

## The lesson array by hand

With a k of two and the array 3, 2, 1, 5, 6, 4 the heap holds 3, 2 after the first two values. The 1 replaces the 3, the 5 is dropped, the 6 is dropped, and the 4 is dropped, so the heap ends as 2, 1 and its root 2 is the second smallest. Six comparisons and one swap in all.

![Diagram: the root decides who stays](../diagrams/ks-maxheap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep exactly k values in a max heap] --> B[The root is the largest kept value]
  B --> C[A larger value is dropped at one comparison]
  C --> D[A smaller value takes the root and walks down]
  D --> E[At the end the root is the kth smallest]
```

</details>

## Where to read next

- [The median is a selection](ks-median.md)
- [Heap, partition or a full sort](../comparisons/ks-forms.md)
- [The row that teaches the selection](../notes/08-kth-smallest-element.md)
