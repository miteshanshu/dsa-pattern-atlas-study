# The contract of the permutation classes and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What Permute promises

In `Permute`, `bySwapping(items)` returns every permutation as a list of lists, in the order the swapping calls reach them. `byUsedArray(items)` returns them in the order of the positions of the items. Both accept at most 8 items, which is `MAX_ITEMS`, and throw `IllegalArgumentException` for a missing array or more items. Each returned list is its own copy, and the array is not changed. For no items they return one empty permutation.

The method `distinctByUsedArray(items)` returns every distinct permutation of items that may repeat, in sorted order, and `distinctBySwapping(items)` returns the same set in the order of its calls.

The methods `callsSwapping(n)` and `callsUsedArray(n)` return the calls of each form for `n` items, counted by running it, and throw for `n` outside 0 to 8. The methods `callsDistinctUsedArray(items)` and `callsDistinctSwapping(items)` return the calls of the forms for repeated values. The method `text(permutations)` writes each permutation as items separated by one space.

## What the problem classes promise

- In `LetterTiles`, `numTilePossibilities(tiles)` returns the number of distinct non-empty sequences of the tiles, for 1 to 7 uppercase letters by the official limits.
- In `SquarefulArrays`, `numSquarefulPerms(nums)` returns the number of distinct permutations in which every adjacent sum is a perfect square, for 1 to 12 numbers from 0 to 10^9 by the official limits. It does not change the array.
- In `ParitySwaps`, `largestInteger(num)` returns the largest number reached by swapping digits of the same parity, for 1 to 10^9 by the official limits.

Each of the three classes also has a method `calls`, which returns the calls of its search. The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own. The classes `SwappingTemplate` and `UsedArrayTemplate` each have `all` and `distinct`.

![Diagram: the contract](../diagrams/generate-permutations-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the number of items"] --> B
 B["Fix a position or extend the path"] --> C
 C["Refuse an item that breaks a rule"] --> D
 D["Call, then undo the change"] --> E
 E["Record a copy at the end"]
```

</details>

## What the classes do not promise

- They do not accept more than 8 items in `Permute` and its templates.
- The swapping order and the used-array order differ.
- The text lines are for teaching and not a fast way to list permutations.
- The time grows as `n!`, which is the point of the method and not a defect.
