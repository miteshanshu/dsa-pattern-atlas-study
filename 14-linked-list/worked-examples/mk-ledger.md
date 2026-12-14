[Linked List](../README.md) | [Repository root](../../README.md)

# K-way merge ledger

Every case below is run by the demo and asserted by the tests. The counts are printed by the checked implementation, not estimated.

## The lesson chains

One, four, seven and two, five, eight and three, six, nine.

- Heap route: nine polls, nine pushes, nine writes, answer one through nine.
- Divide route: twelve comparisons, fourteen writes, same answer.
- Sequential fold: thirteen comparisons, sixteen writes, same answer.

## The small cases

- A single chain of two and three: two polls, the chain itself back.
- No chains at all: nothing back, no polls.
- Two empty chains beside one of four and five: two polls, answer four and five, the empty chains contribute nothing.

## Equal values

Chains one, one and one, two.

- Answer: one, one, one, two.
- Polls: four.

The order among the three ones is the heap's, not the caller's. The divide route on the same input keeps the first chain's ones before the second chain's one, which is the difference the contract page records.

## The two practice problems

- 632 on the three official lists answers the range twenty to twenty-four, and on three copies of one, two, three answers one to one.
- 1439 on one, three, eleven and two, four, six answers seven for the fifth smallest sum, seventeen for the ninth, and three for the first.
- 1439 on one, ten, ten and one, four, five and two, three, six answers nine for the seventh smallest sum.

## Where these come from

The merge cases are printed by the demo in the lesson's package. The practice answers are the official examples, read from the saved statements rather than from memory, and the tests assert them exactly.

![Diagram: The k-way merge ledger](../diagrams/mk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1, 4, 7 and 2, 5, 8 and 3, 6, 9"]
 A --> B["Nine polls, nine writes"]
 B --> C["Divide costs twelve comparisons"]
 C --> D["Sequential costs thirteen"]
 D --> E["One through nine"]
```

</details>
