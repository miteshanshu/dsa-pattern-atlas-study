# Exponential Complexity O(2ⁿ)

## Central idea

Subset generation explores one include-or-skip decision for every distinct item. The source heading O(2^n) describes the number of decision vectors, but explicit copied output adds an important length factor.

## Why this concept exists

A small exhaustive generator makes every choice visible and gives a correctness baseline. It also shows why output requirements can dominate both runtime and memory before any optimisation is considered.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Subset Enumeration

At index i, either exclude values[i] or include it in the current path. These branches cover disjoint subsets. After n decisions, one complete subset has been identified. Distinct input values ensure distinct value-subsets for distinct decision vectors.

The working path is mutable. At a leaf, add a new copy to the result, not the live path object. After an include branch returns, remove its last added value so the sibling branch starts from the parent's state.

### Recursive Branching

The full binary decision tree has 2^n leaves and 2^(n+1)-1 calls. Its depth is only n edges, so total calls and active stack depth are different quantities.

Across all subsets, each value appears in exactly half the outputs. For n>=1, that gives n*2^(n-1) stored entries. Therefore this materialising implementation takes Theta(n*2^n) time and output storage, not O(2^n) total time. The original heading remains in the inventory; the output-sensitive clarification is recorded in errata.

## Visual explanation

![Diagram: 10 exponential complexity o 2](../diagrams/10-exponential-complexity-o-2.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["path empty; decide on 2"] --> B["skip 2: emit empty and 5"]
 B --> C["restore path; include 2"]
 C --> D["emit 2 and 2,5"]
 D --> E["four snapshots, not one shared<br/>list"]
```

</details>

[Editable source](../diagrams/10-exponential-complexity-o-2.mmd).

## Brute-force and improved approaches

Bitmask enumeration is another complete baseline with the same output-volume limit. Dynamic programming may answer a subset aggregate without listing every subset, but it changes the task. Pruning is valid only when a proved condition makes an entire branch irrelevant to the requested answers.

## Step-by-step working

For [2,5], skip-first traversal returns [], [5], [2], [2,5]. The last two outputs start from the restored parent path [2], not from a path left over by an earlier branch.

## Java implementation

```java
  public static List<List<Integer>> subsets(int[] values) {
    requireDistinct(values);
    List<List<Integer>> result = new ArrayList<>();
    chooseSubset(values, 0, new ArrayList<>(), result);
    return result;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/EnumerationPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| decisions for 2,5 | snapshot | working path restored after return |
|---|---|---|
| skip,skip | [] | [] |
| skip,include | [5] | [] |
| include,skip | [2] | [2] |
| include,include | [2, 5] | [2] |

## Complexity analysis

For n>=1, materialised runtime and output storage are Theta(n*2^n). Auxiliary validation set, working path and active recursion use O(n), excluding output. The empty input produces one empty subset with constant work. Saving output is the main growth cost.

## Problem-solving patterns

### Subset Enumeration

Subset Enumeration covers each independent binary decision vector once. [Detailed guide](../../patterns/subset-enumeration.md).

### Recursive Branching

Recursive Branching counts all calls, while stack space follows only a simultaneously active path. [Detailed guide](../../patterns/recursive-branching.md).

## Edge cases

Empty input returns [[]]. A singleton returns the empty subset and itself. Duplicate values are rejected by this API. Negative distinct values are valid. Output size quickly becomes impractical, even though recursion depth looks small.

## Common mistakes

Do not save the same mutable path repeatedly. Do not forget to undo an include. Do not claim O(n) total memory when the method retains exponentially many answers.

## Practice problems

### Medium

- [Subsets](https://leetcode.com/problems/subsets/). Use the [increasing hints and original solution](../../problem-sets/subsets.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Prove complete and unique decisions. Copy completed paths. Separate branching count, active stack and materialised output size.

## Interview questions

Why is there one empty subset? Why does copying all subsets add a factor n? How would a consumer callback change retained output memory without removing the work to inspect all entries?

## Related concepts

[Quadratic Complexity O(n²)](09-quadratic-complexity-o-n.md) | [Factorial Complexity O(n!)](11-factorial-complexity-o-n.md)

[Topic index](../README.md) | [Repository root](../../README.md)
