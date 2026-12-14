[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1471. The k Strongest Values in an Array

## The statement

A value is stronger than another when it is further from the centre of the array, and the larger value wins when two are equally far. Given the array and a number k, return the k strongest values in any order.

## Hints

1. The centre is the middle value in sorted order, which is a selection rather than a full sort.
2. Once the centre is known, every value has a strength, and the answer is the k largest strengths.
3. A min heap of size k whose root is the weakest value kept so far decides in one comparison whether a value belongs.

## The solution

```java
/** LeetCode 1471. The k Strongest Values in an Array. */
public final class Q1471 {

    private Q1471() {
    }

    /**
     * The k values furthest from the centre of the array, the larger value first when two are equally
     * far from it.
     *
     * <p>The centre is the middle value in sorted order, which a partition finds without sorting the
     * whole array. Once the centre is known, every value is measured by its distance from it, and the
     * k largest distances are kept in a min heap of size k whose root is the weakest value kept so
     * far, so one comparison per value says whether it belongs in the answer.</p>
     */
    public static int[] strongestKValues(int[] arr, int k) {
        int middle = (arr.length - 1) / 2;
        int centre = KthLargest.byQuickselect(arr, arr.length - middle).value();
        int[] kept = new int[k];
        int size = 0;
        for (int value : arr) {
            if (size < k) {
                kept[size] = value;
                size++;
                siftUp(kept, size, centre);
            } else if (weaker(kept[0], value, centre)) {
                kept[0] = value;
                siftDown(kept, size, centre);
            }
        }
        int[] answer = new int[k];
        System.arraycopy(kept, 0, answer, 0, k);
        return answer;
    }

    private static boolean weaker(int first, int second, int centre) {
        long firstDistance = Math.abs((long) first - centre);
        long secondDistance = Math.abs((long) second - centre);
        if (firstDistance != secondDistance) {
            return firstDistance < secondDistance;
        }
        return first < second;
    }

    private static void siftUp(int[] kept, int size, int centre) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (!weaker(kept[i], kept[parent], centre)) {
                break;
            }
            int held = kept[parent];
            kept[parent] = kept[i];
            kept[i] = held;
            i = parent;
        }
    }

    private static void siftDown(int[] kept, int size, int centre) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < size && weaker(kept[left], kept[smallest], centre)) {
                smallest = left;
            }
            if (right < size && weaker(kept[right], kept[smallest], centre)) {
                smallest = right;
            }
            if (smallest == i) {
                return;
            }
            int held = kept[i];
            kept[i] = kept[smallest];
            kept[smallest] = held;
            i = smallest;
        }
    }
}
```

## What it costs

One selection for the centre, then one pass over the array with a heap that never holds more than k values, so the work is the count times the logarithm of k after the selection.

## On the official examples

- 1, 2, 3, 4, 5 with a k of two has its centre at 3, and the answer is 5 and 1, because 5 beats 1 on the tie.
- 1, 1, 3, 5, 5 with a k of two answers 5 and 5.
- 6, 7, 11, 7, 6, 8 with a k of five has its centre at 7 and answers 11, 8, 6, 6 and 7.

## Why the tie-break is part of the comparison

Two values the same distance from the centre are not equally strong: the larger one is stronger. The comparison therefore looks at the distance first and the value second, and a heap that ignored the second would keep the wrong value whenever two distances are equal.

![Diagram: select the centre, then keep k](../diagrams/kl-solution-1471.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Select the centre of the array] --> B[Measure every value against it]
  B --> C[Keep a min heap of the k strongest]
  C --> D[The root is the weakest value kept]
  D --> E[A stronger value replaces it]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/kth-largest-selection.md)
- [The largest sum](find-subsequence-of-length-k-with-the-largest-sum-2099.md)
- [The row that teaches the selection](../notes/07-kth-largest-element.md)
