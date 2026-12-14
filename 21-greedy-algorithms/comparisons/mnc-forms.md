# The three readings

The row reads one question three ways, and the point is that only two of them are answers.

## The walk

Sort the coins and take the largest that fits until the amount is gone. One loop per coin taken, no table.

## The table

Fill the fewest coins for every amount up to the target, each amount asking every coin.

| Reading | Work | Use |
| --- | --- | --- |
| the walk | a loop per coin taken | only where the system suits it |
| the table | the amount times the coins | the answer anywhere |
| exhaustive | every order of coins | the check |

The walk and the table agree on the money systems and disagree on 1, 3 and 4, which is the whole reason the row carries both.

## The exhaustive search

Try every first coin at every step and keep the smallest number of coins over every order of taking them. It is exponential and only usable on small amounts, which is what makes it a check rather than an answer.

It agrees with the table on two hundred random small cases, so the table's answer is pinned by something that does not use the table.

![Diagram: three readings of one amount](../diagrams/mnc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One amount, three readings"] --> B["The walk takes the largest coin that fits"]
 B --> C["The table fills every amount"]
 C --> D["The exhaustive search tries every order"]
 D --> E["The walk is exact only on some systems"]
```

</details>

[Editable diagram](../diagrams/mnc-forms.mmd).

## What the three do not differ in

They do not differ in the problem. All three make the same amount from the same coins, and the two that are answers agree on every system the row tests; where they differ, the difference is the teaching.

## Where to read next

- [The ledger](../worked-examples/mnc-ledger.md)
- [When the greedy walk is exact](../explanations/mnc-greedy-when.md)
- [The row](../notes/12-minimum-coins.md)
