# Ledger: one, one and two through all three forms

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The values are one, one and two. Six plain orders exist and three of them are different: one one two, one two one, and two one one. All three forms should write those three, make nine calls each, and place three values at their deepest.

![Diagram: Following the sorted form](../diagrams/unique-permutations-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1, 1, 2] sorted"] --> B["Take the first 1"]
 B --> C["Second 1 is free"]
 C --> D["Record 1 1 2"]
 D --> E["Undo, take the 2 next"]
 E --> F["Record 1 2 1"]
 F --> G["From the 2 first, one order left"]
```

</details>

## The sorted form, line by line

- The values are sorted to one, one, two, and both flags start free.
- The first pick takes the copy at position zero. The second pick may take the copy at position one, because its equal predecessor is no longer free, and the order one one two is recorded.
- Back at the second level the next pick takes the two, which gives one two one. The copy at position two is refused at the first level, because its equal predecessor is still free, so no order that starts with the second copy is built.
- The first level then takes the two, and the two copies follow in their sorted order, which gives two one one.
- The three orders are recorded once each, the flags are all free again, and the caller's array is unchanged.

Nine calls: one at the root, two at the first level, and two at each of the four branches that survive below it.

## The swap form, line by line

- The first level tries the value one and the value two. The second copy of one is skipped because the set of values already tried in that slot holds one.
- With one in front, the second level tries one then two, which gives one one two and one two one.
- With two in front, the second level has one value left to try, which gives two one one.
- Every swap is undone on the way back, and every set is thrown away when its level returns.

Nine calls again, and the same three orders in the same sequence here, because the values are already sorted and the two forms reach the branches in the same order.

## The counting form, line by line

- The counts are two for the value one and one for the value two.
- Taking a one drops its count to one, so a second one is still allowed and the order one one two follows. Undoing the second one leaves the two, which gives one two one.
- Taking the two first leaves both copies of one, which gives two one one.
- No value is ever refused by a comparison, because a value with a count of zero is simply not offered.

Nine calls, three orders, and the count of the multiset is three, which is six over two.

## The plain orders that were dropped

The six plain orders of the copies are one one two, one two one, two one one, and the same three with the two copies of one exchanged. Each pair of orders that differ only in which copy of one was used first is exactly the pair the skip, the set and the counts remove, which is why the list has three entries and not six.
