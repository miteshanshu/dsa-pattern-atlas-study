[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1636. Sort Array by Increasing Frequency

## The statement

Given an array of integers, sort it by how often each value appears, rarest first, and put the larger value first when two values appear equally often.

## Hints

1. The counts are known before any ordering starts, so only the distinct values need ordering.
2. The distinct values fit in a heap, and one pass of extraction sorts them in place.
3. Extracting to the end leaves the values that rank lowest at the front, so the heap ranks a frequent value as larger.

## The solution

```java
/** LeetCode 1636. Sort Array by Increasing Frequency. */
public final class Q1636 {

    private Q1636() {
    }

    /**
     * The values ordered by how often they appear, rarest first, and the larger value first when
     * two values appear equally often.
     *
     * <p>Only the distinct values need ordering, so they are collected once and sorted in place by
     * building a max heap over them and extracting it. Extracting the top to the end leaves the
     * values that rank lowest at the front, so the heap ranks a value as larger when it appears more
     * often, or equally often and has the smaller value: the frequent and the small values are taken
     * off first and end up at the back, and the array finishes rarest first with the larger value
     * ahead on a tie. Each value is then repeated as many times as it was counted.</p>
     */
    public static int[] frequencySort(int[] nums) {
        int[] counts = new int[201];
        for (int value : nums) {
            counts[value + 100]++;
        }
        int distinct = 0;
        for (int count : counts) {
            if (count > 0) {
                distinct++;
            }
        }
        int[] values = new int[distinct];
        int at = 0;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                values[at++] = i - 100;
            }
        }
        for (int i = values.length / 2 - 1; i >= 0; i--) {
            siftDown(values, i, values.length, counts);
        }
        for (int end = values.length - 1; end > 0; end--) {
            int held = values[0];
            values[0] = values[end];
            values[end] = held;
            siftDown(values, 0, end, counts);
        }
        int[] answer = new int[nums.length];
        int out = 0;
        for (int value : values) {
            for (int repeat = counts[value + 100]; repeat > 0; repeat--) {
                answer[out++] = value;
            }
        }
        return answer;
    }

    private static void siftDown(int[] values, int index, int size, int[] counts) {
        int i = index;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && ranksAbove(values[left], values[largest], counts)) {
                largest = left;
            }
            if (right < size && ranksAbove(values[right], values[largest], counts)) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            int held = values[i];
            values[i] = values[largest];
            values[largest] = held;
            i = largest;
        }
    }

    private static boolean ranksAbove(int first, int second, int[] counts) {
        int firstCount = counts[first + 100];
        int secondCount = counts[second + 100];
        if (firstCount != secondCount) {
            return firstCount > secondCount;
        }
        return first < second;
    }
}
```

## What it costs

One pass to count, one pass to collect the distinct values, one build and one extraction. The counts live in an array of two hundred and one places because the values run from minus a hundred to a hundred, so the work is bounded by the count of values.

## On the official examples

- 1, 1, 2, 2, 2, 3 gives 3, 1, 1, 2, 2, 2, because the single 3 is the rarest value.
- 2, 3, 1, 3, 2 gives 1, 3, 3, 2, 2, because 1 appears once and the two equal counts put the larger value first.
- Minus one, one, minus six, four, five, minus six, one, four, one gives 5, -1, 4, 4, -6, -6, 1, 1, 1.

## Why the heap ranks it that way

Extraction takes the largest value of the heap and puts it at the back of the array. The answer wants the rarest value at the front, so the rarest has to be the smallest in the heap, which means a value ranks above another when it appears more often. On an equal count the larger value has to come first in the answer, so it has to sit later in the heap, which means the smaller value ranks above.

![Diagram: the counts become a heap](../diagrams/hs-solution-1636.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[Collect the distinct values]
  B --> C[Build a heap that ranks frequent values as larger]
  C --> D[Extract to the end until one value is left]
  D --> E[Write each value back out as often as it was counted]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/heap-sort.md)
- [The words by count](top-k-frequent-words-692.md)
- [The row that teaches the sort](../notes/06-heap-sort.md)
