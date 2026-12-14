[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger of the five by five board

## The board

Five squares each way, and the knight starts in the top left corner:

```text
1  .  .  .  .
.  .  .  .  .
.  .  .  .  .
.  .  .  .  .
.  .  .  .  .
```

![Diagram: Ledger of the board](../diagrams/knight-tour-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Knight in the corner"] --> B["Count the onward moves"]
 B --> C["Step to the smallest count"]
 C --> D["Twenty five squares filled"]
 D --> E["Twenty five calls, no undo"]
```

</details>

## The ordered walk, call by call

- Call one places the knight on the corner and fills the square with one. From there only two of the eight moves stay on the board, and the ordering puts the one with the fewest onward moves first.
- Call two fills the second square, and the count of onward moves is recomputed from there. Every call after this does the same thing: count, order, step.
- Calls three to twenty four fill the remaining squares one at a time. No call finds all eight moves blocked, so no square is ever emptied.
- Call twenty five finds every square filled and returns, which is the call that records the tour.

The tour it records is one, twenty two, eleven, sixteen, seven on the first row, twelve, seventeen, eight, twenty one, ten on the second, twenty five, two, twenty three, six, fifteen on the third, eighteen, thirteen, four, nine, twenty on the fourth, and three, twenty four, nineteen, fourteen, five on the fifth. The validator accepts it.

## The counters of this run

Twenty five calls, twenty four placements, no undo, at a depth of twenty five squares. The twenty four placements are the twenty four steps of the tour, and the missing twenty fifth placement is the start, which the walk fills before the first call.

## The plain walk on the same board

The plain walk answers the same question on the same board with eight thousand eight hundred and forty calls, eight thousand eight hundred and thirty nine placements and eight thousand eight hundred and fifteen undos. The gap is the whole lesson: the tree is the same, the answer is the same, and the work is three hundred and fifty times larger.

## The four by four board

The four by four board has no tour from the corner. The walk spends two thousand two hundred and twenty three calls, makes two thousand two hundred and twenty two placements, takes every one of them back, and never gets deeper than fifteen squares. The ordered walk gives exactly the same numbers, because there is no answer for an order to find sooner.

## What the ledger shows

The counters separate the two costs. A placement is a square the walk filled, and an undo is a square it had to empty again. A run with no undo is a run that guessed right at every square, and a run whose undos nearly equal its placements is a run that spent its time discovering, at the last square, that an early choice was wrong.
