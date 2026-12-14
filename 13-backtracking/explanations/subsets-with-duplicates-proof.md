# Why the skip keeps every distinct subset once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

After sorting, the recursion with the skip returns every distinct subset of the values exactly once, and its number of calls is the product over distinct values of one more than the count of that value. The recursion without the skip returns one subset per set of indices, so 2 to the n subsets with repeats.

![Diagram: the invariant of duplicate skipping](../diagrams/subsets-with-duplicates-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted values"] --> B
 B["First copy tried"] --> C
 C["Later copies give nothing new"] --> D
 D["Skip them at that position"] --> E
 E["Every subset once"] --> F
 F["Count is the product"]
```

</details>

## The invariant

At a call with a start position s and a current list, the list is a subset of the items before s, and every value chosen so far was chosen in non-decreasing order because the array is sorted. The loop tries the indices from s onward, and it skips an index whose value equals the value of the index before it, unless that index is s itself.

So at one position the loop tries each distinct value at most once, and it tries the first remaining copy of each value.

## Every distinct subset appears

Take a distinct subset of values. Choose its copies in the order the sorted array gives them: for a value that appears k times and is used j times, use the first j copies of it. That choice is one path of the recursion, and at each position the value used is the first remaining copy of that value, so the skip never removes it. So the subset appears.

Two different paths give different subsets, because at the first position where they differ one uses a smaller value than the other, or one stops while the other continues. So each distinct subset appears once.

## The count

At the first position the loop offers each of the d distinct values, and the recursion for the choice of the value v is the same problem on the values after the first copy of v. Counting the answers gives the product over the distinct values of one more than the count of that value: each value can be used 0, 1, ..., k times, and the number of choices is k plus one. For 1, 2 and 2 that is 2 times 3.

## Why the plain recursion differs

Without the skip, the loop tries every index, so two copies of the same value lead to two different paths that build the same list. The number of paths is then 2 to the n, one per set of indices, and the number of distinct lists is the product above. The two numbers agree only when every value appears once.

## What the proof does not say

The proof says nothing about the order of the answers, which is the order of the sorted values. It also does not say that the skip is the only way to remove repeats: a set of lists, or a key per answer, would also remove them, and the practice page of the next rows uses a key.
