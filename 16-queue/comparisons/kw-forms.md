[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Merge Runs

## Collect everything and sort

- Put every value into one block and sort it, and the answer is the block.
- It costs the values times the logarithm of the values, and it needs every value in memory.
- It uses no cursor and no container beyond the block, which is why it is the shortest thing to write.
- This is the form the tests use as the check, because it cannot be wrong in an interesting way.

## Merge two at a time

- Merge the first two runs, then merge the result with the third, and so on.
- Each merge reads both sides once, so a value can be read once per merge it takes part in.
- That is the values times the number of runs in the worst case, which is worse than one heap over all of them.
- This is the form to reach for when the runs arrive one at a time and only two are ever in hand.

## One heap over all the runs

- Offer every run's head, poll the smallest, take it, and offer that run again while it has more.
- It costs the values times the logarithm of the runs, and it needs one entry per run rather than one per value.
- The answer is produced in order as it goes, so no block of every value is needed.
- This is the form this row teaches, and the one the guide's template implementation writes.

## Which is which

- The sort answers the question in one line and is the check the other two are measured against.
- The pairwise merge answers it when the runs arrive over time, and it pays for that convenience.
- The heap answers it with the least work when the runs are many, which is the case the row is named for.

## What all three keep

All three produce the same values in the same order, and all three read each value at least once. On the lesson the heap reads eleven offers and eleven polls with a peak of four, and the sort gives the same eleven values.

![Diagram: sort, pairwise, one heap](../diagrams/kw-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Concatenate and sort"]
 A --> B["Merge two at a time"]
 B --> C["Keep a heap of heads"]
```

</details>
