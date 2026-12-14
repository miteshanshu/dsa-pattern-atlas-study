[Backtracking](../README.md) | [Repository root](../../README.md)

# Partition to K Equal Sum Subsets

## The row and what it asks

The row of the PDF is Partition to K Equal Sum Subsets and its technique is Bucket Assignment + Pruning. A list of numbers has to be split into k groups whose sums are all the same. The search that answers it opens k buckets, takes the numbers one at a time, and puts each number into a bucket with room left, undoing the placement when the branch dies.

The lesson uses four lists. Two of them have an answer, one of them has none, and one of them cannot even be asked because its total does not divide by k. The counters of the plain walk and of the pruned walk are printed for each, so the row shows what each pruning rule is worth and where it is worth nothing.

## The three checks before any search

A list can only be split when three things hold, and the lesson checks them before the first call. The total has to divide by k, because every group has the same sum and k of them make the total. No number may be larger than that sum, because a bucket can never hold it. And k has to be between one and the length of the list, because there cannot be more groups than numbers.

The list one, two, three, four with k equal to three fails the first check: its total is ten and ten does not divide by three. The walk makes no call at all and answers no, which is why that run is the cheapest one in the lesson.

## The four lesson runs

The list four, three, two, three, five, two, one with k equal to four has an answer, and both walks find it. The plain walk spends eight calls, makes seven placements, refuses nine placements that would have passed the target of five, and reaches all seven numbers. The pruned walk also spends eight calls and makes seven placements, but it refuses twelve and skips none, because the sorted order reaches a different set of buckets and every bucket it looks at holds a different sum at each call. On a list that the first order already solves, the pruning has nothing to save.

The list of seven fours with k equal to four has no answer. The target is seven, every bucket takes one four, and the fifth number cannot go anywhere. The plain walk spends sixty five calls, makes sixty four placements, refuses one hundred and ninety six and never gets deeper than four numbers. The pruned walk spends five calls, makes four placements, refuses four and skips six placements as duplicates, because after an empty bucket fails there is no reason to try the other empty buckets.

The list of eight twos with k equal to four has an answer of two twos per bucket. The plain walk spends nine calls, makes eight placements and refuses twelve; the pruned walk spends the same nine calls and eight placements, refuses six and skips six.

The list of six threes with k equal to three has an answer of two threes per bucket. The plain walk spends seven calls, makes six placements and refuses six; the pruned walk spends seven calls, makes six placements, refuses four and skips two.

![Diagram: The bucket walk](../diagrams/19-partition-to-k-equal-sum-subsets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Total divides by k"] --> B["Open k buckets"]
 B --> C["Take the next number"]
 C --> D["Bucket with room: place"]
 D --> E["No room anywhere: undo"]
 E --> F["Every number placed: yes"]
```

</details>

## What the pruning is

Three rules are added to the plain walk, and each one is a statement about a branch that cannot beat the branch already tried.

The numbers are sorted from largest to smallest, because a large number has fewer buckets that can hold it, so a dead branch is found sooner rather than after a long walk. The walk skips a bucket whose current sum was already tried at the same call, because two buckets holding the same sum are interchangeable and the second one can only repeat the failure of the first. And once an empty bucket has failed, the walk gives up on the remaining buckets at that call, because every other empty bucket is the same bucket under another name.

## Why the numbers differ so much

The counters measure work done before the answer. On the list of seven fours the plain walk tries the same shape of placement over and over: it fills four buckets with one four each, fails on the fifth number, and then tries the next arrangement of the same fours, which is the same arrangement with the bucket numbers swapped. The pruned walk tries one arrangement, sees that no bucket can hold another four, and stops.

On the list that already has an answer in its first order, the plain walk never undoes anything, so there is no dead branch for the pruning to cut. The row says that plainly rather than presenting pruning as a saving that always appears.

## What the row does not promise

The search is exponential. Sorting and skipping make the tree smaller on lists with repeats and on lists that fail, and they change nothing on a list that succeeds immediately. No bound is claimed for either walk.

The row also does not claim that the pruned walk is faster on every list. The counters of the two walks are printed side by side, and on the first list the pruned walk refuses more placements than the plain one, because the sorted order meets more full buckets.

## Where the numbers come from

Every count on this page and on the ledger page is printed by the demo class of the lesson against the four lists. Two references answer the same question without bucket assignment: one walks every subset of the list and keeps how full the bucket being filled is, and one tries every assignment of numbers to buckets for a list short enough to allow it. Both agree with the walk on two hundred random lists of up to seven numbers, and the test class checks three hundred more.

## What to read next

- [Why the walk keeps its answer when it prunes](../explanations/bucket-assignment-invariant.md) argues the property the pruning depends on.
- [What the lesson code promises](../explanations/bucket-assignment-contract.md) lists the calls, the refused inputs and the counters.
- [Four readings of one split](../comparisons/bucket-assignment-forms.md) puts the plain walk, the pruned walk, the subset reference and the assignment reference side by side.
- [The ledger of one list](../worked-examples/bucket-assignment-ledger.md) walks the same list twice, once in each order, one call at a time.
- [The practice route](../problem-sets/bucket-assignment-practice.md) has three problems that split a list or pack it into the fewest groups.
