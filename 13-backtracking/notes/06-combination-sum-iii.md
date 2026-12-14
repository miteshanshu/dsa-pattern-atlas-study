# Combination Sum III

[Backtracking](../README.md) | [Repository root](../../README.md)

## The same target with a fixed size

The row of the PDF is Combination Sum III and its techniques are Bounded Combinations and Pruning. The candidates are fixed: the numbers 1 to 9, each used at most once. The question is whether there is a set of exactly k of them that adds up to n. Two numbers decide the answer, so the search carries two counts: how many slots are still open and how much of n is still to reach.

The lesson program shows the plain way and the bounded way. The plain way visits all 512 subsets of the nine numbers and keeps the ones of size k and sum n. The bounded way chooses the next number from a start value, and stops a branch as soon as the smallest or the largest sum it could still reach misses n. For k of 3 and n of 7 the plain way visits 512 subsets and the bounded way makes 5 calls, and both find the single answer 1, 2, 4.

![Diagram: Combination Sum III](../diagrams/06-combination-sum-iii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at 1"] --> B
 B["Take a value"] --> C
 C["Move past it"] --> D
 D["Slots left"] --> E
 E["Smallest and largest sum"] --> F
 F["Stop the branch"] --> G
 G["Every set once"]
```

</details>

## Why the start value keeps every set once

The next number is always larger than the one taken before it, because the loop starts at the value after the last choice. That single rule is what keeps every set once: a set of numbers has one increasing order, so the search builds it once, and no set can be built in two different orders. It also makes the answers come out sorted, which is what the problem asks for.

The rule costs nothing to add. It is the start value of the loop, and it is the same start value that stops a number from being taken twice.

## The two bounds

The first bound is the number of slots. If the open slots are more than the numbers still available, the branch cannot finish, and the search stops before it tries. The smallest sum the open slots can reach is the next value plus the values after it: with two slots open from 3, the smallest sum is 3 plus 4, which is 7. If that already passes n, the branch and every later value are dead, because a larger start only makes the smallest sum larger.

The second bound is the largest sum the open slots can reach, which is the top values up to 9: two slots can reach 9 plus 8, which is 17. If that falls short of n, no choice from here can finish, and the branch is dead as well.

Together the two bounds turn a walk over 512 subsets into a walk over the branches that could still be answers. The same two sums are computed in the lesson as two small methods, so the reasoning can be read and tested on its own.

## The search in code

The search keeps one list of the numbers taken so far and undoes every take before it returns, so the caller's list is never left with a stale number. The loop breaks as soon as the next value is larger than what is left of n, because the numbers only grow, and it breaks again when the smallest sum from that value already passes n.

The count of the answers is the same walk with the list removed: it returns one at zero slots and zero when n is not reached, and it adds the counts of its branches. For k of 3 and n of 9 the count is 3, for 9 slots and n of 45 it is 1, and for 4 slots and n of 1 it is 0.

## Cost

The plain walk costs 512 visits, one per subset of the nine numbers. The bounded walk costs the number of branches it enters, which for k of 3 and n of 7 is 5 calls at a depth of 3. The depth is at most k, because every take fills a slot, and the widest level is at most nine branches. The count costs the same as the walk with no list work, so it is the cheaper way to answer a question that only asks how many.

## What to read next

The [invariant](../explanations/combination-sum-iii-invariant.md) page argues why the two bounds lose no answer, the [contract](../explanations/combination-sum-iii-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/combination-sum-iii-orders.md) page puts the full walk, the bounded walk and the two counts side by side. The [ledger](../worked-examples/combination-sum-iii-ledger.md) follows one small case line by line.
