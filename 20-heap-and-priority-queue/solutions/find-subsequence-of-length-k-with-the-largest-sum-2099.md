[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2099. Find Subsequence of Length K With the Largest Sum

## The statement

Given an array and a number k, return a subsequence of length k with the largest possible sum, in the order the values appear in the array.

## Hints

1. The sum of a subsequence is the sum of the values chosen, so only the values matter for the sum.
2. The k largest values of the array are always the right values, whatever their order.
3. A min heap of size k keeps those values, and a second array beside it remembers where each one came from.

## The solution

```java
import java.util.Arrays;

/** LeetCode 2099. Find Subsequence of Length K With the Largest Sum. */
public final class Q2099 {

    private Q2099() {
    }

    /**
     * A subsequence of length k with the largest possible sum, in the order the values appear.
     *
     * <p>The sum of a subsequence is the sum of the values chosen, so the answer always takes the k
     * largest values and nothing else. A min heap of size k keeps those values together with where
     * they came from, and the places are then sorted so the answer keeps the original order.</p>
     */
    public static int[] maxSubsequence(int[] nums, int k) {
        int[] heapValue = new int[k];
        int[] heapIndex = new int[k];
        int size = 0;
        for (int i = 0; i < nums.length; i++) {
            if (size < k) {
                heapValue[size] = nums[i];
                heapIndex[size] = i;
                size++;
                siftUp(heapValue, heapIndex, size);
            } else if (nums[i] > heapValue[0]) {
                heapValue[0] = nums[i];
                heapIndex[0] = i;
                siftDown(heapValue, heapIndex, size);
            }
        }
        int[] order = Arrays.copyOf(heapIndex, k);
        Arrays.sort(order);
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            answer[i] = nums[order[i]];
        }
        return answer;
    }

    private static void siftUp(int[] value, int[] index, int size) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (value[parent] <= value[i]) {
                break;
            }
            int heldValue = value[parent];
            value[parent] = value[i];
            value[i] = heldValue;
            int heldIndex = index[parent];
            index[parent] = index[i];
            index[i] = heldIndex;
            i = parent;
        }
    }

    private static void siftDown(int[] value, int[] index, int size) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < size && value[left] < value[smallest]) {
                smallest = left;
            }
            if (right < size && value[right] < value[smallest]) {
                smallest = right;
            }
            if (smallest == i) {
                return;
            }
            int heldValue = value[i];
            value[i] = value[smallest];
            value[smallest] = heldValue;
            int heldIndex = index[i];
            index[i] = index[smallest];
            index[smallest] = heldIndex;
            i = smallest;
        }
    }
}
```

## What it costs

One pass with a heap that never holds more than k values, then a sort of k places, so the work is the count times the logarithm of k.

## On the official examples

- 2, 1, 3, 3 with a k of two answers 3 and 3.
- Minus 1, minus 2, 3, 4 with a k of three answers -1, 3 and 4, because the length forces one negative value in.
- 3, 4, 3, 3 with a k of two answers 3 and 4.

## Why the places have to travel with the values

The answer is a subsequence, so the order of the chosen values has to be the order of the array. A heap of values alone would lose that, which is why the reading keeps the place beside each value and sorts the k places at the end.

![Diagram: keep the values and their places](../diagrams/kl-solution-2099.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep a min heap of k values] --> B[And the place each value came from]
  B --> C[A larger value replaces the smallest kept]
  C --> D[Sort the k places at the end]
  D --> E[Read the answer in the array order]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/kth-largest-selection.md)
- [The strongest values](the-k-strongest-values-in-an-array-1471.md)
- [The row that teaches the selection](../notes/07-kth-largest-element.md)
