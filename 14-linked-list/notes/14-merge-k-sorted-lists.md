[Linked List](../README.md) | [Repository root](../../README.md)

# Merge K Sorted Lists

## The row and what it asks

This row is the fourteenth of the chapter and the eighth about moving along a chain. It is mapped to two techniques, Min Heap and Divide and Conquer, and both are in the source row for a reason: the same job has two honest shapes, and they cost differently.

The job is the row before this one repeated as many times as there are chains. K chains arrive, each already sorted, and the answer is one chain holding every node of all of them. The naive way is to merge them one at a time, and it works. The two techniques are about not paying for the same node again and again.

![Diagram: Merge k sorted lists](../diagrams/14-merge-k-sorted-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["K sorted chains"]
 A --> B["One head per chain in a heap"]
 B --> C["Poll the smallest"]
 C --> D["Push that chain's next"]
 D --> E["Heap empty, chain complete"]
```

</details>

## Route one: one head per chain in a heap

Only the heads can be the smallest value that has not been taken. So the heap holds one head per chain, never more. Poll the smallest, attach it to the tail, push that chain's next node if it has one, and repeat until the heap is empty.

The heap never holds more than k nodes, so the work per value is one poll and one push, each logarithmic in k. Every value passes through the heap exactly once, so the whole merge costs N polls, N pushes in the steady state plus the k that seed it, and N writes on the answer.

The demo prints exactly that on three chains of three: nine polls, nine pushes and nine writes.

## Route two: halve the set and merge the halves

The second shape uses nothing but the previous row's two-chain merge. Split the k chains into two halves, merge each half the same way, and merge the two results. The recursion stops when a half holds one chain, which is already sorted.

The cost is a different shape. There are about log k rounds, and in each round every node is merged exactly once, so the comparisons are proportional to N times log k in the worst case, with no heap at all. On the three lesson chains it takes twelve comparisons and fourteen writes, against thirteen comparisons and sixteen writes for the sequential fold that merges the chains one at a time.

## Why the sequential fold is the one to avoid

Merging chain one into chain two, then that result into chain three, walks the growing result again every time. The chain that has already been merged k times is walked k times more, so the work grows with k times N rather than with log k times N. It is the shortest code and the one that a first attempt usually writes, which is why the row measures it rather than only naming it.

## Equal values

The heap route has no stability promise across chains. Two equal values from different chains come out in whatever order the heap's internal arrangement produces, which depends on the pushes. That is fine for a merge of values and wrong for a merge that must preserve an order among equals, and the contract page says so.

The divide route inherits the previous row's stability: within each two-chain merge the left chain wins a tie, so the halves keep their relative order and the tree of merges keeps it too. That difference is the reason both techniques are in the source row rather than one replacing the other.

## Where the numbers come from

Every count in this note is printed by the demo, which runs the checked implementation in the lesson's package. The suite adds twenty tests, ten on the merge and ten on the two practice problems, and the standalone natives pass eight hundred checked cases from a separate harness.

## The guides this row uses

Both mapped labels already had guides, so this row creates none and reuses both: patterns/bounded-displacement-frontier.md for the min heap and patterns/divide-and-conquer-analysis.md for the halving. That is the first row of this chapter that adds no guide, and the review records it that way.

## What the row does not promise

It does not promise that the inputs survive: the nodes are relinked, so a caller that still holds a chain holds part of the answer. It does not promise a stream: the heap route can take chains that arrive one at a time, and the divide route cannot, because it needs the whole set before it starts.
