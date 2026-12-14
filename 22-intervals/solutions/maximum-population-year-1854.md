# 1854. Maximum Population Year

## The statement

Birth and death years are given for a set of people. Return the earliest year with the largest population, where a person is counted from their birth year up to but not including their death year.

## Hints

1. A person is alive from their birth year to the year before their death, so each person is a half-open interval.
2. The answer is the slot covered by the most intervals.
3. The earliest year wins a tie, so take the first maximum.

## The solution

```java
    /** The earliest year with the largest population, given birth and death years. */
    public static int maximumPopulationYear(int[][] logs) {
        int[][] alive = new int[logs.length][];
        for (int i = 0; i < logs.length; i++) {
            alive[i] = new int[] {logs[i][0], logs[i][1] - 1};
        }
        int[] totals = OverlapDetection.slotTotals(alive, 1950, 2049);
        int bestYear = 1950;
        for (int i = 1; i < totals.length; i++) {
            if (totals[i] > totals[bestYear - 1950]) {
                bestYear = 1950 + i;
            }
        }
        return bestYear;
    }
```

## What it costs

The slot totals cost one pass over the people plus one pass over the years, and the scan for the maximum is another pass over the years, which is a fixed hundred.

## On the official examples

The spans 1993 to 1999 and 2000 to 2010 answer 1993, because the first span is the only one alive then and 1993 is earlier than 2000. The spans 1950 to 1961 and 1960 to 1971 answer 1960, because that is the first year both are alive.

## Why the death year is dropped

A person who dies in 1999 is not alive in 1999, so the interval of their life ends in 1998. Counting the death year would make a year look busier than it is and would answer a different question. The row's tests state it with a pair of spans that would overlap if the death years were counted and do not once they are dropped.

## Where to read next

- [Practice](../problem-sets/ovl-practice.md)
- [The ledger](../worked-examples/ovl-ledger.md)
- [Sorted overlap detection](../../patterns/sorted-overlap-detection.md)
- [Chapter 22](../README.md)

![Diagram: Maximum Population Year](../diagrams/ovl-solution-1854.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Each person is a span] --> B[Drop the death year]
    B --> C[Slot totals over the years]
    C --> D[First maximum wins]
```

</details>
