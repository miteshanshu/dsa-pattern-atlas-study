# 1109. Corporate Flight Bookings

## The statement

Bookings are given as first flight, last flight and seats. Return the seats booked on each of the n flights.

## Hints

1. Each booking covers a range of flights with one seat count.
2. Add the seats at the first flight and subtract them past the last.
3. A prefix sum turns the additions into every total.

## The solution

```java
    /** The seats booked on each of the n flights, given first, last and seats for each booking. */
    public static int[] corpFlightBookings(int[][] bookings, int n) {
        int[] totals = new int[n + 1];
        for (int[] booking : bookings) {
            totals[booking[0] - 1] += booking[2];
            totals[booking[1]] -= booking[2];
        }
        int[] out = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += totals[i];
            out[i] = running;
        }
        return out;
    }
```

## What it costs

The time is the bookings plus the flights, and the extra space is one array of flights plus one slot.

## On the official examples

The bookings 1 to 2 with 10 seats, 2 to 3 with 20 and 2 to 5 with 25 answer 10, 55, 45, 25 and 25: the first flight has only the first booking, the second has all three, and the last two have only the third. The bookings 1 to 2 with 10 and 2 to 2 with 15 answer 10 and 25, because the second booking touches only the second flight.

## Why the subtraction goes past the last flight

The booking covers its last flight, so the seats must not be removed until the flight after it. Writing the subtraction one past the last flight is what makes the prefix sum produce the right total on that last flight, and it is the same closed-boundary rule the row's overlap test uses.

## Where to read next

- [Practice](../problem-sets/ovl-practice.md)
- [The ledger](../worked-examples/ovl-ledger.md)
- [Sorted overlap detection](../../patterns/sorted-overlap-detection.md)
- [Chapter 22](../README.md)

![Diagram: Corporate Flight Bookings](../diagrams/ovl-solution-1109.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Add seats at the first flight] --> B[Subtract past the last]
    B --> C[Prefix sum the slots]
    C --> D[Every flight total]
```

</details>
