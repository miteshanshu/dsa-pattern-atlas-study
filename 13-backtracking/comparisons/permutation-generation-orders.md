# Swap, used array, and the insertion oracle

[Backtracking](../README.md) | [Repository root](../../README.md)

## Three ways to write the same list

The row has two published techniques and the tests have a third method that is never used in an answer. The third one exists to check the other two, so it is worth putting all three side by side.

- The swap form keeps one array and moves a free value into the first free slot. Memory is the array and the recursion, nothing else.
- The used-array form keeps one boolean per value and one array for the order. Memory is the flags, the order and the recursion.
- The insertion oracle starts from the empty order and inserts each value into every open slot, which builds the same list with no recursion at all.

All three produce the same set of orders for the same values, which is why the tests can compare them and why a bug in one shows up as a disagreement rather than as a quiet wrong answer.

![Diagram: Three roads to one list](../diagrams/permutation-generation-orders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same values"] --> B["Swap form"]
 B --> C["Used-array form"]
 C --> D["Insertion oracle"]
 D --> E["One set of orders"]
 E --> F["Sorted text comparison"]
```

</details>

## Where they differ

- The swap form changes the array and puts it back, so it must be careful with the undo. The used-array form never moves a placed value, so its undo is one flag.
- The swap form cannot answer a question about the order of the placed values without reading the array, while the used-array form has that order in its own array as it goes.
- The insertion oracle copies a list at every insert, so it costs more per order. It is written for clarity, not for speed, and it is kept out of the lesson class for that reason.
- On three values all three make the same sixteen visits at the same depth, because the shape of the search is the same. Only the bookkeeping differs.

## With repeating values

The two forms and the oracle need different rules, and the rules land on the same answers.

- The used-array form sorts first and skips a value whose equal predecessor is still free.
- The swap form keeps a set of the values already tried in the current slot and skips a repeat.
- The oracle inserts every copy everywhere and then collapses the equal orders in a set.

Three values with one repeat give three orders by all three routes. Six orders collapse to three because the two copies of the repeated value produce the same order each time.

## Which one to reach for

Use the swap form when the values are different and memory is tight. Use the used-array form when the code will be read by someone learning the technique, or when the built order has to be visible while it is being built. Keep an insertion oracle in the tests, where its slow clarity is an asset and its cost does not matter.
