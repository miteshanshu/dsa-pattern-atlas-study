[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap or buckets

## The two readings of one question

| Reading | Compares counts | Extra space |
| --- | --- | --- |
| a heap of size k | yes, the logarithm of k per distinct value | k values |
| a bucket array | no | one slot per possible count |

Both start from the same frequency map, so the difference is only in how the ordering happens. The heap orders as it reads and keeps k values; the buckets order nothing and read in order.

## When each reading is the right one

A heap is right when the counts are large, when the values arrive over time, or when the number of distinct values is huge and the input length is not a useful bound on a count. Buckets are right when the counts are bounded by the length of the input and the input is already in memory, which is the usual case in an interview.

| Question | Reading |
| --- | --- |
| counts bounded by the input length | buckets |
| values arriving over time | a heap |
| k much smaller than the distinct count | either, the heap reads less |
| the whole order of the counts wanted | a sort |

## What each one gives up

The heap gives up nothing in space but pays comparisons. The buckets give up space and need the counts to be small whole numbers, which is why the same trick does not work for a sum or a distance.

On a thousand values drawn from two hundred, with a k of ten, the heap made 339 comparisons and the buckets made none, and both took 207 and 111 moves respectively. Neither is wrong; the reading follows the shape of the key.

![Diagram: one question, two readings](../diagrams/tf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[A heap orders the counts as it reads]
  B --> C[A bucket array uses the count as an index]
  C --> D[A small bounded count favours buckets]
  D --> E[A stream or a large count favours the heap]
```

</details>

## Where to read next

- [Why a bounded heap of the counts](../explanations/tf-heap.md)
- [Why a bucket array needs no comparison](../explanations/tf-buckets.md)
- [The row that teaches the reading](../notes/09-top-k-frequent-elements.md)
