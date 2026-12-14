# Unique Permutations

[Backtracking](../README.md) | [Repository root](../../README.md)

## The same list without the repeats

The row of the PDF is Unique Permutations and its technique is Sorting + Duplicate Skipping. The values may repeat, so the plain search that treats every copy as a different value writes the same order once for each copy. Three values with a repeat, one, one and two, have six plain orders and three different ones.

The lesson builds the three different orders three ways. The sorted form sorts the values first, so equal values sit next to each other, and refuses a copy while an equal copy before it is still free. The swap form remembers, at each level, which values it has already tried in that slot. The counting form keeps how many copies of each value are left, so a value with no copy left cannot be placed and no repeat can be built at all. All three make nine calls on one, one and two and place three values at their deepest.

![Diagram: Unique Permutations](../diagrams/08-unique-permutations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values with repeats"] --> B["Sort them first"]
 B --> C["Take a copy"]
 C --> D["Skip an equal copy before it"]
 D --> E["Place the value"] --> F
 F["Undo and try the next"] --> G
 G["Every different order once"]
```

</details>

## Why sorting first makes the skip correct

Sorting does not change which orders are possible, because the answer is a multiset of orders and not a sequence of the input. What sorting changes is that equal copies become neighbours, so one comparison between a value and the value before it is enough to recognise a repeat.

The skip rule is narrow: a copy is refused only when an equal copy sits before it and that earlier copy is still free. If the earlier copy is already placed, this copy is the first one left and must be allowed, otherwise orders that need two copies of the value would be lost. That single condition is what separates the row from a plain sorted search, which would still write one, one, two three times.

## The two other roads

The swap form needs no sorted copy. Each level builds a set of the values it has already tried in its slot, and a value that repeats one of them is skipped, because swapping it in would produce orders another branch already produced. The set is thrown away when the level returns, so nothing leaks between branches.

The counting form needs no skip rule at all. It keeps one count per different value and places a value only while its count is above zero, so a repeat is impossible by construction. One, one and two has counts of two and one, and the orders follow from the counts.

## The count

The number of different orders is n factorial divided by the factorial of each value's count. For one, one and two that is six over two, which is three. For one, one, two, two it is twenty four over four, which is six. For four different values it is twenty four, and for six values with one repeat it is three hundred and sixty. The count is computed without building any order, and the tests check that it matches the number of orders the three forms write.

## Cost

All three forms visit the same tree of distinct prefixes, so they make the same number of calls: nine for one, one and two, at a depth of three. The work per call is a loop over the values, which is short because a multiset of eight values is the most the lesson accepts. The count costs one pass over the values plus the factorials, so it answers the counting question long before a list of orders would be possible.

## What to read next

The [invariant](../explanations/unique-permutations-invariant.md) page argues why each different order appears exactly once, the [contract](../explanations/unique-permutations-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/unique-permutation-forms.md) page puts the three forms and the count side by side. The [ledger](../worked-examples/unique-permutations-ledger.md) follows one, one and two through all three forms line by line.
