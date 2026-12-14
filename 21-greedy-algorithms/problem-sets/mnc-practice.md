# Practice

The row's own problem is Minimum Coins, which the row teaches through its own class and demo. The practice below is the same pair of ideas on two problems where the reading that works is easy to name.

## 1217 Minimum Cost to Move Chips to The Same Position

Moving a chip by two costs nothing and moving it by one costs one, and the question is the least cost to gather every chip on one position.

1. Notice that only the parity of the distance ever costs anything.
2. Count the chips on each parity.
3. The answer is the smaller count, because the other parity has to move one step each.

This is the row's greedy reading in its happiest form: the local choice is free to be right, because a move of two changes nothing but the position.

[Hints and the solution](../solutions/minimum-cost-to-move-chips-to-the-same-position-1217.md).

## 2944 Minimum Number of Coins for Fruits

Buying a fruit also gives the next ones free, up to the reach of its index, and the question is the least coins to have every fruit.

1. Buying the fruit at index j covers everything after it up to index 2j + 1.
2. Keep the least cost to have every fruit up to each index.
3. Each index either buys itself on top of the row before it or is covered by an earlier purchase.

This is the row's other half: the cheap reading is a table rather than a coin rule, and the table is what makes the free reach usable.

[Hints and the solution](../solutions/minimum-number-of-coins-for-fruits-2944.md).

## What the two add

1217 is a greedy reading that is exact and easy to see; 2944 is a case where the answer is a table. Together they are the row's claim in practice: the reading depends on the problem, and the row names which one it is using before it uses it.

![Diagram: the practice route](../diagrams/mnc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two problems, two readings"] --> B["1217 counts the parities"]
 B --> C["2944 keeps a cost per index"]
 C --> D["Both checked against a search"]
```

</details>

[Editable diagram](../diagrams/mnc-practice.mmd).

## Where to read next

- [The row](../notes/12-minimum-coins.md)
- [The ledger](../worked-examples/mnc-ledger.md)
- [Greedy on suitable denomination systems](../../patterns/greedy-denomination-systems.md)
