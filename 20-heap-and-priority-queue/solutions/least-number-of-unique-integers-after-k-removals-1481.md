[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1481. Least Number of Unique Integers after K Removals

## The statement

Given an array and a budget k, remove exactly k elements and leave as few distinct values as possible.

## Hints

1. Removing a value costs one removal per copy of it, so the cheapest value to remove is the one with the fewest copies.
2. Only the counts matter, so count the values first.
3. A count is a small whole number, so an array of buckets indexed by count puts the values in order without a sort.

## The solution

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** LeetCode 1481. Least Number of Unique Integers after K Removals. */
public final class Q1481 {

    private Q1481() {
    }

    /**
     * The fewest distinct values that can be left after removing exactly k elements.
     *
     * <p>Removing a value costs one removal per copy of it, so the cheapest values to remove are the
     * ones with the fewest copies. Counting the values and placing each count in the bucket of its
     * own size puts those values in order without sorting anything: the buckets are then read from
     * the smallest count up, whole values are removed while the budget allows, and the count of
     * values left is the answer.</p>
     */
    public static int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.merge(value, 1, Integer::sum);
        }
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= arr.length; i++) {
            buckets.add(new ArrayList<>());
        }
        for (int count : counts.values()) {
            buckets.get(count).add(count);
        }
        int remaining = counts.size();
        int budget = k;
        for (int frequency = 1; frequency < buckets.size() && budget > 0; frequency++) {
            for (int ignored : buckets.get(frequency)) {
                if (budget < frequency) {
                    return remaining;
                }
                budget -= frequency;
                remaining--;
            }
        }
        return remaining;
    }
}
```

## What it costs

One pass to count, one pass to place the counts in buckets, and one walk up the buckets until the budget runs out, so the work is bounded by the length of the array.

## On the official examples

- 5, 5, 4 with a budget of one answers 1, because removing the single 4 costs one removal and leaves the two 5s.
- 4, 3, 1, 1, 3, 3, 2 with a budget of three answers 2, because the cheapest values cost one and two removals.

## Why the walk stops at a value it cannot afford

A value is removed whole or not at all, because leaving part of a value in the array does not reduce the count of distinct values. The walk therefore stops at the first count the budget cannot cover, and every value after it stays.

![Diagram: remove the cheapest counts first](../diagrams/tf-solution-1481.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[Place each count in the bucket of its size]
  B --> C[Walk the buckets from the smallest count]
  C --> D[Remove a whole value while the budget covers it]
  D --> E[Stop at the first value the budget cannot cover]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/top-k-by-frequency.md)
- [The follower of a key](most-frequent-number-following-key-in-an-array-2190.md)
- [The row that teaches the reading](../notes/09-top-k-frequent-elements.md)
