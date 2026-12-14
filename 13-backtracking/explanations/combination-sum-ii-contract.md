# The contract of the Combination Sum II lesson

[Backtracking](../README.md) | [Repository root](../../README.md)

## What the methods promise

`naive(candidates, target)` returns every answer of the plain search, which keeps one answer per set of indices and therefore repeats equal answers when the input holds equal values. `distinct(candidates, target)` returns every distinct answer once, by the sorted loop with the skip. `distinctByPickSkip(candidates, target)` returns the same answers by the pick and skip form. `countDistinct(candidates, target)` returns the number of distinct answers without building them. `trace(candidates, target)` returns the lines of one sorted search, for reading.

![Diagram: Contract of the lesson](../diagrams/combination-sum-ii-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted copy of the input"] --> B
 B["At most 10 candidates"] --> C
 C["Target from 0 to 40"] --> D
 D["New list for each answer"] --> E
 E["Calls and depth reported"] --> F
 F["Bad input throws"]
```

</details>

## The limits and the failures

The lesson accepts at most 10 candidates, a target from 0 to 40, and only positive candidate values. A null array, a larger array, a negative target, a target above 40, or a candidate that is not positive throws `IllegalArgumentException`. The count method accepts any non-negative target, because it builds one array of that size instead of answers.

The input array is never changed: every method works on a copy, so a caller may reuse its array after the call. A target of 0 has exactly one answer, the empty list, and the count of it is 1. A target that no combination reaches has no answer, and the count of it is 0.

## What the result object holds

`Result` carries the answers, the number of calls the search made and the deepest call it reached. The call count and the depth are reported so that a learner can compare the plain search with the sorted one on the same input, and so that the tests can state a number instead of a feeling. They are not part of the answer.

## What the tests hold the code to

The tests compare both sorted forms against a mask over the indices, which enumerates every subset of the candidates and collects the distinct answers, on 300 random arrays. They hold the count to the same mask. They check the row's own case, 10, 1, 2, 7, 6, 1, 5 against the target 8, with its four answers, 17 calls and depth 3, and they check that the plain search gives 6 answers there. The practice problems are held to three independent oracles, described on the practice page.

## What is not claimed

No online judge verdict is claimed for any problem on these pages. The practice code is compiled and run against the official examples and against the oracles on this machine, and the pages say so where a case is too large for an oracle.
