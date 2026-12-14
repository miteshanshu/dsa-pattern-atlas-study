# The ledger

Every line below is what the demo prints. Nothing here is worked out by hand, and a cell the demo does not print is a dash.

## The pieces

| Case | Pieces | Repair |
| --- | --- | --- |
| The lesson | 3 | 3 |
| Touching pair | 2 | 2 |
| Nested | 1 | 1 |
| Apart | 3 | 3 |
| No intervals | 0 | 0 |

The lesson is 1 to 3, 2 to 6, 8 to 10 and 15 to 18, and the demo prints the union as 1 to 6, 8 to 10 and 15 to 18. The touching collection is 1 to 2, 2 to 3 and 4 to 5: the first two meet at 2 and become one piece, and 4 starts past 3 so it stays apart. The nested collection 1 to 10, 2 to 3 and 4 to 5 is one piece, and the apart collection 1 to 2, 4 to 5 and 7 to 8 stays three.

Every row agrees with the repair reading, which joins any two intervals sharing a point until none are left.

## The covered points

| Case | Points | Marked |
| --- | --- | --- |
| The lesson | 13 | 13 |
| Touching pair | 5 | 5 |
| Nested | 10 | 10 |
| Apart | 6 | 6 |
| No intervals | 0 | 0 |

The lesson covers six points in 1 to 6, three in 8 to 10 and four in 15 to 18, which the demo prints as thirteen, and a marking of every covered point prints the same number. The nested collection covers ten points rather than the fifteen its intervals would cover if they were counted separately.

The count agrees with the marking on every case, which is what the marking reading is good for. It is not good for the number of pieces: the marking cannot tell a real gap from a step of one, so it is never used for that.

## The inserts

The demo prints the two inserts as lists. Inserting 2 to 5 into 1 to 3 and 6 to 9 prints 1 to 5 and 6 to 9. Inserting 4 to 8 into 1 to 2, 3 to 5, 6 to 7, 8 to 10 and 12 to 16 prints 1 to 2, 3 to 10 and 12 to 16.

## The depth

The demo prints the largest number of intervals sharing a point as two for the lesson and two for the nested collection. The lesson reaches two at 2 and 3, where 1 to 3 and 2 to 6 both cover. The nested collection reaches two at 2, where 1 to 10 and 2 to 3 both cover, and again at 4, where 1 to 10 and 4 to 5 both cover; it never reaches three, because 2 to 3 ends before 4 to 5 starts.

## The two hundred cases

The demo builds two hundred random collections with up to six intervals each and compares the scan with the repair reading, and the covered count with a marking. All two hundred agree.

## The practice problems

| Case | Answer |
| --- | --- |
| My Calendar I, 10 to 20, 15 to 25, 20 to 30 | true, false, true |
| My Calendar I pieces after the three | 1 |
| My Calendar II, six bookings | true, true, true, false, true, true |
| My Calendar II stretches booked twice | 3 |

Each answer is printed beside the reading it came from. The calendar takes a half-open booking, so 10 to 20 and 20 to 30 are both accepted and the merged view prints them as one piece. My Calendar II refuses the fourth booking because 5 to 15 would be the third cover of the stretch 10 to 15, and it ends with three stretches booked twice.

## What the checks add

The tests and the harness go further than the demo: every triple drawn from a small pool of six intervals, two hundred random collections in the tests, three hundred in the harness, two hundred random inserts and two hundred random calendar sequences.

![Diagram: the ledger](../diagrams/mrg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The demo prints every case] --> B[The tests check small cases]
    B --> C[The harness checks the natives]
    C --> D[Nothing is worked out by hand]
```

</details>
