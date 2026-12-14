[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: change from a till, and two cities

The two ideas of this row have a free problem each: a local choice that has to respect what is left in the till, and an exchange argument that decides which half a person goes to.

## 860. Lemonade Change

Easy. Every customer pays with a five, a ten or a twenty, and each needs the right change with nothing in hand at the start. The local choice at every twenty is to hand back a ten and a five when a ten is held, because only a five can change a ten and a ten is worth nothing later.

- Take the bills 5, 5, 5, 10, 20, where every customer can be served.
- Then the bills 5, 5, 10, 10, 20, where the last customer cannot.
- Then say why the reading gives a ten and a five rather than three fives when both are possible.

## 1029. Two City Scheduling

Medium. Half the people go to each city, and the cost of the choice is the difference between the two cities. Sorting by that difference and taking the first half for the first city is what the exchange argument proves.

- Take the costs 10 and 20, 30 and 200, 400 and 50, 30 and 20, where the total is 110.
- Then the six pairs that cost 1859.
- Then say what the swap is that shows the sorted split is never worse.

## The order to try them

1. Read [the local choice](../../patterns/local-optimal-choice.md) and write the loop from memory.
2. Solve 860, then say what state the loop changes at every customer.
3. Read [the exchange argument](../../patterns/exchange-argument.md), then solve 1029.
4. Come back to [the row](../notes/01-greedy-fundamentals.md) and say which of the two problems would break if its rule were changed.

![Diagram: the practice route](../diagrams/gfd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[860 gives change from a till] --> B[1029 splits by the difference]
  B[1029 splits by the difference] --> C[Both rest on a safe local rule]
```

</details>

## Where to read next

- [Lemonade Change](../solutions/lemonade-change-860.md)
- [Two City Scheduling](../solutions/two-city-scheduling-1029.md)
- [The guides this row writes](../../patterns/local-optimal-choice.md)
