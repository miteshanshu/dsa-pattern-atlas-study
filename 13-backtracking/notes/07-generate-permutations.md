# Generate Permutations

[Backtracking](../README.md) | [Repository root](../../README.md)

## Every order of a small set

The row of the PDF is Generate Permutations and its techniques are Swapping and Used-Array Tracking. The set is small and the values are different: three values have six orders, four have twenty four, and eight have forty thousand three hundred and twenty. The answer is the list of those orders, not one of them.

The lesson builds the same list twice. The swap form keeps the values in one array and, at every level, moves one of the free values into the first free slot and then hands the rest of the work to the next level. The used-array form keeps a boolean for every value that is already placed and picks the next value from the ones that are still free. Both forms visit the same tree of partial orders, so both make sixteen calls on three values and both place three values at their deepest.

![Diagram: Generate Permutations](../diagrams/07-generate-permutations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values in an array"] --> B
 B["Pick a free value"] --> C
 C["Place it in the next slot"] --> D
 D["Free part gets smaller"] --> E
 E["No slot left"] --> F
 F["Record the order"] --> G
 G["Undo and try the next value"]
```

</details>

## Two ways to pick the next value

The swap form needs no second array. The free values are exactly the ones from the current slot to the end, because every slot before it is filled with a value that must not move again. Swapping a free value into the current slot, recursing, and swapping it back restores the array exactly, so the caller sees its own order again when the search returns.

The used-array form needs one boolean per value and one array for the order being built. It costs more memory and reads more plainly: a value is taken when its flag is set and free when it is not, and the flag is cleared on the way back up. The two forms are the same search written with two different ways of remembering what is already placed.

## Repeating values

When a value appears twice, the plain search writes the same order twice, once for each copy. Both forms have an answer for that. The used-array form sorts the values first, so equal values sit next to each other, and skips a value that repeats the one before it unless that earlier copy is still free. The swap form remembers, at each level, which values it has already tried in that slot, and skips a repeat. Three values with a repeat, one, one and two, give three orders instead of six, and both forms agree on which three.

## The search in code

Every take is undone before the call returns, so the array and the flags are exactly as they were when the level started. The search records an order only when no slot is free, which is why the empty set gives one order, the empty one, and not none. The count method answers a different question, how many orders a set of n different values has, and it multiplies up to n factorial with a limit of twenty, past which a long no longer holds the answer.

## Cost

The number of calls is the number of partial orders, which is one plus n plus n times n minus one, and so on down to n factorial. For three values that is one plus three plus six plus six, which is sixteen. The depth is n, because every call places one value. The work per call is a loop over the free values, so the total work is the number of calls times the widest loop, which stays small only because the set is small. The list of answers alone holds n factorial orders, so the memory grows with the answers and not with the search.

## What to read next

The [invariant](../explanations/generate-permutations-invariant.md) page argues why every order appears exactly once, the [contract](../explanations/generate-permutations-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/permutation-generation-orders.md) page puts the swap form, the used-array form and the insertion oracle side by side. The [ledger](../worked-examples/generate-permutations-ledger.md) follows three values through both forms line by line.
