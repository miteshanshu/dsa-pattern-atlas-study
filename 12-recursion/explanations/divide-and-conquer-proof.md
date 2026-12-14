# Why the three steps give the right answer

[Recursion](../README.md) | [Repository root](../../README.md)

This page shows that a divide and conquer recursion is correct when its three steps keep their promises, and gives the counts that the lesson tests check.

![Diagram: the invariant](../diagrams/divide-and-conquer-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: a call returns the answer of its range"] --> B
 B["Split: parts cover it, each is smaller"] --> C
 C["Smaller calls return their answers"] --> D
 D["Combine joins them correctly"] --> E
 E["So the call is right"]
```

</details>

## The claim

Let a call be given a range of the array. The claim is that it returns the answer to the problem for exactly the items in that range. The proof is by strong induction on the number of items in the range.

## The base

A range of one item is answered directly. For a sort the answer is that item, for a maximum it is that item, and for inversions it is 0. The claim holds.

## The step

Take a range of 2 or more items. The split gives a left part and a right part. Each has at least 1 item and fewer items than the range, because the middle is lo + (hi - lo) / 2 and the range has at least 2 items. By the induction claim each recursive call returns the right answer for its own part. The combine has to turn the two right answers into the right answer for the range. For a sort this is the merge: taking the smaller front item of two sorted arrays and repeating gives a sorted array of all the items, and when one side is empty the rest of the other side is already in order. For a maximum it is that the largest of the two largest is the largest. For inversions, a pair in the range is either inside the left part, inside the right part, or one item in each. The first two kinds are counted by the calls. The third kind is counted by the combine: when it takes a right item while i items of the left are still waiting, all of those i items are larger than it, and each such pair is counted once.

## Why the recursion stops

Each call is made on a range that is smaller than its parent, and a range of one item makes no call. So no chain of calls is longer than the number of items.

## The counts

- Calls. Every range of 2 or more items makes exactly 2 calls, and a range of one item makes none. The tree of calls has n leaves, and every inner node has 2 children, so it has n - 1 inner nodes and 2n - 1 nodes in all.
- Depth. A range of n items gives a larger half of ceiling of n / 2 items, so the depth for n items is 1 plus the depth for ceiling of n / 2, and the depth for 1 item is 0. That is the ceiling of log2 of n.
- Comparisons. A merge that writes t items makes at most t - 1 comparisons. The merges on one level write at most n items in all, so the merges make at most n times the number of levels.

The tests compare these counts with random arrays up to 300 items and with the array of 200000 items, where the depth is 18.

## What the proof does not prove

It does not prove the three practice solutions, which have their own arguments. It does not say that every divide and conquer is fast: if the split makes unequal parts, or if the combine does a lot of work, the counts above change. And it does not apply to a combine that does not see all of both answers.
