# Combination Sum II

[Backtracking](../README.md) | [Repository root](../../README.md)

## The same target with two new rules

The row of the PDF is Combination Sum II and its technique is Sorting + Duplicate Skipping + No Reuse. The target sum is the same as the row before it, and two rules change the search. A candidate is used at most once, so the take branch moves past the index it took. And the candidates may hold equal values, so the plain search builds the same answer once for every copy of a value, and the sorted search skips a value that was already tried at the same position of the answer.

The lesson program shows both. For the candidates 10, 1, 2, 7, 6, 1, 5 and the target 8 the plain search keeps 6 answers and the sorted search keeps 4, which are 1, 1, 6 and 1, 2, 5 and 1, 7 and 2, 6. The two extra answers of the plain search are copies of 1, 1, 6 and of 1, 2, 5, built with the first copy of 1 in one and the second copy in the other.

![Diagram: Combination Sum II](../diagrams/05-combination-sum-ii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the candidates"] --> B
 B["Take one value"] --> C
 C["Move past it"] --> D
 D["Equal value at this level"] --> E
 E["Skip it"] --> F
 F["Every answer once"]
```

</details>

## Why the plain search repeats an answer

The plain search decides a set of indices, not a set of values. The two copies of 1 are different indices, so taking the first or taking the second gives two different paths, and both paths carry the same values into the answer. The answers are equal as lists of values, which is why the problem calls them duplicates.

Sorting is what makes the copies neighbours, and that is the whole trick: once equal values sit next to each other, one comparison at one position of the answer is enough to know that the value has already been tried there.

## The loop form and its skip

The loop form walks the candidates from a start index, takes one value, and calls itself with the next start index, so no candidate is used twice. The skip is one line: if the current index is past the start and its value equals the value before it, the loop continues without taking it. The same rule is applied at every level, so a value that was tried at one position of the answer is not tried again at that same position.

A second line is worth having as well: because the array is sorted, once a value is larger than the remaining target, every later value is larger too, so the loop can stop instead of continuing.

## The pick and skip form

The same answers come out of the pick and skip form, with one extra piece of state: whether the previous index was taken. A copy whose twin was left out cannot be taken, because taking it would build an answer that the twin's skip already covers. The lesson implements that as a flag passed down the recursion, and the two forms are held to the same answers on 300 random arrays.

## Counting without building

The number of distinct answers is counted one group of equal values at a time. For a value that appears c times, the group may contribute 0, 1, or up to c copies, and each choice moves the amount by that many copies of the value. Walking the groups with one array of amounts gives the count in the number of groups times the target, with no answer built. For the candidates of the row the count is 4, and for 2, 5, 2, 1, 2 against the target 5 it is 2.

## Cost

The depth of the search is at most the number of candidates, because every take moves past its index. The number of calls is bounded by the number of subsets of the candidates, which for the limit of this lesson, ten candidates, is at most 1024 paths, and the skip removes a share of them. The count costs one pass over the amounts for every copy of every value, so it is the number of candidates times the target, with one array of that size.

## What to read next

The [invariant](../explanations/combination-sum-ii-invariant.md) page argues why the skip keeps every distinct answer once, the [contract](../explanations/combination-sum-ii-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/combination-sum-ii-orders.md) page puts the plain search, the sorted loop and the count side by side. The [ledger](../worked-examples/combination-sum-ii-ledger.md) follows one small case line by line.
