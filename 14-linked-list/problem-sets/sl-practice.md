[Linked List](../README.md) | [Repository root](../../README.md)

# Practice: Sort, Then Walk

## What this set is for

The row's technique is a sort that cuts a sequence in half, sorts each half and merges the two sorted runs. The two problems here practise the part of that which works without a chain: put a sequence in order, then walk it once from the front. Neither problem sorts a linked list, and this page says so plainly rather than pretending otherwise.

Both are free on LeetCode, Easy, and neither is used anywhere else in this repository or in the handbook.

![Diagram: Two problems that sort and then walk](../diagrams/sl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1356 sorts by bit count"]
 A --> B["2037 pairs seats and students"]
 B --> C["Both sort then walk"]
 C --> D["Neither sorts a chain"]
```

</details>

## Easy: 1356 Sort Integers by The Number of 1 Bits

The array is sorted by how many set bits each number has, and numbers with the same count keep ascending value order. The official examples are zero through eight answering zero, one, two, four, eight, three, five, six, seven, and the eleven powers of two answering themselves in ascending order because every one of them has a single set bit.

The sort is a comparison sort with a key that is computed rather than stored, and the tie rule is what keeps equal bit counts in value order. That is the same shape as the merge's tie rule: two elements that compare equal are ordered by a second rule rather than left to chance.

Read [the solution](../solutions/sort-integers-by-the-number-of-1-bits-1356.md) after trying it. The problem is at https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/

## Easy: 2037 Minimum Number of Moves to Seat Everyone

Seats and students are given as two arrays of positions, and every student has to end on a distinct seat with the fewest total steps. The official examples are seats three, one, five with students two, seven, four answering four, seats four, one, five, nine with students one, three, two, six answering seven, and seats two, two, six, six with students one, three, two, six answering four.

The answer is to sort both arrays and pair them by position. That is the merge's own comparison walk done once over two sorted sequences: after both are in order, the cheapest pairing takes the smallest with the smallest and so on.

Read [the solution](../solutions/minimum-number-of-moves-to-seat-everyone-2037.md) after trying it. The problem is at https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/

## What to notice in both

- A sort is the first half of the work and a single walk over the sorted order is the second.
- Equal keys need a second rule, or the order is not reproducible.
- Pairing two sorted sequences by position is the merge's comparison walk without the relinking.
- Neither problem needs the split, which is the half of merge sort that only a chain needs.

## Where the row's own problem lives

Problem 148 Sort List is the row itself. This repository already holds it in two places, the bottom up page at the top level and the middle split page in the two pointers chapter, so no practice slot is spent on it here.
