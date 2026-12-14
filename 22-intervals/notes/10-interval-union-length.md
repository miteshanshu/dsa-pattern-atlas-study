# 10. Interval Union Length

## The problem in one line

Given intervals, how much do they cover in total? Sort on the left end, absorb every interval that starts at or before the current piece ends, and add up the lengths of the pieces that come out.

## The convention first

The row uses half-open intervals, so an interval from 1 to 3 covers 1 and 2 and a length of two. Under that convention two intervals that meet at 3 join into one piece, and the length of a piece is its end minus its start. The convention has to be stated because a closed reading would add one to every piece and would refuse to join a touching pair.

## The merge and the length

Sorting puts every interval that could join the current piece next to it, so one scan is enough: an interval that starts at or before the current end extends it, and one that starts later closes the piece and begins a new one. The length is then the sum over the pieces of end minus start.

## The pairing reading

The same length can be read without building the pieces at all: sort the starts and the ends apart and pair them by position. The chapter's first row teaches that reading, and the tests check that it agrees with the merge on two hundred random lists.

## On the lesson runs

The lesson is 1 to 3, 2 to 6, 8 to 10 and 15 to 18, which merges into 1 to 6, 8 to 10 and 15 to 18 and covers 10. A long interval 1 to 10 swallows 2 to 3 and 4 to 5 and covers 9. Intervals 1 to 3 and 3 to 5 join at 3 and cover 4. Intervals 1 to 2 and 4 to 5 stay apart and cover 2 with a gap from 2 to 4. Three copies of 2 to 4 cover 2, and an empty list covers nothing.

## The code

```java
    /** The pieces the union covers, sorted and disjoint. */
    public static List<int[]> mergeUnion(int[][] intervals) {
        List<int[]> pieces = new ArrayList<>();
        if (intervals.length == 0) {
            return pieces;
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int[] current = new int[] {sorted[0][0], sorted[0][1]};
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                pieces.add(current);
                current = new int[] {sorted[i][0], sorted[i][1]};
            }
        }
        pieces.add(current);
        return pieces;
    }
```

## What it costs

The sort dominates and the scan after it is one pass, so the time is that of sorting the list. The extra space is the sorted copy and the pieces.

## What the length does not answer

The length says how much is covered, never where the covered parts are or how many there are. The row keeps the pieces and the gaps beside it so those questions have answers too.

## Where to read next

- [Practice](../problem-sets/uni-practice.md)
- [The ledger](../worked-examples/uni-ledger.md)
- [The readings side by side](../comparisons/uni-forms.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md), the guide for the merge
- [Pairing a start with an end](../../patterns/start-end-pairing.md), the guide for the length by pairing
- [Chapter 22](../README.md)

![Diagram: Interval Union Length](../diagrams/10-interval-union-length.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Absorb what starts before the end]
    B[Absorb what starts before the end] --> C[Close the piece when a gap appears]
    C[Close the piece when a gap appears] --> D[Add up the pieces]
```

</details>
