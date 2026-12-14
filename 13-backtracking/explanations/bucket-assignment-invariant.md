[Backtracking](../README.md) | [Repository root](../../README.md)

# Why the walk keeps its answer when it prunes

## The claim

The pruned walk answers exactly what the plain walk answers. It visits fewer branches, it refuses and skips placements the plain walk would have made, and it never changes a yes into a no or a no into a yes.

## The three rules and what each one assumes

The sorting rule assumes that the order in which the numbers are taken does not change which splits exist. A split is a set of groups, and a set does not have an order, so taking the largest number first can only find the same groups earlier.

The duplicate rule assumes that two buckets holding the same sum at the same call are interchangeable. At a call the walk has placed a prefix of the numbers, and what is left to decide depends on the buckets only through their sums: the remaining numbers are placed one at a time and no rule ever asks which numbers are already in a bucket. Two buckets with the same sum therefore lead to the same set of futures, and trying the second one can only repeat the first one's result.

The empty bucket rule assumes that after an empty bucket has failed, every other empty bucket fails too. An empty bucket has no contents and the same sum, so the walk from it is the same walk.

## Why the rules cannot hide an answer

Take any split that exists. Order its groups by the largest number each one holds, largest first. The plain walk, given that order, places each number into the group that holds it in the split, and reaches the end.

The pruned walk sorts the numbers, so it cannot follow that order literally. What it can do is follow the same split: when it takes the next number, it puts it in the bucket that holds it in the split, if that bucket is the one it is trying. The duplicate rule skips a bucket only when an earlier bucket at the same call has the same sum, and in that case the walk has already tried the split with the two buckets exchanged. The empty bucket rule gives up only after an empty bucket has failed, and if an empty bucket fails then no split exists that puts the number there, so no split is lost.

## What the invariant does not say

It does not say the two walks make the same number of calls. On the list of seven fours the pruned walk spends five calls where the plain walk spends sixty five, and on the list that succeeds immediately both spend eight. The invariant is about the answer, and the counters are about the work.

It also does not say the pruning is free. Every call of the pruned walk compares bucket sums, and on a list with no repeats and an answer in the first order those comparisons buy nothing.

![Diagram: The invariant](../diagrams/bucket-assignment-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A split exists"] --> B["Same groups, any order"]
 B --> C["Walk finds them"]
 C --> D["Pruned walk finds them too"]
 D --> E["Answer unchanged"]
```

</details>

## Where it is checked

The test class compares the pruned walk with the subset reference and with the assignment reference on three hundred random lists of up to seven numbers and up to four buckets, and it compares the plain walk with the subset reference on one hundred and fifty more. The demo does the same on two hundred lists before it prints its official examples.
