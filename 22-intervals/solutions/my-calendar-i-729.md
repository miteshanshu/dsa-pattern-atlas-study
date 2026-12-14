# 729. My Calendar I

## The statement

Bookings arrive one at a time as a half-open stretch from start to end. A booking is accepted when it overlaps nothing already booked, and refused otherwise. Return whether each booking was taken.

## Hints

1. Keep the stretches that are taken, sorted on the left end.
2. A new booking is refused exactly when it overlaps one of them.
3. The stretch is half-open, so a booking that starts when another ends is accepted.

## The solution

```java
    /** Books the half-open stretch when it overlaps nothing booked, and returns whether it was taken. */
    public boolean book(int start, int end) {
        for (int[] piece : booked) {
            if (start < piece[1] && piece[0] < end) {
                return false;
            }
        }
        booked.add(new int[] {start, end});
        booked.sort((one, other) -> Integer.compare(one[0], other[0]));
        return true;
    }
```

## What it costs

Each booking compares with every stretch already taken, so one booking costs the number of stretches and the whole sequence costs the square of the count. The list stays sorted, so a search would bring a booking down to the logarithm, which is the natural next step and is not needed here.

## On the official examples

The three bookings 10 to 20, 15 to 25 and 20 to 30 answer true, false and true. The second is refused because 15 is inside 10 to 20. The third is accepted because 20 is the end of the first booking and the stretch is half-open, so the two share no point. The merged view of the taken stretches prints one piece, 10 to 30.

## Why the boundary is the whole problem

A closed reading of the same three bookings would refuse the third, because 20 would be shared. The row's merge uses closed intervals and the calendars use half-open ones, and the two differ only on the point where one stretch ends and the next begins, which is the case the tests state explicitly.

## Where to read next

- [Practice](../problem-sets/mrg-practice.md)
- [The ledger](../worked-examples/mrg-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)
- [Chapter 22](../README.md)

![Diagram: My Calendar I](../diagrams/mrg-solution-729.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Compare with each taken stretch] --> B[Refuse any overlap]
    B --> C[Otherwise take it]
    C --> D[Merge the taken stretches]
```

</details>
