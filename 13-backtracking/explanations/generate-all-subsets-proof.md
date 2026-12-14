# Why the two recursions make every subset once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

For an array of n items, `pickNotPick` and `includeExclude` return the same 2 to the n subsets, each exactly once, in two different orders. The pick form makes 2^(n+1) - 1 calls and the include form makes 2 to the n calls, and both reach a depth of n.

![Diagram: the invariant of subset generation](../diagrams/generate-all-subsets-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every item is decided once"] --> B
 B["One leaf per set of picks"] --> C
 C["Leaves are the subsets"] --> D
 D["Every subset once"] --> E
 E["2 to the n leaves"] --> F
 F["2 to the n plus 1 minus 1 calls"]
```

</details>

## The invariant of the pick form

At a call with index i and a current list, the items before i are already decided, and the current list holds exactly the items among them that were picked. The call makes two calls at i + 1, one without the item and one with it. At i equal to n every item is decided, so the current list is one subset of the whole array.

The invariant holds at the start, because no item is decided and the list is empty. It is kept by both calls, since the first keeps the list and the second adds the item. So every leaf holds a subset.

## Every subset appears once

A leaf is fixed by the sequence of decisions on its path, and a sequence of n decisions is one choice of keep or leave for every index. Two different sequences differ at some index, and at that index one leaf keeps the item and the other does not, so the two leaves hold different lists. Every choice of keep or leave is a path, so every subset appears at some leaf. A subset therefore appears exactly once, and the leaves are 2 to the n.

## The call count of the pick form

The calls form a full binary tree whose leaves are the 2 to the n subsets. A full binary tree with L leaves has 2L - 1 nodes, so the calls are 2 times 2 to the n minus 1, which is 2^(n+1) - 1. For three items that is 15 and for four items it is 31. The deepest chain visits one index per call and then a leaf, so it is n + 1 calls.

## The invariant of the include form

At a call with a start position s and a current list, every item of the list comes from an index below s, and the list is one subset of the items before s. The call keeps that subset, and then for every index from s to n - 1 it adds the item and calls again from the next index. So every subset is kept at the call that reaches its largest index, and the loop tries every possible largest index.

By induction on the number of items from the start position, a call at s keeps every subset of the items from s onward exactly once. The base case is s equal to n, where the only subset is the empty one. For the step, a non-empty subset has a smallest index i, and it is built by the loop step at i and the call at i + 1 on the rest. The subsets with different smallest indices are different, and the induction covers each group once.

## The call count of the include form

Every call keeps exactly one subset, and every subset is kept by exactly one call, so the calls are 2 to the n. For three items that is 8 and for four items it is 16. The deepest chain adds one item per call, so it is n + 1 calls, the same as the pick form.

## What the proof does not say

The proof says nothing about the order of the subsets, and the two forms order them differently. It also says nothing about repeated values. Two different index choices can produce lists that look the same, and both are still separate subsets, which is what the problems in this row count.
