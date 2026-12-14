[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Kth Number and a Heap of Apples

## What the two problems ask

- 1985, Find the Kth Largest Integer in the Array, gives an array of digit strings, each too long to be trusted to a machine integer, and asks for the kth largest as a string, counting duplicates separately.
- 1705, Maximum Number of Eaten Apples, gives a tree that grows a batch of apples on each of `n` days and says how many days each batch lasts, and asks for the most apples that can be eaten at one a day, including after the last growing day.

Both are answered by keeping a heap of the candidates that still matter, which is what this row teaches.

## Why they belong to this row

- In 1985 the heap holds only the `k` largest numbers seen so far, so the smallest of them is the answer, which is the same "keep one entry per candidate" shape as one head per run.
- In 1705 the heap holds the batches that have not rotted, keyed by the day they rot, so the batch that must be eaten first is at the root.
- Neither can be answered by sorting once and reading a position without doing more work than the heap, and neither needs a line.

## How to approach 1985

- Compare two numbers as strings by length first, then by their digits, because a longer number is larger and equal lengths compare as text.
- Keep a heap of at most `k` numbers, and compare the new number with the smallest one in it.
- If the new number is larger, replace the smallest and restore the heap.
- Answer the smallest number in the heap when every number has been read.

## How to approach 1705

- Keep a heap of the batches still held, keyed by the day each one rots, with the number of apples left in the batch beside it.
- On each day, add that day's batch if it grew any apples, and drop every batch whose rot day has arrived.
- If anything is left, eat one apple from the batch that rots soonest, and drop it when it empties.
- Keep going past the last growing day until the heap is empty.

## What the tests check

- All three official examples of 1985, which answer 3, 2 and 0.
- The largest of four numbers, which answers 10, and a number longer than a machine integer, which answers the nineteen-digit value.
- An empty array, a k of zero, a k past the end, an empty string and a letter, all refused.
- The agreement of 1985 with sorting every number on three hundred random arrays.
- Both official examples of 1705, which answer 7 and 5.
- A tree with no apples, which answers 0, one apple that lasts a day, which answers 1, a batch that rots the day it grows, which answers 0, and an apple eaten after the last growing day, which answers 1.
- A null list, a mismatched pair and a negative count, all refused.
- The agreement of 1705 with a day by day count on four hundred random trees.

## What to say about the cost

- 1985 costs one pass over the numbers and a logarithm of `k` per number, and its heap holds at most `k` entries.
- 1705 costs one day per day of the tree plus the days it keeps eating, and a logarithm of the batches per day.
- Neither keeps every value, and neither sorts.

![Diagram: the k largest, the soonest to rot](../diagrams/kw-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1985 keeps the k largest"]
 A --> B["1705 eats the soonest"]
 B --> C["Both read one heap"]
```

</details>
