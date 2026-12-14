# 2446. Determine if Two Events Have Conflict

## The statement

Two arrays of strings represent two inclusive events on the same day, each as a start time and an end time in HH:MM form. A conflict happens when the two events have some non-empty intersection. Return true if there is a conflict.

## Hints

1. The times are strings, so turn each into minutes since midnight first.
2. Each event is then a closed interval of minutes.
3. Two closed intervals share a moment exactly when the later start is not past the earlier end.

## The solution

```java
    /** Whether the two events share at least one moment. */
    public static boolean haveConflict(String[] event1, String[] event2) {
        int startOne = minutes(event1[0]);
        int endOne = minutes(event1[1]);
        int startTwo = minutes(event2[0]);
        int endTwo = minutes(event2[1]);
        return Math.max(startOne, startTwo) <= Math.min(endOne, endTwo);
    }
```

## What it costs

Four conversions and one comparison, so the time and the extra space are constant. The brute reading walks the minutes of the first event, which is bounded by the day and only used as a check.

## On the official examples

- 01:15 to 02:00 against 02:00 to 03:00 conflicts, at exactly 02:00.
- 01:00 to 02:00 against 01:20 to 03:00 conflicts, because the second starts inside the first.
- 10:00 to 11:00 against 14:00 to 15:00 does not conflict.

The demo prints these as `q2446 first true brute true`, `q2446 second true brute true` and `q2446 third false brute false`, and prints the minutes for 09:45 as 585.

## Why the first example is the interesting one

The two events meet at a single instant, 02:00, and the question is whether that counts. The problem says the events are inclusive, so 02:00 belongs to both and the answer is true. A strict comparison would answer false, and that is the same boundary mistake the row's own overlap test guards against.

## Where to read next

- [Practice](../problem-sets/sep-practice.md)
- [The ledger](../worked-examples/sep-ledger.md)
- [Pairing a start with an end](../../patterns/start-end-pairing.md)
- [Chapter 22](../README.md)

![Diagram: determine if two events have conflict](../diagrams/sep-solution-2446.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read each time as HH:MM] --> B[Turn it into minutes]
    B --> C[Each event is a closed interval]
    C --> D[Compare the later start with the earlier end]
```

</details>
