[Backtracking](../README.md) | [Repository root](../../README.md)

# Five readings of one bag

## One question, five answers

The question is the largest value a bag of capacity twenty five can carry from nine items. The lesson answers it five ways: a plain walk, a bounded walk, an ordered walk, a table over the capacity, and an enumeration of every subset. All five answer forty seven and they differ in what they do to get there.

## The plain walk

It decides one item at a time and tries the skip branch before the take branch, with no idea which branches are worth walking. On this list it spends six hundred and twenty nine calls and makes two hundred and twenty five placements. It is the shortest code and the most work, and it is the one the others are read against.

## The bounded walk

It keeps the best value found so far and cuts a branch when the value in hand plus a fractional fill of the items left cannot beat it. On the same list it spends four hundred and seventy six calls, makes one hundred and fifty six placements and cuts fifty two branches. The saving comes from the cut alone, with the items in the order the caller gave them.

## The ordered walk

It sorts the items by value per unit of weight before it starts, then runs the same bounded walk. On this list it spends one hundred and fifty one calls and cuts thirty seven branches, less than a third of the bounded walk's calls, because the ratio order reaches a strong answer early and the bound then fires near the top of the tree.

## The capacity table

It fills a row per item over the capacity and never undoes anything: for each item, for each room from the capacity down to the item's weight, the best value at that room is the better of leaving the room alone and taking the item plus the best value at the room minus its weight. On this list it does nine passes over twenty six room values, so its work is set by the items times the capacity and not by the tree.

## The enumeration

It tries every subset of the nine items, keeps the ones that fit and takes the largest value among them. On this list that is five hundred and twelve subsets, each checked in one pass over the items. It is the slowest of the five and the most obviously correct, which is why it is used as a reference on short lists only.

## What the five share

All five answer the same question about the same items and all five agree on two hundred random lists in the demo and three hundred more in the tests. What separates them is the shape of the work: two are walks with no bound, one is a walk with a bound and an order, one is a table over the capacity, and one is an enumeration.

![Diagram: Five readings](../diagrams/branch-and-bound-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain: no bound"] --> B["Bounded: fractional fill"] --> C["Ordered: ratio first"] --> D["Table: capacity rows"] --> E["Enumeration: every subset"]
```

</details>

## When to reach for which

When the capacity is small, the table is the one to write: its work does not grow with the tree. When the items are few but the capacity is large, the ordered walk is the one to write, and the ten item run of the lesson shows it at eighty one calls against one thousand five hundred and fifty one. The enumeration is for tests. The plain walk is for showing what the cut and the order are worth.
