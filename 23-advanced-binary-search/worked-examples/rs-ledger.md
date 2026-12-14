# The ledger of halves

Every walk below is the one the code takes, with the interval written as the indices still under consideration.

## A distinct rotation, present target

The array is four, five, six, seven, zero, one, two and the target is zero.

| Test | Interval | Midpoint | Next |
| --- | --- | --- | --- |
| 1 | 0 to 6 | 3 | 4 to 6 |
| 2 | 4 to 6 | 5 | 4 to 4 |
| 3 | 4 to 4 | 4 | found |

The first test reads seven, sees the left half sorted from four to seven, and keeps the right half because zero is outside that range. The second reads one, sees the left half sorted from zero to one, and keeps it because zero is inside. The third reads zero and answers that it is present, in three tests.

## The same array, absent target

The target is three.

| Test | Interval | Midpoint | Next |
| --- | --- | --- | --- |
| 1 | 0 to 6 | 3 | 4 to 6 |
| 2 | 4 to 6 | 5 | 6 to 6 |
| 3 | 6 to 6 | 6 | empty |

The first two tests discard the left halves for the same reason as before, and the third reads two with a sorted left half from two to two, which does not hold three. The interval empties and the answer is that three is not there.

## A rotation hidden by repeats

The array is one, three, one, one, one and the target is three. The first test finds all three compared values equal.

| Test | Interval | Midpoint | Next |
| --- | --- | --- | --- |
| 1 | 0 to 4 | 2 | 1 to 3 |
| 2 | 1 to 3 | 2 | 1 to 1 |
| 3 | 1 to 1 | 1 | found |

The first test finds the left end, the midpoint and the right end all holding one, so neither half is known sorted and it trims one value from each end. The second reads one with the left end at three, so the right half from index two to three is the sorted one, and three is outside its range, which leaves index one. The third reads three and answers. On an array of one value repeated the trims are the whole search and the cost is the length.

## The first and last position

The array is five, seven, seven, eight, eight, ten and the target is eight. The first boundary search keeps the earliest match.

| Test | Interval | Midpoint | Next |
| --- | --- | --- | --- |
| 1 | 0 to 5 | 2 | 3 to 5 |
| 2 | 3 to 5 | 4 | 3 to 3 |
| 3 | 3 to 3 | 3 | first is 3 |

The first boundary search reads seven, moves right, then reads eight at index four and keeps going left to look for an earlier match, then reads eight at index three and records it as the first. The last boundary search runs the same way and keeps the latest match, which is index four, so the answer is three to four. With the target six both searches find nothing and the answer is minus one twice.

## The unpaired value

The array is one, one, two, three, three, four, four, eight, eight. The midpoint is kept on an even position and compared with the next value.

| Test | Interval | Midpoint | Next |
| --- | --- | --- | --- |
| 1 | 0 to 8 | 4 | 0 to 4 |
| 2 | 0 to 4 | 2 | 0 to 2 |
| 3 | 0 to 2 | 0 | 2 to 2 |

The first test reads three and four at indices four and five, a broken pair, so the single value is at the midpoint or to its left. The second reads two and three, broken again. The third reads one and one at indices zero and one, a whole pair, so the single value is to the right, and the interval closes on index two. The answer is two.

![Diagram: the ledger of halves](../diagrams/rs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[4 5 6 7 0 1 2, target 0] --> B[Midpoint is 7]
    B --> C[Left half sorted]
    C --> D[0 is not inside it]
    D --> E[Keep the right half]
    E --> F[Found at index 4]
```

</details>

## Where to read next

- [The row itself](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [Which half is sorted](../explanations/rs-halves.md)
- [The practice route](../problem-sets/rs-practice.md)
- [Chapter 23](../README.md)
