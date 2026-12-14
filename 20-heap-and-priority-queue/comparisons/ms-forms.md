[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Two heaps, a sorted array or a tree

## The three ways to the middle of a stream

| Way | An add | A median | Extra space |
| --- | --- | --- | --- |
| sorted array | the count | a read | the count |
| two heaps | the logarithm of the count | a read | the count |
| balanced tree with counts | the logarithm of the count | the logarithm of the count | the count |

All three keep every value, so the space is the same. What differs is where the work sits: the array pays on the add, the heaps pay a little on the add and nothing on the read, and a tree pays a little on both.

## When each reading is the right one

A sorted array is right when the stream is short, or when the values arrive in an order that keeps the shifts small. Two heaps are right when only the median is wanted, which is the usual case and the one this row teaches. A balanced tree with counts is right when the question moves, for example when the kth value of a window is wanted as well as the median, because it answers any rank rather than only the middle.

| Question | Reading |
| --- | --- |
| the median after every add | two heaps |
| the kth value of a window that slides | a tree or a heaps-with-deletion reading |
| a short stream, read once | a sorted array |
| the median and the whole order | a sorted array |

## The middle is cheaper than the order

Nothing in the two-heap reading ever sorts anything. The heaps only promise that one front is the largest of the smaller half and the other is the smallest of the larger half, which is exactly what the median needs and less than the whole order.

![Diagram: three ways to the middle of a stream](../diagrams/ms-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep a sorted array] --> B[Keep two heaps facing each other]
  B --> C[Keep a balanced search tree with counts]
  C --> D[Two heaps give a constant time median]
  D --> E[A tree also answers the kth value]
```

</details>

## Where to read next

- [Why two heaps face each other](../explanations/ms-two-heaps.md)
- [The sorted array beside them](../explanations/ms-sorted-array.md)
- [The row that teaches the reading](../notes/13-find-median-from-data-stream.md)
