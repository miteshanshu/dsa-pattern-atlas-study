# Interval notation does not choose the answer contract

[Repository](../README.md) · [Iterative search](../06-searching-algorithms/notes/03-iterative-binary-search.md)

Closed and half-open intervals are two ways to represent remaining candidates. Exact matching, lower bound and upper bound are different questions. It is possible to implement exact matching with either interval convention, so do not use the presence of high=length as a shortcut for identifying the answer.

## Two exact-match loops

Closed candidates [low, high] include both ends. Initial high is to -1, the guard is low<=high and a too-large middle sets high=middle-1. Half-open candidates [low, high) exclude high. Initial high is to, the guard is low<high and a too-large middle sets high=middle. A too-small middle sets low=middle+1 in both. Equality returns immediately in both. Exhaustion returns -1 in both.

![Diagram: Interval versus postcondition](diagrams/iterative-search-interval-conventions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["What answer is requested?"] --> B["Any exact matching index
Return only on equality"]
 B --> C["Closed candidates
low at most high
high = middle - 1 when too large"]
 C --> D["Or half-open candidates
low less than high
high = middle when too large"]
 D --> E["Either exact loop
returns minus one on exhaustion"]
 E --> F["A boundary or insertion point?
Needs a different postcondition
Do not return low by habit"]
```

</details>

The loops can choose different middle positions for even candidate counts. For [2,2], one returns 0 and the other 1. That is not a disagreement about presence. Both are allowed to return any duplicate. If a caller wants the first duplicate, neither any-match implementation provides that guarantee.

## What changes for a boundary question

A lower-bound algorithm asks for the first index whose value is at least target, including a possible end position. It does not need an equal value to exist. Its proof describes values before and after a boundary. Exact-match search instead proves that a remaining matching position, if any, is inside candidates. Our half-open loop returns on equality and returns -1 at convergence, so it is not a lower-bound API.

Java Arrays.binarySearch has yet another return convention: a matching index on a hit and a negative insertion-point encoding on a miss. Converting every negative result to -1 is valid for a presence-only adapter, but returning its raw negative result as if it were our sentinel breaks the contract. Equal duplicates have no guaranteed chosen occurrence in that API either.

## Iteration versus recursion

Iteration stores low and high in a fixed set of locals and replaces them after each comparison. Recursive exact search passes a smaller range to one child call and keeps pending stack frames. Both can use the same ordering argument and logarithmic comparison bound. The iterative core uses O(1) auxiliary space; the ordinary Java recursive form uses logarithmic call-stack space. A diagnostic list in the iterative version changes its allocation independently of recursion.

This chapter includes complete [iterative code](../06-searching-algorithms/src/main/java/atlas/searching/IterativeBinarySearch.java). It does not count a passing recursive comparison as completion of the later Recursive Binary Search source row.

## Validation and preprocessing costs

Range validation checks a few integer bounds. Sorted-order validation examines adjacent selected values and costs O(m) for range length m. Search can be logarithmic only when that order is a trusted precondition or was paid for elsewhere. Sorting a copy takes additional storage and changes coordinates. Sorting the caller's input is a mutation that our API never performs.

Use a scan for arbitrary order when preprocessing is not justified. Use exact iterative search for stable sorted ranges and any-match output. Study a boundary invariant when the output is an insertion point or extremal matching position. Use a trace only when the observations are worth its storage. The [practice solution](../solutions/iterative-binary-search-704.md) stays within the direct any-match problem rather than pulling in unrelated variants.
