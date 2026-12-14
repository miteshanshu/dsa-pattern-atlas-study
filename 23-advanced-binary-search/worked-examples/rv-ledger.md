# The walk ledger

## The row's lesson, budget of nine

Stations one to ten, so nine gaps of one each, and nine stations to spend. The range starts at zero to nine. The count column is the number of stations the whole road needs at that width.

| Test | Low | High | Middle | Stations |
| --- | --- | --- | --- | --- |
| 1 | 0 | 9 | 4.5 | 0 |
| 2 | 0 | 4.5 | 2.25 | 0 |
| 3 | 0 | 2.25 | 1.125 | 0 |
| 4 | 0 | 1.125 | 0.5625 | 9 |
| 5 | 0 | 0.5625 | 0.28125 | 27 |
| 6 | 0.28125 | 0.5625 | 0.421875 | 18 |
| 7 | 0.421875 | 0.5625 | 0.492188 | 18 |
| 8 | 0.492188 | 0.5625 | 0.527344 | 9 |

The first four tests all fit the budget, so the passing end falls fast. The fifth needs twenty-seven stations, three per gap, which is more than the budget, so the failing end rises. The walk then alternates around one half and closes on it: at a width of one half every gap needs exactly one station, nine in all, and the budget is spent exactly.

## The row's lesson, budget of one

Two stations, zero and four, and one station to spend. The answer is two, because one station in the middle leaves two pieces of two.

| Test | Low | High | Middle | Stations |
| --- | --- | --- | --- | --- |
| 1 | 0 | 4 | 2 | 1 |
| 2 | 0 | 2 | 1 | 3 |
| 3 | 1 | 2 | 1.5 | 2 |
| 4 | 1.5 | 2 | 1.75 | 2 |
| 5 | 1.75 | 2 | 1.875 | 2 |

The first test passes and the second fails, which is the whole shape of the search in two steps. After that the failing end climbs towards two from below, because any width under two needs two stations and the budget is one.

## The service centre, first official example

Four customers at the corners of a unit square, so the best centre is the middle and the sum of distances is four. The outer range runs over x from zero to a hundred, and each candidate x is scored by narrowing y for that column.

| Step | x range | Left sum | Right sum |
| --- | --- | --- | --- |
| 1 | 0 to 100 | 129.3643 | 262.6819 |
| 2 | 0 to 66.6667 | 84.9360 | 173.8008 |
| 3 | 0 to 44.4444 | 55.3316 | 114.5534 |
| 4 | 0 to 29.6296 | 35.6185 | 75.0656 |
| 5 | 0 to 19.7531 | 22.5151 | 48.7569 |

The right sum is always the larger, so the range keeps its left part and the upper end falls. The walk closes on x equal to one, where the inner walk puts y at one as well, and the sum is four.

## Separate squares, second official example

A square of side two at the origin and a square of side one at one, one. The total area is five, so the line has to leave two and a half below it.

| Test | Range | Line | Area below |
| --- | --- | --- | --- |
| 1 | 0 to 2 | 1 | 2 |
| 2 | 1 to 2 | 1.5 | 3.5 |
| 3 | 1 to 1.5 | 1.25 | 2.75 |
| 4 | 1 to 1.25 | 1.125 | 2.375 |
| 5 | 1.125 to 1.25 | 1.1875 | 2.5625 |

The area below the line rises as the line rises, so the failing end is always the lower one and the passing end is always the upper one. The walk closes on seven sixths, which is the answer the official example gives, and the areas balance there to the last digit the page can show.

## What the four walks have in common

Each one keeps a failing end and a passing end and halves the distance between them. None of them compares a candidate with the answer, because none of them has the answer to compare with. The three that stop at a count of halvings report the passing end; the service centre walk reports the sum at the middle of the final range, which is the same end.

![Diagram: the ledger of walks](../diagrams/rv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two ends of a real range] --> B[Test the midpoint]
    B --> C{Passes?}
    C -->|no| D[Failing end rises]
    C -->|yes| E[Passing end falls]
    D --> F[Halvings left?]
    E --> F
    F -->|yes| B
    F -->|no| G[Report the passing end]
```

</details>

## Where to read next

- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Halving a width, not an index](../explanations/rv-halving.md)
- [The practice route](../problem-sets/rv-practice.md)
- [Chapter 23](../README.md)
