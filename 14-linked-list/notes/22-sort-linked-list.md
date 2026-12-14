[Linked List](../README.md) | [Repository root](../../README.md)

# Sort Linked List

## The row and what it asks

This row is the twenty second of the chapter and the sixteenth about moving along a chain. The source maps it to one technique, Merge Sort, and the route is the one a chain makes natural: cut the chain at its middle, sort each half the same way, then merge the two sorted halves into one chain by repeatedly taking the smaller of their two front nodes.

The question is a chain of values in any order and the answer is the same nodes in ascending order. No value is copied out of the chain in the route the row teaches, and the nodes are relinked rather than recreated.

Merge sort is the sort a chain suits, and that is the reason the row exists. An array wants a sort that reads positions, but a chain has no positions to read, only references to follow. Cutting a chain costs one write and merging two sorted chains costs one pass, so the whole sort needs no random access at all.

![Diagram: Seven values cut, sorted and merged](../diagrams/22-sort-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven values, unsorted"]
 A --> B["Cut at the middle"]
 B --> C["Sort both halves"]
 C --> D["Merge the two runs"]
 D --> E["One ordered chain"]
```

</details>

## Why the middle has to be found first

A merge sort needs two halves, and a chain cannot be halved by index. The row finds the middle with two references that start together: one takes a single step at a time and the other takes two, so when the faster one leaves the chain the slower one stands at the middle. The cut is one write on the node the slow reference points at.

That walk is the row's whole reason for pairing two techniques. The sort is a merge sort, and the split it needs is the slow and fast walk from the chapter's middle lesson. Neither half is optional: without the split there is nothing to merge, and without the merge two sorted halves are still two chains.

## What the merge does

The merge takes two sorted chains and builds a third, using a dummy node in front of the answer so the first node needs no special case. At each step it compares the two front values, attaches the smaller node to the tail, and advances only the chain it took that node from. When one chain runs out, the rest of the other is attached in one write, because a sorted run that is already in order needs no further comparison.

That last write is the merge's small piece of luck: nothing is copied and nothing is sorted twice. The comparison count is what a merge costs, and it is at most the sum of the two lengths minus one.

## What the row costs

On the seven value lesson chain the top down route costs twenty three moves, twenty five writes, six splits and six merges. The bottom up route, which joins runs of one, then two, then four without recursion, costs forty four moves, thirty eight writes, ten splits and seven merges on the same chain, so it is the expensive one here. Sorting the values in an array and writing them back costs fourteen moves and seven writes, the cheapest of the three, and it is also the only one that does not sort the chain at all, it sorts the values and puts them back in the same nodes.

The [comparison page](../comparisons/sl-forms.md) sets the three routes side by side, and the [worked example](../worked-examples/sl-ledger.md) counts the splits and merges of the lesson chain one at a time.

## The edges

- An empty chain or a single node: already sorted, with no split and no write.
- Two nodes out of order: one split and one merge, and the answer is the two nodes swapped.
- A chain that is already sorted: the split and the merge still happen, so the route pays its full cost for nothing.
- A chain in reverse order: the same cost as any other order, because the split does not depend on the values.
- Duplicate values: the merge takes the left node when the values are equal, which keeps equal values in the order they arrived.

## Where it goes wrong

- Splitting at the wrong node, which leaves one half empty and recurses forever.
- Cutting the chain after the fast reference instead of the slow one, which produces halves of the wrong size.
- Forgetting to cut at all, so the halves are not separate chains and the merge loops.
- Comparing the tails instead of the fronts, which produces a chain that is not sorted.
- Advancing both chains after taking one node, which drops a node.
- Attaching the rest of a run one node at a time when the run is already sorted, which costs writes and buys nothing.
- Writing the values back in the order they were read, which returns the chain unchanged.

## What to read next

- [Finding the middle of a chain](../explanations/sl-split.md) takes the slow and fast walk on its own and says why it lands on the middle.
- [Merging two sorted runs](../explanations/sl-merge.md) takes the merge apart, including the tail attach.
- [Three routes and their costs](../comparisons/sl-forms.md) compares the top down sort, the bottom up sort and the value array.
- [One sort, split by split](../worked-examples/sl-ledger.md) walks the lesson chain to the ordered answer.
- [Practice](../problem-sets/sl-practice.md) holds two problems that sort and then walk, without a chain.
- The shared guide [Merge Sort](../../patterns/merge-sort.md) writes the technique once for any sequence.
- The earlier lessons [Merge Two Sorted Lists](13-merge-two-sorted-lists.md) and [Find Middle](09-find-middle.md) are the two halves this row joins.
