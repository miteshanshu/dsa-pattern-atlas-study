# Three ways to remove the repeats

[Backtracking](../README.md) | [Repository root](../../README.md)

## The same answer in three shapes

For 1, 2 and 2 the distinct subsets are six. Three methods reach them: the plain recursion with a set of answers, the sorted recursion with the skip, and a key per answer.

![Diagram: the three ways to remove the repeats](../diagrams/subsets-with-duplicates-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain recursion"] --> B
 B["One answer per index set"] --> C
 C["Two to the n answers"] --> D
 D["Sort then skip"] --> E
 E["One answer per distinct subset"] --> F
 F["Product of count plus one"] --> G
 G["A key per answer is a third way"]
```

</details>

## Plain recursion with a set

- Every index subset is built, then the answer is put in a set of lists.
- The work is 2 to the n answers, and the set holds the distinct ones.
- It is the simplest to write and the slowest when many values repeat.

## Sorted recursion with the skip

- The array is sorted first, so equal values are neighbours.
- At one position the loop skips a value equal to the value it just tried.
- The work is one call per distinct subset, and the count is the product of one more than each count.
- It is the method of this row, and it needs no set.

## A key per answer

- Each answer is turned into a canonical form, such as a sorted text of its values, and a set of keys removes the repeats.
- It is the method of problem 2506, where the key of a word is its sorted letters with the repeats dropped.
- It costs a key per answer, so it is used when the answers are not built in a sorted order.

## Which one to choose

- The answers come from a loop over sorted values: the skip, with no set and no key.
- The answers arrive in any order: a key per answer.
- The number of answers is small and the code must be short: a set of lists.
- The count is all that is needed: the closed product, and no answer is built at all.

## The numbers in the lesson

For 1, 2 and 2 the plain recursion makes 8 calls and the skipping recursion makes 6. For three 1s the numbers are 8 and 4. For three distinct values both make 8, because the skip never fires.
