# The valley and peak walk

## The idea

The sum reading says how much is earned. The walk says when.

Slide along the prices and stop at each place the price stops falling: that is a valley, so buy there. Keep going while the price rises and stop where it stops rising: that is a peak, so sell there. Then carry on from the day after the peak.

The walk collects exactly the positive changes, because every rise between a valley and the next peak is positive and every fall between a peak and the next valley is skipped. So it earns the same total the sum reading reports.

## Why the walk is worth having

Two reasons, both practical.

First, it names the trades. The sum reading answers "how much" and nothing else; a trader asking "when do I buy" needs the days, and the walk gives them as pairs. The row's demo prints the lesson's trades as 1-2 and 3-4, which are the days it buys and sells.

Second, it is the reading that generalises. Add a fee, and the walk can compare the size of a rise against the fee before taking it. Add a cooldown, and the walk can skip a day after each sale. The sum reading has no place to put either condition.

## Plateaus

A price that does not change is neither rising nor falling, and the walk treats it as part of whatever it is doing. The tests include the series 2, 2, 5, 5, 1, 1, which earns 3: the flat stretches do not break the rise from 2 to 5, and the fall to 1 is skipped. A reading that required a strict rise at every step would need a third case for equality and would still get the same answer.

## What can go wrong

The walk has to be careful at the ends of the series. A series that ends while still rising must sell at the last day rather than wait for a peak that never comes, and a series that only falls must never buy at all. The row's implementation moves a day pointer forward inside two loops, and the tests cover a single day, an empty series, a flat series and a series that only falls.

## What the row checks

The walk is compared with the sum reading and with the search on every price series up to length five over three values, and on two hundred random series. It agrees on all of them, which is what the argument above predicts.

![Diagram: the valley and peak walk](../diagrams/stp-peaks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Slide while the price does not rise] --> B[Buy at the valley]
    B --> C[Slide while the price does not fall]
    C --> D[Sell at the peak]
    D --> E[Repeat from the next day]
```

</details>
