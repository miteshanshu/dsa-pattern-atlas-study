# The contract of the combination sum lesson

[Backtracking](../README.md) | [Repository root](../../README.md)

## What the methods promise

`withReuse(candidates, target)` returns every multiset of candidates whose values sum to the target, with each candidate usable any number of times, and returns an empty list when there is no such multiset. `withoutReuse(candidates, target)` returns the same, with each candidate usable at most once. `countWithReuse(candidates, target)` returns the number of multisets that `withReuse` would return, without building them. `trace(candidates, target)` returns the lines of one search, for reading.

![Diagram: Contract of the lesson](../diagrams/combination-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two integers arrays"] --> B
 B["At most 8 candidates"] --> C
 C["Target from 0 to 60"] --> D
 D["New list for each answer"] --> E
 E["Calls and depth reported"] --> F
 F["Bad input throws"]
```

</details>

## The limits and the failures

The lesson accepts at most 8 candidates, a target from 0 to 60, and only positive candidate values. A null array, a larger array, a negative target, a target above 60, or a candidate that is not positive throws `IllegalArgumentException`. The count method accepts any non-negative target, because it builds one array of that size instead of answers, and it needs the same positive candidates.

A target of 0 has exactly one answer, the empty multiset, and the count of it is 1. A candidate equal to the target gives that single candidate as one answer.

## What the result object holds

`Result` carries the answers, the number of calls the search made and the deepest call it reached. The call count and the depth are reported so that a learner can compare two ways of writing the same search, and so that the tests can state a number instead of a feeling. They are not part of the answer.

## What the tests hold the code to

The tests compare the answers of the search against a counter that walks every multiset of candidates with a nested counter and no recursion at all, on 300 random cases, and they check the two official cases of the PDF row with their exact answers, calls and depth. The count method is held to the same counter. The practice problems are held to three independent oracles, described on the practice page.

## What is not claimed

No online judge verdict is claimed for any problem on these pages. The practice code is compiled and run against the official examples and against the oracles on this machine, and the pages say so where a case is too large for an oracle.
