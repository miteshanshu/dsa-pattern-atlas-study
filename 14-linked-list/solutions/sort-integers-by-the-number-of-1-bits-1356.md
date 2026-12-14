[Linked List](../README.md) | [Repository root](../../README.md)

# 1356 Sort Integers by The Number of 1 Bits

## What the problem asks

An array of integers has to be sorted by how many set bits each number has, and numbers with the same count have to keep ascending value order. The array holds between one and five hundred numbers, each between zero and ten thousand. The official statement is at https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/ and the method name sortByBits is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The key to sort by is not the value itself but the count of set bits in it, which Java answers in one call.

</details>

<details>
<summary>Hint two</summary>

Two numbers with the same bit count are not interchangeable: the smaller value comes first.

</details>

<details>
<summary>Hint three</summary>

Write the comparison as a key comparison and let the library sort do the work, rather than sorting twice by two keys.

</details>

## The solution

The comparison is written once: compare the bit counts, and if they are equal compare the values. The library sort is stable, but the tie rule is written explicitly because the problem asks for it rather than leaving it to the sort's stability.

The array is boxed to sort with a comparator, then unboxed back into an int array. On five hundred numbers that is cheap, and it keeps the comparison in one place.

![Diagram: Count, compare, break the tie by value](../diagrams/sl-solution-1356.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the set bits"]
 A --> B["Sort by that count"]
 B --> C["Break ties by value"]
 C --> D["Return the array"]
```

</details>

## Cost

One comparison sort of n items, so n log n comparisons, each of which costs two bit counts that the machine answers in a single instruction. The extra memory is the boxed array, which is n references.

## What it teaches the row

This is the tie rule the merge needs, stated as a problem. A merge that takes the right node on a tie sorts correctly and orders equal values wrongly, and this problem makes that ordering part of the answer, which is why the row's tests check duplicates.
