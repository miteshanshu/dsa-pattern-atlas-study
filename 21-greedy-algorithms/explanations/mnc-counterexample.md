# Why 1, 3 and 4 breaks it

The system 1, 3 and 4 is the smallest one where taking the largest coin that fits is not the fewest coins, and the amount where it breaks is 6.

## The two answers

For 6 the walk takes 4 because it is the largest coin that fits, then 1 twice, which is three coins. The table finds 3 and 3, which is two. Nothing in the walk notices that the 4 was a mistake, because the walk never looks back at what it has taken.

## Why the argument fails

The exchange the walk relies on says a larger coin can always stand in for the smaller coins it replaces. Here the larger coin is 4 and the smaller are 3 and 3, so the exchange would need 4 to be at least as good as two 3s, and it is worse: 4 leaves 2 for the rest, and 2 costs two coins, while two 3s leave nothing.

The failure is a property of the system, not of the amount. The same system loses at 10 as well: the walk takes 4, 4, 1 and 1 for four coins and the table finds 4, 3 and 3 for three.

## Why it is the smallest

With coins 1 and 2 every amount is the walk's to lose and it does not lose. A system of two coins other than 1 and something can be checked by hand at every small amount. So 1, 3 and 4 is the first system with three coins where the walk is wrong, and 6 is the first amount where it shows.

![Diagram: why 1, 3 and 4 breaks the walk](../diagrams/mnc-counterexample.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Amount 6 with coins 1, 3 and 4"] --> B["The walk takes the largest coin that fits"]
 B --> C["4 is taken and 2 is left"]
 C --> D["The table finds 3 and 3"]
 D --> E["The 4 was a mistake the walk cannot see"]
```

</details>

[Editable diagram](../diagrams/mnc-counterexample.mmd).

## What the row does with it

It keeps the counterexample as a test. The suite asserts that the walk and the table disagree at 6 and at 10 on this system, so a later change that makes the walk look right there would fail rather than quietly pass.

## Where to read next

- [When the greedy walk is exact](mnc-greedy-when.md)
- [The table when greedy fails](../../patterns/dp-when-greedy-fails.md)
- [The row](../notes/12-minimum-coins.md)
