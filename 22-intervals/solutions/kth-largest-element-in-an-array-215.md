# 215. Kth Largest Element in an Array

## The statement

An unsorted array of integers and a rank k. Return the k-th largest value, counting duplicates, without sorting the whole array.

## Hints

1. Keep only the k largest values seen so far.
2. A min heap of size k makes the smallest of them the root, which is exactly the one to drop.
3. After the whole array is read the root is the k-th largest.

## The solution

```java
    /** The k-th largest value, counting duplicates. */
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add(value);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.peek();
    }
```

## Why the root is the answer

The heap holds the k largest values read so far, so the smallest of them is the k-th largest of that prefix. Reading one more value can only replace that root or be dropped, so the invariant holds to the end of the array.

## What it costs

One heap operation per value with the heap capped at k, so the values times the logarithm of k, and k of space. Sorting the whole array would cost more when k is small.

## Duplicates and negatives

Duplicates are counted as separate values, which the heap does without any special case, and negatives need no change because only the order matters.

![Diagram: the kth largest](../diagrams/mev-solution-215.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the array] --> B[Push each value]
    B[Push each value] --> C[Drop the smallest past k]
    C[Drop the smallest past k] --> D[The root is the kth largest]
```

</details>
