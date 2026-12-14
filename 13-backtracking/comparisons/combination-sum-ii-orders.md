# Four ways to reach the combinations of a target

[Backtracking](../README.md) | [Repository root](../../README.md)

## The four shapes

The same answers can be reached by four shapes of code, and the lesson carries all four so that they can be compared on one input. The plain search walks the indices without sorting and keeps one answer per set of indices. The sorted loop takes one value per level and skips a value equal to the one just tried. The pick and skip form decides one index per call and carries a flag for whether the previous index was taken. The count walks the groups of equal values and keeps one number per amount.

![Diagram: Four shapes](../diagrams/combination-sum-ii-orders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain search"] --> B
 B["One answer per index set"] --> C
 C["Sorted loop with the skip"] --> D
 D["Pick and skip with the flag"] --> E
 E["Count by groups of values"] --> F
 F["Same answers, four shapes"]
```

</details>

## Plain search

The plain search is the shortest to write and the easiest to get wrong: it is correct for the sets of indices, and the answers are the sets of indices. On an input with equal values it reports the same answer several times, and the number of answers then depends on how many copies the input holds. It is kept in the lesson as the thing the skip is measured against, not as a solution.

## Sorted loop with the skip

The sorted loop is the shape the technique names. Sorting makes equal values adjacent, and one comparison at one level removes every repeat at that level. It visits fewer dead ends than the plain search, because the loop can stop as soon as a value is larger than the remaining target. The answers come out in sorted order, which is a property the tests rely on.

## Pick and skip with the flag

The pick and skip form needs one more piece of state, whether the previous index was taken, and refuses a take whose twin was left out. It is the same shape as the row before this one, which is why it is here: the reuse rule of that row and the no reuse rule of this row differ by one index, and the duplicate rule differs by one flag.

## Count by groups

The count keeps one number per amount and walks the groups of equal values, choosing how many copies of the group to take. It cannot report the answers and it does not care about their order, but it gives the number of distinct answers in the number of groups times the target, which is the honest way to say how large the answer set is without building it.

## How to choose

Choose the sorted loop when the answers are wanted: it is short, it is fast enough for the lesson limits, and the skip is one line. Choose the pick and skip form when the row is teaching the decision per index, or when the search needs to carry state that a loop cannot. Choose the count when only the number is wanted. The practice page uses none of these shapes directly, which is deliberate: the three problems there are about the same skip rule in three other settings.
