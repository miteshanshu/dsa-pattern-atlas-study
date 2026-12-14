[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2037. Minimum Number of Moves to Seat Everyone

## The statement

There are as many seats as students, each at a position on a line, and a student may move one place at a time. Return the fewest moves that put every student in a seat of their own, where positions may repeat at the start.

## Hints

1. Every student ends in exactly one seat and every seat takes exactly one student, so the question is which pairing costs least.
2. Moving a student to a seat costs the distance between them, so a pairing that crosses another can be uncrossed without paying more.
3. Sorting both lists and pairing them in order is that uncrossed pairing, and its cost is the sum of the distances.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 2037. Minimum Number of Moves to Seat Everyone. */
public final class Q2037 {

    private Q2037() {
    }

    /**
     * Returns the fewest moves that seat every student.
     *
     * @param seats where the seats are
     * @param students where the students start
     * @return the total distance every student has to move
     */
    public static int minMovesToSeat(int[] seats, int[] students) {
        int[] sortedSeats = seats.clone();
        int[] sortedStudents = students.clone();
        Arrays.sort(sortedSeats);
        Arrays.sort(sortedStudents);
        int moves = 0;
        for (int i = 0; i < sortedSeats.length; i++) {
            moves += Math.abs(sortedSeats[i] - sortedStudents[i]);
        }
        return moves;
    }
}
```

## What it costs

Two sorts cost the students times the logarithm of the students, and the pass after them is one look per pair, so the reading is the sorts. One running total is kept, and both inputs are copied before sorting.

## On the official examples

- Seats 3, 1, 5 with students 2, 7, 4: sorted they are 1, 3, 5 and 2, 4, 7, and the distances are 1, 1 and 2, which is 4.
- Seats 4, 1, 5, 9 with students 1, 3, 2, 6: sorted they are 1, 4, 5, 9 and 1, 2, 3, 6, and the distances are 0, 2, 2 and 3, which is 7.
- Seats 2, 2, 6, 6 with students 1, 3, 2, 6: sorted they are 2, 2, 6, 6 and 1, 2, 3, 6, and the distances are 1, 0, 3 and 0, which is 4.

## Why sorting both is safe

Suppose a pairing sends student `a` to seat `x` and student `b` to seat `y` with `a < b` and `x > y`, so the pairings cross. Swapping them to `a → y` and `b → x` never costs more, because on a line the sum of the two distances is the same or smaller once the pairs are ordered. Repeating the swap leaves the sorted pairing, so sorting both lists and pairing in order is the cheapest.

That is the same exchange argument the row's sequencing uses, with distance in place of slots: the order is forced by the thing being spent, and any answer that disagrees can be rewritten without paying more.

![Diagram: Sort both and pair in order](../diagrams/jseq-solution-2037.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the seats] --> B[Sort the students]
  B[Sort the students] --> C[Pair them in order]
  C[Pair them in order] --> D[Add up the distances]
```

</details>

## Where to read next

- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
- [Minimum Initial Energy to Finish Tasks](minimum-initial-energy-to-finish-tasks-1665.md)
- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
