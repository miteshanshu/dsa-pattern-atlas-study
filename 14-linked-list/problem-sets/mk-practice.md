[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for merging k chains

## The picks

- 632 Smallest Range Covering Elements from K Lists, Hard, free. One head per list in a min heap, the current maximum carried alongside it, and the narrowest range kept as the lists are advanced.
- 1439 Find the Kth Smallest Sum of a Matrix With Sorted Rows, Hard, free. Each row merges the sorted sums so far with that row's sorted values, and only the k smallest sums are kept.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two

632 is the row's own structure used for a different question. The heap holds one head per list, exactly as it does here, and the answer is a property of the frontier rather than the merged order. A learner who can write the k-way merge can write this by adding one variable, which is what makes it a fair practice problem rather than a new topic.

1439 is the row's structure applied to sums. The two sorted sequences being merged are the sums kept so far and one row of the matrix, and the merge keeps only the k smallest of the pairwise sums. The heap there holds pairs rather than nodes, and the dedup table is the part that takes thought.

## Why not 23

23 Merge K Sorted Lists is the row itself and is already used in both repositories, so it cannot be a practice pick here. The other problems whose answer is a k-way merge, 373, 378 and 1046, are used in this repository too. The free-and-unused list for the linked-list topic holds thirteen problems and none of them merges k chains, which is why both picks come from outside that topic and both are Hards.

## What each pick asks of the walker

- 632: advance only the list whose head was polled, update the maximum only with the value just pushed, and stop when that list runs out. The last step is the one that goes wrong: a range cannot be completed after a list is exhausted, so the loop ends there rather than continuing.
- 1439: after each poll, push the two neighbours of the pair that was taken, and mark them so the same pair is not pushed twice. Without the marks the same sum arrives from two directions and the k th answer is too small.

## How to check yourself

For 632, one list must answer a single value, and a case with negative values must keep them in range. For 1439, k equal to one must answer the sum of the first column, and a one row matrix must answer that row's k th value. All four are in the tests.

## What is not covered

Neither pick asks for the merged chain itself, so the relinking is not practised by them. The row's own tests cover it, including that the answer's nodes are the inputs' nodes.

![Diagram: The practice picks](../diagrams/mk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["632 smallest range"]
 A --> B["Heap of one head per list"]
 B --> C["1439 kth smallest sum"]
 C --> D["Heap of row sums kept to k"]
```

</details>
