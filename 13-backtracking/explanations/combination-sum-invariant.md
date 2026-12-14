# Why every multiset appears once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The state of a call

Every call of the search is fixed by three things: the index of the candidate it is about, the sum it has collected so far, and the partial answer. The partial answer holds candidates at indices at most the current index, in the order they were taken, and its values add up to the sum. That is the invariant, and it holds at the root, where the sum is 0 and the answer is empty.

![Diagram: Invariant of the search](../diagrams/combination-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sum equals target"] --> B
 B["Keep the answer"] --> C
 C["Sum passes target"] --> D
 D["Dead end"] --> E
 E["Index past the end"] --> F
 F["Dead end"]
```

</details>

## What each branch preserves

The take branch adds the candidate at the current index and keeps the index, so the partial answer still holds only indices at most the current one, and the sum grows by exactly the value that was added. The skip branch adds nothing and moves to the next index, so the partial answer is unchanged and the sum is unchanged. Both branches keep the invariant.

The two stopping rules are exhaustive. A call stops with an answer when the sum equals the target, because the partial answer is a multiset of candidates that sums to the target. A call stops without an answer when the sum is larger than the target, because every value is positive, so no further take can bring the sum back down. A call also stops when the index runs past the last candidate, because no candidate is left to decide.

## Why no multiset is missed

Take any multiset of candidates whose values sum to the target, and write its candidates in the order of their indices, repeated as often as the multiset uses them. Read that list against the search: at each index, take the candidate as many times as the list uses it, then skip it. The sum never passes the target before the last take, because every value is positive and the total is the target. So the search walks that path and keeps the multiset.

## Why no multiset appears twice

Every path of the search decides the indices from left to right, and the decisions at one index are a number of takes followed by one skip. So a path is fixed by how many times each index is taken, which is exactly a multiset of indices. Two different multisets give two different numbers of takes at some index, so they are two different paths. The answer building does not depend on the order the branches are visited, so each multiset is kept once.

## The case without reuse

The same argument holds with one change: the take branch moves to the next index, so an index can be taken at most once. A path is then fixed by which indices are taken, which is a set, and the answers are the subsets of the candidates whose values sum to the target.
