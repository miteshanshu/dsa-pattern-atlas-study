# Sort and skip, swap and seen, counts, and the plain oracle

[Backtracking](../README.md) | [Repository root](../../README.md)

## Four ways to reach one list

The row publishes one technique, Sorting + Duplicate Skipping, and the lesson carries three forms plus an oracle that has no skip rule at all. Putting them side by side shows what the skip is doing and what it costs.

- The sorted form sorts the values and refuses a copy while an equal copy before it is still free. Memory is the sorted array, one flag per value and the order being built.
- The swap form keeps one array, and at each level it builds a set of the values it has already tried in that slot. Memory is the array, one set per open level and the recursion.
- The counting form keeps one count per different value and places a value only while its count is above zero. Memory is the counts, the distinct values and the order.
- The plain oracle writes every order of the copies as if they were all different and then keeps the distinct ones in a sorted set. It is the slow reference, not a solution.

![Diagram: Four roads to one list](../diagrams/unique-permutation-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values with repeats"] --> B["Sort and skip"]
 B --> C["Swap and seen set"]
 C --> D["Counts per value"]
 D --> E["Plain orders in a set"]
 E --> F["One list of different orders"]
```

</details>

## Where they differ

- The sorted form is the one the row's technique names, and it needs the values to be sortable. The swap form does not need sorting, which matters when the values are objects that only know how to be swapped.
- The counting form is the only one that cannot build a repeat, because it never holds two separate copies. It is also the only one that reads naturally when the multiset is described by how many of each value there are.
- The three forms visit the same tree of distinct prefixes, so they make the same number of calls, nine for one, one and two. What differs is the bookkeeping per call and the memory it needs.
- The oracle costs n factorial work on the copies instead of the number of different orders, which for one, one, two is six plain orders for three different ones. That is exactly the waste the skip removes.

## Which one to reach for

Use the sorted form when the values can be sorted and the row's technique is what the reader is learning. Use the swap form when sorting is awkward or the values must stay in place. Use the counting form when the multiset is given as counts, or when the count of the orders is what the problem actually asks for, since the same counts give both.
