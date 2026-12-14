[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 18. Sort K-Sorted Array

## The problem in one line

Every value is at most k places from where it belongs, so the smallest value still to come is always inside the next k plus one values, and a min heap of that size gives it in one read.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a min heap of k plus one | the values that could still come next | values times log of k |
| an insertion sort bounded to k | the values already placed | values times k |

The heap reading pushes a value, writes out the front as soon as the heap holds more than k values, and drains at the end. The insertion reading leans on the same fact from the other side: a value never has to travel more than k places, so the inner loop stops after k steps.

## On the lesson runs

| Values | k | Window |
| --- | --- | --- |
| 3, 4, 2, 6, 5, 8 | 2 | 3 |
| 6, 5, 3, 2, 8, 10, 9 | 3 | 4 |
| 2, 1, 4, 3 | 1 | 2 |
| 1, 2, 3, 4, 5 | 2 | 3 |
| 7 | 0 | 1 |

| Values | Pops | Comparisons | Swaps |
| --- | --- | --- | --- |
| 3, 4, 2, 6, 5, 8 | 6 | 7 | 3 |
| 6, 5, 3, 2, 8, 10, 9 | 7 | 10 | 7 |
| 2, 1, 4, 3 | 4 | 3 | 2 |
| 1, 2, 3, 4, 5 | 5 | 4 | 0 |

A pop is one value written out of the heap, and the comparisons and swaps are the insertion reading's work. An already sorted array makes no swap at all, because every comparison finds the neighbour in order.

## The code

```java
            if (heap.size() > k) {
                out[at++] = heap.poll();
                pops++;
            }
```

The condition is the whole reading: once the heap holds k plus one values, everything that could still be smaller than the front has already been seen, so the front is safe to write out.

## What it costs

The heap never holds more than k plus one values, so each value costs the logarithm of k and the whole sort costs the values times that, with the output in its own array. The insertion reading costs at most k comparisons per value, which is cheaper when k is tiny and dearer when k is close to the number of values. On a thousand values with a k of fifty the heap never held more than 51 values, made 1000 pops and 1000 pushes, and the insertion reading made 9864 comparisons and 8868 swaps.

![Diagram: the window holds what could still come next](../diagrams/18-sort-k-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every value is at most k places from home] --> B[The next smallest is inside the window]
  B[The next smallest is inside the window] --> C[A heap of k plus one gives it]
  C[A heap of k plus one gives it] --> D[Write it out and take the next value]
```

</details>

## Where to read next

- [Why the window is k plus one](../explanations/ksa-window.md)
- [The reading without a heap](../explanations/ksa-insertion.md)
- [Heap, insertion or a full sort](../comparisons/ksa-forms.md)
- [The ledger of this row](../worked-examples/ksa-ledger.md)
- [Practice route](../problem-sets/ksa-practice.md)
- [The guide this row writes](../../patterns/min-heap-of-size-k-plus-one.md)
