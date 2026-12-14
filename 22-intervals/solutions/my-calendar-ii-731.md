# 731. My Calendar II

## The statement

Bookings arrive one at a time as a half-open stretch. A booking is accepted unless some point would end up covered three times, so a double booking is allowed and a triple one is not. Return whether each booking was taken.

## Hints

1. Keep the stretches booked once and the stretches booked twice.
2. A new booking is refused when it overlaps a stretch booked twice.
3. Every stretch it overlaps in the single list becomes a stretch booked twice.

## The solution

```java
    /** Books the half-open stretch when no point would be covered three times, and returns whether it was taken. */
    public boolean book(int start, int end) {
        for (int[] piece : twice) {
            if (start < piece[1] && piece[0] < end) {
                return false;
            }
        }
        for (int[] piece : once) {
            if (start < piece[1] && piece[0] < end) {
                twice.add(new int[] {Math.max(start, piece[0]), Math.min(end, piece[1])});
            }
        }
        once.add(new int[] {start, end});
        return true;
    }
```

## What it costs

Each booking walks both lists, so one booking costs the number of stretches and the whole sequence costs the square of the count. The twice-booked list is the part of the calendar that is two deep, and the intersections it is built from are the same merge read as a depth.

## On the official examples

The six bookings 10 to 20, 50 to 60, 10 to 40, 5 to 15, 5 to 10 and 25 to 55 answer true, true, true, false, true and true. The fourth is refused because 10 to 15 would be covered by 10 to 20, by 10 to 40 and by itself. The fifth is accepted because 5 to 10 only touches the double-booked stretch 10 to 20 at its end, and the stretch is half-open. The sequence ends with three stretches booked twice.

## Why two lists are enough

The refused booking is exactly the one that overlaps a stretch already covered twice, because that overlap is the only place a third cover could appear. Everything else the new booking touches is covered at most once, so each of those overlaps is a stretch that becomes covered twice, which is the intersection of the new booking with the single list.

## Where to read next

- [Practice](../problem-sets/mrg-practice.md)
- [The ledger](../worked-examples/mrg-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)
- [Chapter 22](../README.md)

![Diagram: My Calendar II](../diagrams/mrg-solution-731.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Refuse what overlaps a double] --> B[Add overlaps with singles]
    B --> C[Keep the double list]
```

</details>
