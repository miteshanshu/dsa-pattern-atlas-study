# 1482. Minimum Number of Days to Make m Bouquets

## The statement

A garden of bloom days, a number of bouquets and a bouquet size. Each position opens on its bloom day, a bouquet is a run of that many adjacent open flowers, and a flower can be used once. Return the fewest days needed to make the bouquets asked for, or minus one when the garden is too small. The official examples are the garden one, ten, three, ten and two with three bouquets of one flower, which answers three; the same garden with three bouquets of two flowers, which answers minus one; and the garden seven, seven, seven, seven, twelve, seven and seven with two bouquets of three flowers, which answers twelve.

## Hints

At a fixed day the open flowers split the garden into runs, and a run of length r gives r / k bouquets, so one pass counts what the garden can give that day. A later day opens a superset of the flowers, so the count never falls, and the first day that gives enough is a search.

## The solution

Refuse the garden first when the bouquets times the bouquet size need more flowers than it holds, computing the product in a long. Search the days from the earliest bloom to the latest, test a middle day by counting bouquets in one pass over the runs, move down when the count reaches the bouquets asked for and up when it does not, and stop on the first day that works.

The two ends are the earliest and the latest bloom day, and the latest is always feasible once the garden is large enough, because the whole garden is then a single run.

## The code

```java
    public static int minDays(int[] bloomDay, int m, int k) {
        if (bloomDay == null || bloomDay.length == 0 || m < 1 || k < 1) {
            return -1;
        }
        if ((long) m * k > bloomDay.length) {
            return -1;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int bloom : bloomDay) {
            if (bloom < low) {
                low = bloom;
            }
            if (bloom > high) {
                high = bloom;
            }
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (bouquetsAt(bloomDay, mid, k) >= m) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
```

## What it costs

One test costs the length of the garden, and the search runs a logarithmic number of tests over the range of days, so the whole answer costs the length times the logarithm of the latest bloom day. The extra space is constant.

## Why the run count answers the exact question

The pass counts the most bouquets the open flowers can give, because a bouquet has to sit inside one run and a run of length r holds at most r / k disjoint bouquets, which packing from the left reaches. So a day passes exactly when the garden can really supply the bouquets asked for, and the first day that passes is the answer.

![Diagram: the bouquets search](../diagrams/mb-solution-1482.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The day to test] --> B[Count bouquets in the runs]
    B --> C{At least the number asked?}
    C -->|yes| D[Search earlier]
    C -->|no| E[Search later]
    D --> F[The first day that works]
    E --> F
```

</details>

## Where to read next

- [The practice route](../problem-sets/mb-practice.md)
- [1631. Path With Minimum Effort](path-with-minimum-effort-1631.md)
- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Chapter 23](../README.md)
