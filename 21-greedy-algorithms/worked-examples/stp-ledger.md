# The ledger

Every line below is what the demo prints, run against the row's own code. Nothing here is worked out by hand.

## The lesson

| Case | Prices | Profit |
| --- | --- | --- |
| The lesson | 7, 1, 5, 3, 6, 4 | 7 |
| Flat | 3, 3, 3 | 0 |
| Falling | 5, 4, 3 | 0 |
| Rising | 1, 2, 3, 4, 5 | 4 |
| One day | 5 | 0 |
| No days | empty | 0 |

The lesson prints `lesson 7 peaks 7 brute 7 trades 1-2 3-4`, so the sum reading, the peak walk and the search agree, and the walk names two trades: buy on day 1 at 1 and sell on day 2 at 5, then buy on day 3 at 3 and sell on day 4 at 6.

`flat 0 peaks 0` and `falling 0 peaks 0` are the two cases where nothing is worth doing. A flat series has no positive change, and a falling one has only negative changes.

`rising 4 peaks 4 trades 1` is the case that shows the trade count is not the number of positive changes: four positive changes of one each are collected by a single trade, because holding through them is one trade and not four.

`one day 0 peaks 0` is the smallest series, and `no days 0 brute 0` is the empty one.

## The two hundred series

The demo builds two hundred random series of up to eight days with prices from 1 to 12, from a fixed seed, and prints `two hundred series agree 200`: the sum reading, the peak walk and the search give the same number on every one.

## The row's own problem

`q122 lesson 7 brute 7` records the statement's own example through the practice class.

## The first practice problem

| Case | Values | Answer |
| --- | --- | --- |
| First | 4, 2, 5, 3 | 7 |
| Second | 5, 6, 7, 8 | 8 |
| Third | 6, 2, 1, 2, 4, 5 | 10 |

The demo prints `q1911 first 7 brute 7`, `q1911 second 8 brute 8` and `q1911 third 10 brute 10`. The second case is the one that shows the accounting: a rising series adds its first value in full and then every step, which is 5 plus 1, 1 and 1.

## The second practice problem

| Case | Trades allowed | Prices | Answer |
| --- | --- | --- | --- |
| First | 2 | 3, 2, 6, 5, 0, 3 | 7 |
| Second | 1 | 1, 2 | 1 |
| Third | 2 | 2, 4, 1 | 2 |

The demo prints `q188 first 7 brute 7`, `q188 second 1 brute 1` and `q188 third 2 brute 2`. In these three examples the cap happens not to bind: the first series has only two rises, 3 to 6 and 0 to 3, so two trades collect both. The tests cover the case where it does bind, including a cap of zero, which earns nothing on any series.

## What the checks add

The ledger records what the demo prints. The tests and the harness record more: every price series up to length five over three values, two hundred random series, every subsequence for the alternating problem, and one hundred capped-trade cases against a search that carries the trade count.

![Diagram: the ledger](../diagrams/stp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The lesson earns seven] --> B[Flat and falling prices earn nothing]
    B --> C[One long rise is one trade]
    C --> D[A cap forces a choice between rises]
    D --> E[Two hundred series agree]
```

</details>
