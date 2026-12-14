[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 9. Top K Frequent Elements

## The problem in one line

Count the values, then order the distinct values by their counts and take the first k, which a bounded heap does without ordering everything and a bucket array does without comparing at all.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| Frequency map, then a heap of size k | the k most frequent values seen so far | the count plus the distinct count times the logarithm of k |
| Frequency map, then buckets | one bucket per count | the count plus the distinct count |

Both readings begin with the same pass, which turns the array into a map from value to count. The heap then orders the counts as it goes; the buckets place each value at the index of its own count and order nothing.

## On the lesson array

The lesson array is 1, 1, 1, 2, 2, 3, so the counts are 1 with three copies, 2 with two and 3 with one. For a k of two the answer is 1 and 2 in both readings.

| Array | k | Answer | Heap | Buckets |
| --- | --- | --- | --- | --- |
| 1, 1, 1, 2, 2, 3 | 2 | 1, 2 | 2 comparisons, 5 moves | 5 moves |
| 4, 4, 6, 6, 8 | 2 | 4, 6 | 2 comparisons, 5 moves | 5 moves |
| 1, 1, 2, 2, 3 | 3 | 1, 2, 3 | 3 comparisons, 8 moves | 6 moves |

A tie between counts puts the smaller value first, which both readings do: the heap ranks a smaller value as weaker so it leaves first, and the bucket for a count is sorted by value before it is read.

## The code

```java
                comparisons++;
                if (!weaker(heapValue[0], heapCount[0], value, count)) {
                    continue;
                }
                heapValue[0] = value;
                heapCount[0] = count;
```

The heap keeps a value and its count together, so the comparison has both numbers it needs. The bucket reading writes each value into `buckets[count]`, then walks the buckets from the largest count down until k values are taken.

## What it costs

On a thousand random values drawn from two hundred, with a k of ten, the heap made 339 comparisons and 111 moves and the buckets made 207 moves with no comparison at all. The bucket reading is linear because a count is already an index, and the heap is the reading to prefer when the counts are large or the values arrive over time.

![Diagram: count first, then order the counts](../diagrams/09-top-k-frequent-elements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[Now order the distinct values by count]
  B --> C[A heap of size k keeps the top ones]
  C --> D[Or place each value in the bucket of its count]
  D --> E[Walk the buckets from the top]
  E --> F[Both answer with the same k values]
```

</details>

## Where to read next

- [Why a bounded heap of the counts](../explanations/tf-heap.md)
- [Why a bucket array needs no comparison](../explanations/tf-buckets.md)
- [Heap or buckets](../comparisons/tf-forms.md)
- [The ledger of this row](../worked-examples/tf-ledger.md)
- [Practice route](../problem-sets/tf-practice.md)
- [The guide this row writes](../../patterns/top-k-by-frequency.md)
