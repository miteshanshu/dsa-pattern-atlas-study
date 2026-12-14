[Backtracking](../README.md) | [Repository root](../../README.md)

# Four readings of one split

## One question, four walks

The question is whether a list can be split into k groups of equal sum. The lesson answers it four ways: a plain bucket walk, a pruned bucket walk, a walk over subsets, and a walk over assignments. They agree on the answer and differ in what they do to get it.

## The plain bucket walk

It opens k buckets and takes the numbers in the order it was given. Each number goes into the first bucket with room, and a branch is undone when a number fits nowhere. It is the shortest code and the most work: on the list of seven fours it spends sixty five calls.

## The pruned bucket walk

It sorts the numbers from largest to smallest and adds three rules: skip a bucket whose sum was already tried at this call, give up on the rest once an empty bucket has failed, and stop at the first split found. On the list of seven fours the same question costs five calls. On a list that succeeds in its first order it costs exactly what the plain walk costs, because there is no dead branch to cut.

## The subset reference

It walks every subset of the list once, from the empty subset upwards, and keeps for each subset how full the bucket being filled is. A subset is reachable when its numbers can be packed into some number of full buckets plus a partly filled one. It never undoes anything and it never branches, so its cost is two to the n whether or not an answer exists, which is why the lesson uses it only as a reference on short lists.

## The assignment reference

It tries every one of the k raised to n assignments of numbers to buckets and checks the sums at the end. It is the slowest of the four and the most obviously correct, so it is the reference the other three are checked against on lists short enough for it to finish.

## What the four readings share

All four ask the same question about the same list, and all four agree on the two hundred random lists the demo uses and the three hundred the test class uses. What separates them is the shape of the work: one is a walk with an undo, one is the same walk with three rules, one is a table over subsets, and one is an enumeration.

![Diagram: Four readings](../diagrams/bucket-assignment-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain walk: first bucket"] --> B["Pruned walk: three rules"]
 B --> C["Subset table: no undo"]
 C --> D["Assignment list: slowest"]
 D --> E["Same answer from all four"]
```

</details>

## When to reach for which

For a list of up to fourteen numbers the pruned walk is the one to write, and it is the one the session problem uses. The subset table is the one to write when the numbers are small and the count of subsets fits in memory. The assignment reference is only for tests. The plain walk is only for showing what the pruning is worth.
