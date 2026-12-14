# Minimum Coins

Making an amount with the fewest coins is the chapter's clearest case of a greedy reading that is sometimes exact and sometimes not. Taking the largest coin that fits answers 63 with 1, 5, 10 and 25 in six coins, and no combination beats six. On 1, 3 and 4 it answers 6 with three coins while 3 and 3 needs two.

So the row keeps two readings and says which one is the answer. The greedy walk is offered as an answer only where the system suits it, and the table of fewest coins per amount is the answer everywhere else.

![Diagram: minimum coins](../diagrams/12-minimum-coins.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Make an amount with the fewest coins"] --> B["Take the largest coin that fits"]
 B --> C["Exact on the money systems"]
 C --> D["Wrong on 1, 3 and 4 for 6"]
 D --> E["Fill a table of fewest coins"]
 E --> F["Every amount asks every coin"]
```

</details>

[Editable diagram](../diagrams/12-minimum-coins.mmd).

## The greedy walk

Sort the coins and take the largest that fits, again and again, until the amount is gone or nothing fits. It is one loop per coin taken and it needs no table.

It is right when the system has the property that a largest-coin-first choice is never wasteful, which the money systems 1, 5, 10 and 25 and 1, 2, 5, 10 and 20 have. The row tests that property on the second system with a thousand random amounts, and every one of them agrees with the table.

## The table

Fill a table of the fewest coins for every amount from one to the target, and for each amount try every coin: the answer is one more than the fewest coins for what is left. The table is right on any system, and it costs the amount times the number of coins.

On 1, 5, 10 and 25 for 63 that is 252 coin tries, and it finds six, the same as the walk. On 1, 3 and 4 for 6 it is 18 tries and it finds two, which the walk misses.

## The lesson

| Amount | Greedy | Fewest |
| --- | --- | --- |
| 63 on 1, 5, 10, 25 | 6 | 6 |
| 6 on 1, 3, 4 | 3 | 2 |
| 10 on 1, 3, 4 | 4 | 3 |
| 3 on 5 | none | none |

The first row is why people trust the walk. The second and third are why the row does not: the same system loses twice, and losing twice is what makes it a counterexample rather than an accident.

## The counterexample in words

For 6 with 1, 3 and 4 the walk takes 4 first because it is the largest coin that fits, and the two left needs two coins. The table finds 3 and 3. The exchange argument the greedy walk needs is that spending a coin early never costs a coin later, and here it does: the 4 uses up room that two 3s would have shared.

## What the table costs

The table is not free: on a target of a thousand it fills a thousand entries and tries every coin in each, which is the work the row prints as steps. That is why the chapter keeps both readings rather than only the table, and why the walk is offered only where the system has been shown to suit it.

## What to read next

- [When the greedy walk is exact](../explanations/mnc-greedy-when.md)
- [Why 1, 3 and 4 breaks it](../explanations/mnc-counterexample.md)
- [The three readings](../comparisons/mnc-forms.md)
- [The ledger](../worked-examples/mnc-ledger.md)
- [Practice](../problem-sets/mnc-practice.md)
- [Greedy on suitable denomination systems](../../patterns/greedy-denomination-systems.md)
- [The table when greedy fails](../../patterns/dp-when-greedy-fails.md)
- [Chapter 21](../README.md)
