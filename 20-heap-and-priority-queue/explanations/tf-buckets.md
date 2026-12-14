[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a bucket array needs no comparison

## A count is already an index

Every count is a whole number between one and the length of the array, so an array of lists indexed by count holds every value in its own place. Writing a value into `buckets[count]` costs one step, and reading the buckets from the largest count down visits the values in the order the answer needs, without comparing two counts at all.

That is the whole trick of a bucket reading: the key is small, whole and bounded, so it can be used as an address instead of as something to compare.

| Step | Cost |
| --- | --- |
| counting the values | one pass |
| placing each distinct value in its bucket | one step per distinct value |
| walking the buckets from the top | one step per bucket, until k values are taken |

## What it costs in space

The array of buckets has one slot per possible count, which is the length of the input, so the reading trades space for time. On a thousand values that is a thousand empty lists, which is cheap; on a stream that never ends it is not.

## Ties inside a bucket

Two values with the same count sit in the same bucket, and the answer needs the smaller value first. Sorting that bucket is enough, and a bucket is short unless the input has many values with the same count, which is the case the heap reading handles just as well.

On the lesson array the buckets for counts three, two and one hold 1, 2 and 3, and reading from the top with a k of two gives 1 and 2 in five moves and no comparison.

![Diagram: the count is the address](../diagrams/tf-buckets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[A count is a small whole number]
  B --> C[So it can be used as an index]
  C --> D[Place each value in the bucket of its count]
  D --> E[Read the buckets from the top until k are taken]
```

</details>

## Where to read next

- [Why a bounded heap of the counts](tf-heap.md)
- [Heap or buckets](../comparisons/tf-forms.md)
- [The ledger of this row](../worked-examples/tf-ledger.md)
