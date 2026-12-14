# Connect Ropes

A set of ropes has to be joined into one, two at a time, and joining two ropes costs their combined length. The joined rope goes back into the pile and can be joined again, so the total cost is every length times the number of joins it takes part in, and the question is which pairs to join.

Joining the two shortest each time is the answer. A rope joined early is paid for again in every later join it takes part in, so the ropes that should be joined early are the ones it costs least to keep paying for.

![Diagram: connect ropes](../diagrams/14-connect-ropes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ropes have to become one rope"] --> B["Joining two costs their sum"]
 B --> C["A joined rope can be joined again"]
 C --> D["Join the two shortest each time"]
 D --> E["The long ropes wait until last"]
 E --> F["The total is every length times its joins"]
```

</details>

[Editable diagram](../diagrams/14-connect-ropes.mmd).

## The reading

Put the lengths in a heap. Take the two shortest, add their sum to the total, and put the sum back. After one fewer join than there are ropes the heap holds one rope, and the total is the answer.

The lesson ropes 4, 3, 2 and 6 join 2 with 3 for 5, then 4 with 5 for 9, then 6 with 9 for 15, and the total is 29 in three joins.

## Why the two shortest

The argument is the one the previous row proves for prefix codes, read on ropes. If a longer rope is joined before a shorter one, swapping their positions in the order of joins never raises the total, because the longer rope then takes part in fewer joins. Repeating the swap leaves an order where the two shortest are joined first, and the joined rope is a rope of the smaller problem.

## A second reading

Sort the ropes once and keep the joined lengths in a second queue. Both queues are sorted, so the two shortest lengths are always at one of the two fronts, and the reading takes the smaller front each time. It gives the same total as the heap without a heap, at the cost of one sort.

The demo prints both readings on every case and they agree, and a test compares them on three hundred random sets.

## The lesson

| Ropes | Cost | Joins |
| --- | --- | --- |
| 4, 3, 2, 6 | 29 | 3 |
| 1, 2, 3 | 9 | 2 |
| 5 | 0 | 0 |
| 5, 5, 5, 5 | 40 | 3 |
| 1, 1, 1, 1, 100 | 112 | - |
| a hundred ropes | 12579 | 99 |

The long-rope case is the one to look at: the four short ropes join among themselves and the 100 is paid for once, in the last join, which is exactly what the reading is for.

## The checks

An exhaustive search tries every order of joins and returns the smallest total, and it agrees with the heap on two hundred random sets. The two readings agree on three hundred more, and the depths-style identity of the previous row becomes here the plain statement that the cost is the sum of the joins.

## What to read next

- [Why two queues work](../explanations/rop-two-queues.md)
- [Why the long ropes wait](../explanations/rop-long-last.md)
- [The three readings](../comparisons/rop-forms.md)
- [The ledger](../worked-examples/rop-ledger.md)
- [Practice](../problem-sets/rop-practice.md)
- [Huffman merging](../../patterns/huffman-merging.md), the guide for this reading
- [Chapter 21](../README.md)
