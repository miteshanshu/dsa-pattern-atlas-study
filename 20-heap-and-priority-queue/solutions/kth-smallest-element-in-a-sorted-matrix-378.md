[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 378. Kth Smallest Element in a Sorted Matrix

## The statement

Given a square matrix whose rows and columns are each sorted ascending, return the kth smallest value of its contents, counting equal values separately.

## Hints

1. The rows and columns being sorted tells you how the values are laid out, not which of them is kth.
2. Read the matrix as one stream and keep the k smallest values seen so far.
3. A max heap of size k keeps them, so its root is the largest of the keepers and therefore the answer.

## The solution

```java
/** LeetCode 378. Kth Smallest Element in a Sorted Matrix. */
public final class Q378 {

    private Q378() {
    }

    /**
     * The kth smallest value of a matrix whose rows and columns are each sorted ascending.
     *
     * <p>The matrix is read as one stream of values, and a max heap of size k keeps the k smallest
     * values seen so far, so its root is the answer when the stream ends. The heap never holds more
     * than k values, which is the memory the problem asks to keep below the count of the matrix.</p>
     */
    public static int kthSmallest(int[][] matrix, int k) {
        int[] heap = new int[k];
        int size = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                if (size < k) {
                    heap[size] = value;
                    size++;
                    siftUp(heap, size);
                } else if (value < heap[0]) {
                    heap[0] = value;
                    siftDown(heap, size);
                }
            }
        }
        return heap[0];
    }

    private static void siftUp(int[] heap, int size) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[parent] >= heap[i]) {
                return;
            }
            int held = heap[parent];
            heap[parent] = heap[i];
            heap[i] = held;
            i = parent;
        }
    }

    private static void siftDown(int[] heap, int size) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && heap[left] > heap[largest]) {
                largest = left;
            }
            if (right < size && heap[right] > heap[largest]) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            int held = heap[i];
            heap[i] = heap[largest];
            heap[largest] = held;
            i = largest;
        }
    }
}
```

## What it costs

One pass over the matrix with a heap that never holds more than k values, so the work is the count times the logarithm of k and the memory is k rather than the count of the matrix.

## On the official examples

- The three by three matrix 1, 5, 9, 10, 11, 13, 12, 13, 15 with a k of eight answers 13, because the sorted contents are 1, 5, 9, 10, 11, 12, 13, 13, 15.
- The single value matrix minus 5 with a k of one answers -5.

## Why the sorted order is not used

A reading that used the sorted rows would merge them from the smallest, which also works and is the reading a later row of this chapter takes up. The heap of size k does not need the order at all: it would answer the same question on an unsorted matrix, which is worth knowing because it tells you the order was a convenience rather than a requirement.

![Diagram: the matrix as one stream](../diagrams/ks-solution-378.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the matrix row by row] --> B[Keep a max heap of the k smallest]
  B --> C[A larger value is dropped at one comparison]
  C --> D[A smaller value takes the root]
  D --> E[The root is the kth smallest at the end]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/max-heap-of-size-k.md)
- [The median meeting point](minimum-moves-to-equal-array-elements-ii-462.md)
- [The row that teaches the selection](../notes/08-kth-smallest-element.md)
