# Why the skip keeps every distinct answer once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The state of a call

Every call of the sorted loop search is fixed by the start index, the remaining target and the partial answer. The partial answer holds values taken from indices below the start index, in increasing index order, and its values add up to the difference between the target and the remaining target. That is the invariant, and it holds at the root, where the remaining target is the target and the answer is empty.

![Diagram: Invariant of the sorted search](../diagrams/combination-sum-ii-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted values"] --> B
 B["Equal values adjacent"] --> C
 C["One take per level"] --> D
 D["Skip the repeat"] --> E
 E["Every multiset once"] --> F
 F["Depth at most n"]
```

</details>

## What the loop keeps

The loop takes the value at an index and calls itself with the next index, so the invariant holds for the next call: the partial answer only grows by a value at an index below the new start. The loop stops with an answer when the remaining target is 0, and it stops a branch when the remaining target is negative, which cannot happen here because the loop breaks before it takes a value larger than the remaining target.

## Why no distinct answer is missed

Take any multiset of values that sums to the target, and write its values in sorted order. In the sorted array, read the multiset against the search: at each level take the first index that holds the next value of the multiset and whose index is past the previous one. The skip only refuses a value equal to the one just tried at the same level, and the multiset needs at most one run of that value at that level, so the path is never refused. The search walks that path and keeps the multiset.

## Why no answer appears twice

Two paths that differ at one level differ in the value they take there, or in the index they take that value from. If they take the same value from two different indices, those indices hold equal values, and the skip refuses the second of them at that level. So two paths that produce the same sorted list of values cannot both exist: at the first level where they differ, the values would have to differ. Every kept answer is therefore one path, and the answers are distinct.

## The pick and skip form

The pick and skip form needs the extra flag because a path there is a decision per index rather than a choice per level. If the twin of the current index was left out, the answers that take the current index are the same as the answers that take the twin, so the take branch is refused. The same argument then holds: every distinct answer is reached by exactly one path, which is why the two forms agree on every random array the tests use.
