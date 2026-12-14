# Practice

The row's own problem is 455 Assign Cookies, which the row teaches through its own class and demo. The practice below is the same reading on two other shapes: one where the pair is chosen from both ends, and one where the pairing itself is the answer.

## 881 Boats to Save People

Each boat carries at most two people and at most the limit in weight, and the question is the fewest boats that carry everybody.

1. Sort the weights.
2. The heaviest person left must travel in some boat, so look at the lightest person left.
3. If the two fit together, they share a boat; if not, the heaviest travels alone.

The reading is the row's own decision seen from the other end: the heaviest person is the hardest to place, so the lightest is the best partner to try, and a partner who cannot share with the heaviest cannot share with anybody still waiting.

[Hints and the solution](../solutions/boats-to-save-people-881.md).

## 561 Array Partition

Every value ends up in a pair and each pair contributes its smaller member. The question is the largest total of those minimums.

1. Sort the values.
2. Pair neighbours, smallest with second smallest.
3. The answer is the sum of the even positions.

The reading is the row's spend-the-smallest rule in its purest form: the smallest value is a minimum whatever it is paired with, so pairing it with the next smallest gives up as little as possible and leaves the larger values to be minimums themselves.

[Hints and the solution](../solutions/array-partition-561.md).

## What the two add

881 puts the pointers at opposite ends and asks which pair to form; 561 pairs neighbours and asks which member to give up. Both are sorting first and then one pass, which is the row's technique, and both are checked against an exhaustive search on small rows rather than against a second copy of the reading.

![Diagram: the practice route](../diagrams/asg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorting first, then one pass"] --> B["881 pairs the heaviest with the lightest"]
 B --> C["561 pairs neighbours after the sort"]
 C --> D["Both checked against a search"]
```

</details>

[Editable diagram](../diagrams/asg-practice.mmd).

## Where to read next

- [The row](../notes/11-assign-cookies.md)
- [The ledger](../worked-examples/asg-ledger.md)
- [Sorted pair search](../../patterns/fixed-anchor-pair-search.md)
