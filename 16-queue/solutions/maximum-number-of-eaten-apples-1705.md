[Queue](../README.md) | [Repository root](../../README.md)

# 1705. Maximum Number of Eaten Apples

## What the problem asks

A tree grows a batch of apples on each of `n` days, and each batch rots a given number of days after it grows. At most one apple is eaten a day, and eating may continue after the last growing day. The question is the most apples that can be eaten.

The official contract is at https://leetcode.com/problems/maximum-number-of-eaten-apples/ and its examples answer `7` and `5`.

## Three hints, in order

- Keep a heap of the batches still held, keyed by the day each one rots, with the apples left in the batch beside the key.
- On each day add that day's batch, drop every batch whose rot day has arrived, and eat one apple from the batch that rots soonest.
- Keep going past the last growing day until nothing is left.

## The solution

```java
    public static int eatenApples(int[] apples, int[] days) {
        if (apples == null || days == null) {
            throw new IllegalArgumentException("apples and days must not be null");
        }
        if (apples.length != days.length) {
            throw new IllegalArgumentException("every day grows and rots together");
        }
        for (int i = 0; i < apples.length; i++) {
            if (apples[i] < 0 || days[i] < 0) {
                throw new IllegalArgumentException("apples and days are zero or more");
            }
        }
        int grown = apples.length;
        int[] expiry = new int[grown + 1];
        int[] count = new int[grown + 1];
        int size = 0;
        int eaten = 0;
        int day = 0;
        while (day < grown || size > 0) {
            if (day < grown && apples[day] > 0) {
                expiry[size] = day + days[day];
                count[size] = apples[day];
                siftUp(expiry, count, size);
                size++;
            }
            while (size > 0 && expiry[0] <= day) {
                size--;
                expiry[0] = expiry[size];
                count[0] = count[size];
                siftDown(expiry, count, size, 0);
            }
            if (size > 0) {
                eaten++;
                count[0]--;
                if (count[0] == 0) {
                    size--;
                    expiry[0] = expiry[size];
                    count[0] = count[size];
                    siftDown(expiry, count, size, 0);
                }
            }
            day++;
        }
        return eaten;
    }
```

The heap is ordered by the rot day, so the batch that must be eaten first is always at the root. Dropping the rotten batches before eating is what keeps a stale batch from being counted, and eating from the soonest batch is what keeps the total as large as it can be.

## What it costs

- One day per growing day plus the days spent eating what is left, and a logarithm of the batches per day.
- Two arrays of the size of the tree, one for the rot day and one for the count, used as the heap.
- No sort, and no table of every day.

## What the tests check

- Both official examples, which answer 7 and 5.
- A tree with no apples, which answers 0, one apple that lasts a day, which answers 1, a batch that rots the day it grows, which answers 0, and an apple eaten after the last growing day, which answers 1.
- A null list, a mismatched pair and a negative count, all refused.
- The agreement with a day by day count on four hundred random trees.

![Diagram: heap by rot day, eat one, drop the rotten](../diagrams/kw-solution-1705.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heap by expiry day"]
 A --> B["Eat one a day"]
 B --> C["Drop what rotted"]
```

</details>
