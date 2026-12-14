[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2190. Most Frequent Number Following Key In an Array

## The statement

Given an array and a key that appears in it, return the value that most often comes immediately after an occurrence of the key.

## Hints

1. Only pairs of neighbours matter, so one pass over the array is enough to count them.
2. Count how often each value follows the key, then take the value with the largest count.
3. The largest of a map of counts needs one comparison per entry, not a heap.

## The solution

```java
import java.util.HashMap;
import java.util.Map;

/** LeetCode 2190. Most Frequent Number Following Key In an Array. */
public final class Q2190 {

    private Q2190() {
    }

    /**
     * The value that most often comes straight after the key.
     *
     * <p>One pass counts how often each value follows the key, and the answer is the value with the
     * largest count. A heap is not needed for the largest of a map of counts, because one comparison
     * per entry keeps the best so far, which is the reading a later row of this chapter separates out.
     */
    public static int mostFrequent(int[] nums, int key) {
        Map<Integer, Integer> followers = new HashMap<>();
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] == key) {
                followers.merge(nums[i + 1], 1, Integer::sum);
            }
        }
        int best = -1;
        int bestCount = 0;
        for (Map.Entry<Integer, Integer> entry : followers.entrySet()) {
            if (entry.getValue() > bestCount) {
                best = entry.getKey();
                bestCount = entry.getValue();
            }
        }
        return best;
    }
}
```

## What it costs

One pass to count the followers and one pass over the map, so the work is bounded by the length of the array and the space is the number of distinct followers.

## On the official examples

- 1, 100, 200, 1, 100 with a key of one answers 100, because 100 follows the key twice and 200 follows it once.
- 2, 2, 2, 2, 3 with a key of two answers 2, because the key follows itself three times and 3 follows it once.

## Why no heap is needed

A heap answers the question when the answer has to be one of the k largest and the values keep arriving. Here the answer is the single largest count, and one comparison per entry keeps the best so far, which is cheaper than building anything. A heap would be the right reading if the question asked for the three most common followers.

![Diagram: count the followers, keep the best](../diagrams/tf-solution-2190.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the array once] --> B[Count each value that follows the key]
  B --> C[Keep the largest count seen]
  C --> D[One comparison per entry is enough]
  D --> E[Return the value with that count]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/top-k-by-frequency.md)
- [The cheapest values to remove](least-number-of-unique-integers-after-k-removals-1481.md)
- [The row that teaches the reading](../notes/09-top-k-frequent-elements.md)
