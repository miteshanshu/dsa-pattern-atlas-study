[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The two entry points

The class `KPartition` has two methods that answer the same question. `plain` takes the numbers in the order it is given and puts each one in the first bucket with room. `pruned` sorts a copy of the numbers from largest to smallest and adds the three pruning rules. Both return true when a split exists and false when it does not, and both keep the counters of their own last run.

## What the counters mean

`calls` counts the calls of the walk, including the call that finds the last number placed and the calls that find no bucket for a number. `placements` counts the placements made, which is one per number on a branch that reaches the end. `refused` counts the placements not made because the bucket would have passed the target. `pruned` counts the placements not made because an earlier bucket at the same call already held that sum; it is always zero for the plain walk. `deepest` is the largest number of numbers placed at once during the run.

The counters are reset at the start of every call to `plain` or `pruned`, so a reader can compare two runs without building two objects, and a reader who builds one object per run gets the same numbers.

## What is refused before any search

Both methods answer false without a single call when the list is null, empty, or shorter than k; when k is smaller than one or larger than the length of the list; when the total does not divide by k; or when a number is negative or larger than the target. The demo shows the divisible case: one, two, three, four with k equal to three answers false with zero calls.

## What the code does not do

It does not return the groups, only whether they exist. It does not promise a bound on the number of calls. It does not promise that the pruned walk makes fewer calls than the plain one on a list that already has an answer in its first order, and the demo shows a list where it makes the same number.

It also does not modify the caller's array. The pruned walk sorts a copy, and the test class checks that the array handed in comes back unchanged.

## The two references

`PartitionOracle.bitmask` answers the same question with a different idea: it walks every subset of the list and keeps, for each subset, how full the bucket being filled is. `PartitionOracle.brute` tries every assignment of numbers to buckets and is only usable on short lists. Neither uses bucket assignment, so agreement between them and the walk is evidence about the answer rather than about the code being consistent with itself.

![Diagram: The contract](../diagrams/bucket-assignment-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["plain: first bucket with room"] --> B["pruned: sorted, duplicates skipped"]
 B --> C["Counters per run"]
 C --> D["Refused inputs cost no call"]
 D --> E["Caller array unchanged"]
```

</details>

## Where it is checked

The test class checks the counters of the four lesson runs, the refused inputs, the one bucket case, the unchanged caller array and the agreement with both references. The independent harness checks the standalone template class against an assignment reference on two hundred random lists.
