# Subsets With Duplicates

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem with repeated values

The first lesson of this chapter made every subset of an array of distinct items. When the array holds repeated values, the same subset can be built in more than one way, because the copies are separate items but the values are the same. For 1, 2 and 2 the plain recursion keeps 8 subsets, and two of them are the list 1 and 2. The row of the PDF is Subsets With Duplicates and its technique is Sorting + Duplicate Skipping: sort the array so equal values sit together, then, at one position of the answer, skip a value that is equal to the value just tried at that same position.

The class `DuplicateSubsets` has `withoutSkipping(int[])` for the plain recursion, `withSkipping(int[])` for the skipping one, `distinctCount(int[])` for the closed count, and `trace(int[])` for the decisions of a small array.

![Diagram: Subsets With Duplicates](../diagrams/02-subsets-with-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the values"] --> B
 B["Equal values sit together"] --> C
 C["Try each value at a position"] --> D
 D["Skip a value already tried"] --> E
 E["Each distinct subset once"] --> F
 F["Check with the closed count"]
```

</details>

## The two runs on 1, 2 and 2

After sorting, the plain recursion keeps 8 subsets, one per set of indices, and two of the eight are the list 1 and 2. The skipping recursion keeps 6 subsets, each once: the empty list, then 1, then 1 and 2, then 1 and 2 and 2, then 2, then 2 and 2. Both reach a depth of 3.

The count agrees with a formula. Sort the values, count how many times each distinct value appears, and multiply one more than each count. For 1, 2 and 2 that is 2 times 3, which is 6. For three 1s it is 4, and for three distinct values it is 8.

## Why the skip is safe

At one position of the answer the loop tries each value from the start position onward. Two copies of the same value lead to the same sets of answers, because everything after that position is chosen from the same rest of the array. So after the first copy has been tried at a position, the second copy can be skipped without losing an answer. The test is one comparison, because sorting has put the copies next to each other.

## The trace of a small array

For 1, 2 and 2 the trace has eight lines: the empty subset, then 1, then 1 and 2, then 1 and 2 and 2, then a skip of the second 2 at position 2, then 2, then 2 and 2, then the same skip again at the outer position. Reading it shows that the skip is decided at one position and does not stop the recursion inside an earlier choice.

## Cost and limits

The skipping recursion makes one call per distinct subset, so its calls equal the closed count. The plain recursion makes 2 to the n calls for n items, which is the number of index subsets. Both copy a list per answer, so the time is the number of answers times the size of an answer. The lesson refuses an array longer than 16 items. The deepest chain is the number of positions, which is at most n plus one, so the stack is safe.

## The three practice problems

- Easy 2506 Count Pairs Of Similar Strings sorts the letters of each word, drops the repeats to make a key, and counts equal keys.
- Medium 954 Array Of Doubled Pairs counts the values, visits them from the smallest absolute value, and lets each value consume copies of its double.
- Hard 1655 Distribute Repeating Integers serves the largest customer first and skips a value whose remaining count equals one already tried at the same step.

## Edges worth knowing

- An empty array has one distinct subset, the empty list, and one call.
- An array of distinct values gives the same answer with and without the skip, and the skip then never fires.
- A value that appears k times contributes k plus one choices to the count.
- The skip belongs at one position of the answer, not inside the recursion of an earlier choice.
