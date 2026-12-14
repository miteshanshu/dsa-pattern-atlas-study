# 228. Summary Ranges

## The statement

A sorted list of distinct numbers is written as its runs of consecutive values. Each run is written as "start->end", or as the value alone when the run has one member.

## Hints

1. Walk the list once and carry the end of the open run.
2. A run continues while the next value is exactly one past the carried end.
3. A run of one is written as the value alone.

## The solution

```java
    /** The runs of consecutive numbers, each written as "start->end" or as the single value when a run has one. */
    public static String[] summaryRanges(int[] nums) {
        return IntervalInsert.runLabels(nums);
    }
```

## What it costs

The time is the length of the list, because each value is visited once, and the extra space is the runs, which are at most as many as the values.

## On the official examples

The list 0, 1, 2, 4, 5, 7 answers 0->2, 4->5 and 7. The first three values step by one, so they are one run; 4 starts a new run because it is two past 2; 5 continues it; and 7 starts a run of its own. The list 0, 2, 3, 4, 6, 8, 9 answers 0, 2->4, 6 and 8->9, and the single 0 is written without an arrow because there is nothing to say.

## Why the boundary rule is the whole problem

The insert joins anything that shares a point, so a value equal to the carried end would be inside a piece. The run reading joins only values that step by one, so a repeated value would start a new run. Two lists that look alike under one rule are different under the other, which is why the row states both.

## Where to read next

- [Practice](../problem-sets/ins-practice.md)
- [The ledger](../worked-examples/ins-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)
- [Chapter 22](../README.md)

![Diagram: Summary Ranges](../diagrams/ins-solution-228.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the sorted values] --> B[Continue while one past]
    B --> C[Write the run]
```

</details>
