# Practice

Two problems carry this row's rule into a second and a third job. Both are free on LeetCode and both were checked against the practice index before any page was written.

## 1053. Previous Permutation With One Swap

Medium. Given an array, return the largest arrangement below it that exactly one swap of two entries can reach, or the array itself when no swap makes it smaller.

The rule is a feasible prefix again, read from the right. Scan from the right for the first position that has a smaller value somewhere after it; that position is where a swap can still make the array smaller. Then swap in the largest value that is still smaller than the one there, taking its leftmost copy so the rest stays as large as possible.

The row's examples print `q1053 first [3, 1, 2] brute [3, 1, 2]`, `q1053 second [1, 1, 1] brute [1, 1, 1]` and `q1053 third [1, 3, 1, 3] brute [1, 3, 1, 3]`. The second is the case where no swap helps, and the answer is the input unchanged.

Read more: [the solution](../solutions/previous-permutation-with-one-swap-1053.md).

## 1717. Maximum Score From Removing Substrings

Medium. Two kinds of pair can be removed from a string, each worth a different number of points, and the task is the largest total.

The greedy choice here is an order rather than a letter: remove the more valuable pair first, because every removal of one pair can create the other and the more valuable removal is never worse. A stack removes each kind of pair in one pass, and the string left over goes to the second kind.

The row's examples print `q1717 first 19 brute 19` and `q1717 second 20 brute 20`. The two examples pay differently, so the removal order flips between them, which is the whole point of the exercise.

Read more: [the solution](../solutions/maximum-score-from-removing-substrings-1717.md).

## What the two have in common

Both are constructions under a feasibility rule. 1053 asks which single change keeps the result below the input while staying as large as possible, and 1717 asks which order of removals keeps every later removal available. Neither is a sum, so the tail-filling reading of this row's own problem would not help; the rule that transfers is the feasible prefix, with a different test in each problem.

## Where to go next

- [The ledger](../worked-examples/lxc-ledger.md)
- [The readings side by side](../comparisons/lxc-forms.md)
- [Lexicographical greedy with a feasible prefix](../../patterns/lexicographical-feasible-prefix.md)
- [Chapter 21](../README.md)

![Diagram: the practice route](../diagrams/lxc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Find the rightmost place a change can help] --> B[Choose the largest change that stays smaller]
    B --> C[Remove the more valuable pair first]
    C --> D[Stack each removal in one pass]
    D --> E[Check both jobs by search]
```

</details>
