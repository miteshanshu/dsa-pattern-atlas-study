[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1. Greedy Fundamentals

## The problem in one line

A greedy reading takes the best-looking move at every step and never takes one back, which is exactly right when an argument shows the move is safe and exactly wrong when one does not: the coin system 1, 5, 10, 25 makes 63 in 6 coins by the largest first, and the system 1, 3, 4 makes 6 in 3 that way where 2 will do.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| the local choice loop | the coins still usable | steps times the coins |
| the search over amounts | the best count for every amount | amount times the coins |

The local choice loop walks the coins from the largest down and takes as many of each as the amount still allows, which is one pass and one decision per coin. The search fills a table of the fewest coins for every amount up to the one asked for, which is the best any reading can do and is what shows where the loop is right.

## On the lesson runs

| Case | Greedy | Best |
| --- | --- | --- |
| canonical 63 | 6 | 6 |
| canonical 30 | 2 | 2 |
| canonical 99 | 9 | 9 |
| three coin 6 | 3 | 2 |
| three coin 8 | 2 | 2 |
| two coin 6 | 2 | 2 |

| Case | Steps |
| --- | --- |
| canonical 63 | 4 |
| canonical 30 | 4 |
| canonical 99 | 4 |
| three coin 6 | 3 |
| three coin 8 | 3 |
| two coin 6 | 2 |

A step is one coin looked at by the loop, so the steps are the coins in the system and not the coins used. The row that matters is the fourth: the same rule that matches the best answer on the canonical system uses one coin too many on 1, 3 and 4, because taking the 4 first leaves 2 to be made from ones.

## The code

```java
        for (int i = order.length - 1; i >= 0; i--) {
            steps++;
            int take = left / order[i];
            used += take;
            left -= take * order[i];
        }
```

The loop never looks at the amount again after the last coin, so it cannot notice that a smaller coin would have left a better remainder. That is the shape of every greedy reading: one pass, no reconsideration, and a claim that the pass is enough.

## What it costs

The loop sorts the coins once and then looks at each coin exactly once, so its work is the coins times the logarithm of the coins for the sort and one step per coin after it. The search fills one entry per amount and looks at every coin for each, so its work is the amount times the coins. On every amount from 1 to 1000 the canonical system took 4000 steps in the loop and never disagreed with the search.

![Diagram: take the largest that fits, then the next](../diagrams/01-greedy-fundamentals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A greedy reading takes the best move now] --> B[Sort the coins from the largest down]
  B[Sort the coins from the largest down] --> C[Take as many as still fit]
  C[Take as many as still fit] --> D[Never take a move back]
  D[Never take a move back] --> E[The claim needs an argument]
```

</details>

## Where to read next

- [The local choice and where it fails](../explanations/gfd-local.md)
- [The exchange argument](../explanations/gfd-exchange.md)
- [Greedy or a search](../comparisons/gfd-forms.md)
- [The ledger of this row](../worked-examples/gfd-ledger.md)
- [Practice route](../problem-sets/gfd-practice.md)
- [The two guides this row writes](../../patterns/local-optimal-choice.md) and [the exchange argument](../../patterns/exchange-argument.md)
