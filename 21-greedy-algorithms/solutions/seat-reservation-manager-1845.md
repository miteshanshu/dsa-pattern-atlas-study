# 1845. Seat Reservation Manager

## The statement

Manage the reservation state of n seats numbered 1 to n. A reservation returns the smallest free seat and reserves it, and a release frees a seat. All seats start free.

## Hints

1. A reservation always wants the smallest free seat, so the free seats want to be kept in order.
2. A release puts one seat back, and the next reservation may want it immediately.
3. Keep the free seats in a min-heap: a reservation is a pop and a release is a push.

## The solution

```java
    /** The seat each reservation took, in order, with minus one where the operation released a seat. */
    public static int[] simulate(int seats, String[] operations, int[] arguments) {
        PriorityQueue<Integer> free = new PriorityQueue<>();
        for (int seat = 1; seat <= seats; seat++) {
            free.add(seat);
        }
        int[] out = new int[operations.length];
        for (int at = 0; at < operations.length; at++) {
            if (operations[at].equals("reserve")) {
                out[at] = free.isEmpty() ? -1 : free.poll();
            } else {
                free.add(arguments[at]);
                out[at] = -1;
            }
        }
        return out;
    }
```

## What it costs

Building the heap costs O(n). Each reservation and each release costs O(log n), so a run of m operations costs O(n + m log n). The extra space is the heap, which holds at most n seats.

## On the official example

Five seats with the operations reserve, reserve, release 2, reserve, reserve, reserve, reserve and release 5 return 1, 2, 2, 3, 4 and 5 in that order, and the releases return nothing. The demo prints the three-seat version as `q1845 first [1, 2, -1, 2, 3] brute [1, 2, -1, 2, 3]`, where minus one marks the release.

## Why a heap and not a sorted list

A sorted list would answer the smallest free seat in constant time, but a release would cost a search and a shift. The heap makes both operations logarithmic and keeps the smallest at the top, which is the whole requirement.

A variant worth knowing: instead of holding every free seat, keep a pointer to the smallest never-used seat and a heap of released seats only. A reservation then takes the smaller of the pointer and the heap top, which uses less memory when most seats have never been used. The row's code holds every free seat because n is small in the problem's constraints and the code is easier to check against a scan.

## Where to read next

- [Practice](../problem-sets/sbc-practice.md)
- [The ledger](../worked-examples/sbc-ledger.md)
- [Select the best available candidate](../../patterns/select-best-available-candidate.md)
- [Chapter 21](../README.md)

![Diagram: seat reservation manager](../diagrams/sbc-solution-1845.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Every seat starts free]
    B[A reservation pops the smallest]
    C[A release pushes its seat back]
    D[The next reservation sees it at once]
    A --> B
    B --> C
    C --> D
```

</details>
