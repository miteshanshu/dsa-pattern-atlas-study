# The ledger

Every line below is what the demo prints, run against the row's own code. Nothing here is worked out by hand.

## The lesson

| Case | Balloons | Arrows |
| --- | --- | --- |
| The lesson | 10-16, 2-8, 1-6, 7-12 | 2 |
| Touching | 1-2, 2-3, 3-4 | 2 |
| Nested | 1-10, 2-3, 4-5 | 2 |
| Apart | 1-2, 3-4, 5-6 | 3 |
| One balloon | 7-9 | 1 |
| Three copies | 2-5 three times | 1 |

The lesson prints `lesson 2 chain 2 brute 2 shots [6, 12]`, so the scan, the chain table and the search agree, and the two shots are 6 and 12. Sorted by end the balloons are 1-6, 2-8, 7-12 and 10-16, so the first shot at 6 bursts the first two and the second at 12 bursts the rest.

`touching 2 chain 2` shows that touching counts as sharing a point: a shot at 2 bursts both 1-2 and 2-3.

`nested 2 chain 2` shows that a wide balloon does not help: no point lies in both 2-3 and 4-5, so those two need separate shots even though each sits inside 1-10.

`apart 3 chain 3` is the case where every balloon needs its own arrow.

`one balloon 1 shots [9]` is the smallest case, and the shot lands at the balloon's own right end.

`three copies 1 chain 1` shows three identical balloons sharing one arrow.

## The two hundred sets

The demo builds two hundred random sets of up to five balloons, each with a start below nine and a width below four, from a fixed seed, and prints `two hundred sets agree 200`: the scan, the chain table and the search give the same number on every one.

## The row's own problem

`q452 lesson 2 brute 2` records the statement's own example through the practice class, which is the class chapter 21's interval row already used.

## The first practice problem

| Case | Events | Answer |
| --- | --- | --- |
| First | 1-3 worth 2, 4-5 worth 2, 2-4 worth 3 | 4 |
| Second | 1-3 worth 2, 4-5 worth 2, 1-5 worth 5 | 5 |
| Third | 1-5 worth 3, three times | 3 |

The demo prints `q2054 first 4 brute 4`, `q2054 second 5 brute 5` and `q2054 third 3 brute 3`. The first takes 1-3 and 4-5, the second takes the single wide event because it is worth more than any pair, and the third takes one of the three copies because they all overlap.

## The second practice problem

| Case | Garden | Taps |
| --- | --- | --- |
| First | n = 5, ranges 3 4 1 1 0 0 | 1 |
| Second | n = 3, ranges all zero | none |
| Third | n = 7, ranges 1 2 1 0 2 1 0 1 | 3 |

The demo prints `q1326 first 1 brute 1`, `q1326 second -1 brute -1` and `q1326 third 3 brute 3`. The second is the case where the garden cannot be watered at all: taps that reach only their own point leave gaps, so the answer is minus one and the search agrees.

## What the checks add

The ledger records what the demo prints. The tests and the harness record more: every set of one, two and three intervals with endpoints from 0 to 4, two hundred random balloon sets, two hundred random event lists, and every garden up to n = 4 with ranges up to 2.

![Diagram: the ledger](../diagrams/mna-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The lesson takes two shots] --> B[Touching balloons share a point]
    B --> C[A nested balloon changes nothing]
    C --> D[Balloons apart need one each]
    D --> E[Two hundred sets agree]
```

</details>
