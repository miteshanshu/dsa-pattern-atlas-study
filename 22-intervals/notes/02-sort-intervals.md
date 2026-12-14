# 2. Sort Intervals

## The problem in one line

An interval list becomes easy once it is sorted, and the choice of key is the whole technique: the right end answers how many fit, the left end answers what is covered.

## The two keys

Sorting on the right end answers questions about how many intervals fit. The interval that ends first leaves the most room for whatever comes after it, so keeping it can never be worse than keeping any other, and the same argument applies to what is left once it is kept. The reading walks the list in end order and keeps an interval when its start is past the last kept end.

Sorting on the left end answers questions about coverage and containment. A covering interval never starts later than the interval it covers, so one pass that carries the largest right end seen so far counts the survivors, and neighbouring pairs in start order are exactly the pairs that can touch. That is the order a merge walks in.

The two keys are the same technique read from opposite ends, and a problem usually names which one it wants by asking either how many fit or how much is covered.

## On the lesson runs

The lesson is the intervals 3 to 5, 1 to 4, 6 to 8 and 2 to 2. Sorted on the left end they are 1 to 4, 2 to 2, 3 to 5 and 6 to 8; sorted on the right end they are 2 to 2, 1 to 4, 3 to 5 and 6 to 8. The end order keeps three: 2 to 2, then 3 to 5 because it starts after 2, then 6 to 8 because it starts after 5, and 1 to 4 is dropped because it shares 3 and 4 with 3 to 5.

Intervals 1 to 2, 4 to 5 and 7 to 8 are all kept, and no neighbouring pair in start order touches. Three copies of 1 to 3 keep one, because under the closed convention they all share points. Nested intervals 1 to 10, 2 to 3 and 4 to 5 keep two, and they are the two inside intervals: 2 to 3 ends before 4 to 5 starts, so both are kept, while the containing interval would leave room for neither of them. The search over subsets agrees. No intervals keep nothing.

Two hundred random collections agree with the search over every subset.

## The code

The end order, which is the reading for how many fit:

```java
    /** How many intervals can be kept so that no two of them share a point, taking the one that ends first. */
    public static int maxDisjoint(int[][] intervals) {
        int[][] sorted = sortedByEnd(intervals);
        int kept = 0;
        boolean started = false;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (!started || interval[0] > lastEnd) {
                kept++;
                lastEnd = interval[1];
                started = true;
            }
        }
        return kept;
    }
```

## What it costs

The sort dominates, so the time is that of sorting, and the scan after it is linear. The extra space is the copy the sort is made on, since the input must not be reordered; the sorted copies the row returns are that copy.

## Where to read next

- [Why the earliest end leaves the most room](../explanations/srt-by-end.md)
- [Why the later start answers coverage](../explanations/srt-by-start.md)
- [The two keys side by side](../comparisons/srt-forms.md)
- [The ledger](../worked-examples/srt-ledger.md)
- [Practice](../problem-sets/srt-practice.md)
- [Interval sorting](../../patterns/interval-sorting.md), the guide this row reuses
- [Chapter 22](../README.md)

![Diagram: sort intervals](../diagrams/02-sort-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Ask how many fit or how much is covered] --> B[How many fit: sort on the right end]
    B --> C[Keep the one that ends first]
    C --> D[How much is covered: sort on the left end]
    D --> E[Carry the largest right end]
```

</details>
