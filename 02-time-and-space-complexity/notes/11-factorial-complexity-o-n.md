# Factorial Complexity O(n!)

## Central idea

Permutations are orderings of all input items. Selecting the same values in a different order produces a different answer. Factorial counts describe the number of orderings, while copying those answers adds another size factor.

## Why this concept exists

This search makes ordering choices explicit and provides a small-input baseline for scheduling and arrangement problems. It also makes the cost of an all-answers contract difficult to overlook.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Permutations

The first position can choose any of n distinct values. The next chooses from n-1 unused values, and so on. Multiplying gives n! leaves. A boolean used array enforces that a value is not selected twice on one path.

When a full path has n values, save a fresh list. After each recursive branch, remove the last path value and clear its used flag. Restoring both pieces of state is necessary before exploring another choice.

### Exhaustive Search

Completeness follows by considering every possible next unused value. Uniqueness follows because two different root-to-leaf choice sequences differ at some position. This argument applies to distinct input values; multiset permutations need a duplicate-aware contract and search.

The source heading O(n!) identifies the factorial candidate count. This Java method returns n! separate length-n lists, so copying output alone requires Theta(n*n!) time and storage. Its scan of n used flags at each internal node also fits that bound. I retain the source label but do not claim O(n!) for the complete materialising method.

## Visual explanation

![Diagram: 11 factorial complexity o n](../diagrams/11-factorial-complexity-o-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 first-position choices"] --> B["2 unused second-position choices"]
 B --> C["1 remaining final choice"]
 C --> D["6 outputs; each contains 3<br/>values"]
 D --> E["copying entries is part of<br/>runtime"]
```

</details>

[Editable source](../diagrams/11-factorial-complexity-o-n.mmd).

## Brute-force and improved approaches

The direct used-array backtracker is the baseline here. Swap-based generation can avoid the boolean array but mutates and restores the input. Neither removes the factorial output-volume requirement. A count-only task can often return n! without listing orderings, subject to numeric overflow.

## Step-by-step working

For [1,2,3], first choose 1. The remaining choices produce [1,2,3] and [1,3,2]. Restoring the initial state permits first values 2 and 3, producing two answers each.

## Java implementation

```java
  public static List<List<Integer>> permutations(int[] values) {
    requireDistinct(values);
    List<List<Integer>> result = new ArrayList<>();
    choosePermutation(values, new boolean[values.length], new ArrayList<>(), result);
    return result;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/EnumerationPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| prefix | newly chosen index | action after child returns |
|---|---|---|
| [] | 0, value 1 | remove 1; clear used[0] |
| [1] | 1, value 2 | remove 2; clear used[1] |
| [1, 2] | 2, value 3 | snapshot then undo 3 |

## Complexity analysis

For distinct inputs and n>=1, runtime and materialised output storage are Theta(n*n!). Used flags, current path and active recursion consume O(n) auxiliary space excluding output. Empty input has one empty ordering, consistent with 0!=1.

## Problem-solving patterns

### Permutations

Permutations choose an ordered next item without reuse. [Detailed guide](../../patterns/permutation-enumeration.md).

### Exhaustive Search

Exhaustive Search requires a precise candidate-space and uniqueness proof; it does not universally mean quadratic work. [Detailed guide](../../patterns/exhaustive-search-analysis.md).

## Edge cases

Empty input returns [[]]. A singleton has one ordering. Negative distinct values are supported. Duplicate values and null are rejected. Even modest n can make the output too large for memory.

## Common mistakes

Do not forget either undo step. Do not retain the mutable path object as every answer. A HashSet of final outputs may hide a faulty generator rather than fix its duplicate work.

## Practice problems

### Medium

- [Permutations](https://leetcode.com/problems/permutations/). Use the [increasing hints and original solution](../../problem-sets/permutations.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Order matters. Mark, append, recurse, remove and unmark. Factorial leaf count is not the full cost of explicit length-n answers.

## Interview questions

Why do subsets and permutations have different candidate counts? Why is 0! one? What changes in the API and algorithm if duplicate values are permitted?

## Related concepts

[Exponential Complexity O(2ⁿ)](10-exponential-complexity-o-2.md) | [Recursive Complexity](12-recursive-complexity.md)

[Topic index](../README.md) | [Repository root](../../README.md)
