# The ledger of days

## The small garden

The demo garden is one, ten, three, ten and two, and the bouquet size is one. Walking the days from the first bloom to the last shows what the test counts and where the answer lands.

| Day | Runs | Bouquets |
| --- | --- | --- |
| 1 | 1 | 1 |
| 2 | 1,1 | 2 |
| 3 | 1,1,1 | 3 |
| 10 | 1,1,1,1,1 | 5 |

The first day that gives three bouquets is day three, so three single-flower bouquets need three days. Day two gives two and day one gives one, which is why the walk cannot stop at the first day that opens anything.

## The same garden with bouquets of two

Asking for three bouquets of two asks for six flowers out of five, so the row answers minus one without searching. That is the refusal, and it is not a day: no day of any length helps a garden that is too small.

## A garden with a gap in the middle

The third official example is seven, seven, seven, seven, twelve, seven and seven, with two bouquets of three flowers. The twelfth position blooms last and splits the garden into two runs on day seven.

| Day | Runs | Bouquets |
| --- | --- | --- |
| 7 | 4,2 | 1 |
| 12 | 7 | 2 |

On day seven the run of four holds one bouquet and the run of two holds none, so the garden gives one. On day twelve the garden is one run of seven, which holds two bouquets of three with one flower left over, so twelve is the answer.

## The grid problem

The second practice problem searches an effort rather than a day, and its ledger is a walk over limits. On the first official grid the limit of one cannot connect the top-left corner to the bottom-right, and the limit of two can, along the route one, three, five, three, five. On the second grid the limit of one already works, and on the third the limit of zero works because a route of equal heights exists.

## The numbers the demo prints

The demo prints the four day counts of the small garden, the two bouquets answers for it, and the three official answers of each practice problem. Every number in the tables above is one of them, and the ledger quotes the demo rather than counting by hand.

![Diagram: the ledger of days](../diagrams/mb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Day one: one flower] --> B[Day two: two bouquets]
    B --> C[Day three: three bouquets]
    C --> D[Three of two: minus one]
    D --> E[Two of three: day twelve]
```

</details>

## Where to read next

- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Why the run count is exact](../explanations/mb-runs.md)
- [The practice route](../problem-sets/mb-practice.md)
- [Chapter 23](../README.md)
